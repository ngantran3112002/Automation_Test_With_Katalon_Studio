import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('https://opencart.abstracta.us/index.php?route=common/home')

WebUI.maximizeWindow()

WebUI.click(findTestObject('Page_Register Account/Page_Your Store/My_account'))

WebUI.click(findTestObject('Page_Register Account/Page_Your Store/Register_button'))

WebUI.setText(findTestObject('Page_Register Account/input-firstname'), 'Will')

WebUI.setText(findTestObject('Page_Register Account/input-lastname'), 'Byers')

WebUI.setText(findTestObject('Page_Register Account/input-email'), 'Will@gmail.com')

WebUI.setText(findTestObject('Page_Register Account/input-telephone'), '0123456789')

WebUI.setText(findTestObject('Page_Register Account/input-password'), '0379577548aA!')

WebUI.setText(findTestObject('Page_Register Account/Confirm_input-confirm'), '0379577548aA!')

WebUI.click(findTestObject('Page_Register Account/label_Yes_radio-inline'))

WebUI.click(findTestObject('Page_Register Account/input_Privacy Policy_agree'))

WebUI.click(findTestObject('Page_Register Account/Submit_button'))

WebUI.verifyElementText(findTestObject('Page_Register Account/Page_Your Account Has Been Created/Register_successfull'), 
    'Congratulations! Your new account has been successfully created!')

