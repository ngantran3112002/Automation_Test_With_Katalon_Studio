package loginPackage

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class LoginKey {
	@Keyword

	def login(String email,String password) {
		WebUI.openBrowser('https://opencart.abstracta.us/index.php?route=common/home')

		WebUI.click(findTestObject('Page_Account Login/Page_Your Store/My_account'))

		WebUI.click(findTestObject('Page_Account Login/Page_Your Store/Login_button'))

		WebUI.setText(findTestObject('Page_Account Login/input-email'), email)

		WebUI.setText(findTestObject('Page_Account Login/input-password'), password)

		WebUI.click(findTestObject('Page_Account Login/Login_submit'), FailureHandling.STOP_ON_FAILURE)

		WebUI.verifyElementPresent(findTestObject('Page_Account Login/Page_My Account/AccountAfterLogin'), 0)
	}
}
