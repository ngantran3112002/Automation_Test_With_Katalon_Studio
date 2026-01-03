package registerPackage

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

public class RegisterKey {
	
	
	@Keyword
	
	def register(String firstname, String lastname, String email, String phone, String password, String confirmPass) {
		WebUI.openBrowser('https://opencart.abstracta.us/index.php?route=common/home')
		
		WebUI.maximizeWindow()
		
		WebUI.click(findTestObject('Page_Register Account/Page_Your Store/My_account'))
		
		WebUI.click(findTestObject('Page_Register Account/Page_Your Store/Register_button'))
		
		WebUI.setText(findTestObject('Page_Register Account/input-firstname'), firstname)
		
		WebUI.setText(findTestObject('Page_Register Account/input-lastname'), lastname)
		
		WebUI.setText(findTestObject('Page_Register Account/input-email'), email)
		
		WebUI.setText(findTestObject('Page_Register Account/input-telephone'), phone)
		
		WebUI.setText(findTestObject('Page_Register Account/input-password'), password)
		
		WebUI.setText(findTestObject('Page_Register Account/Confirm_input-confirm'), confirmPass)
		
		WebUI.click(findTestObject('Page_Register Account/label_Yes_radio-inline'))
		
		WebUI.click(findTestObject('Page_Register Account/input_Privacy Policy_agree'))
		
		WebUI.click(findTestObject('Page_Register Account/Submit_button'))
		
		WebUI.verifyElementText(findTestObject('Page_Register Account/Page_Your Account Has Been Created/Register_successfull'),
			'Congratulations! Your new account has been successfully created!')
	}
	
}

