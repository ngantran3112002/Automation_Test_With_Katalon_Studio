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

CustomKeywords.'registerPackage.RegisterKey.register'('milliebobbie', 'brown', 'milliebobbie@gmail.com', '1234567', '0379577548aA!', 
    '0379577548aA!')

WebUI.click(findTestObject('Page_Add to cart/Home_button'))

WebUI.click(findTestObject('Page_Add to cart/Add_to_cart_button'))

WebUI.click(findTestObject('Page_Add to cart/items_in_cart'))

WebUI.click(findTestObject('Page_Add to cart/Checkout'))

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/input-payment-firstname'), 'millie')

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/input-payment-lastname'), 'brown')

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/input-payment-company'), 'Hawkins laboratory')

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/input-payment-address-1'), 'tenesse, USA')

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/input-payment-address-2'), 'paris, france')

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/input-payment-city'), 'USA')

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/input-payment-postcode'), '84000')

WebUI.selectOptionByValue(findTestObject('Page_Add to cart/Page_Checkout/input-payment-country'), '3', false)

WebUI.selectOptionByValue(findTestObject('Page_Add to cart/Page_Checkout/input-payment-zone'), '71', false)

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/Continue_button-payment-address'))

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/step3_input_I want to use an existing address_shi'))

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/step3_input_Region  State_button-shipping-address'))

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/Flat_shipping_rate'))

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/step4_add Comments About Your Order_comment'), 'This is the first comment')

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/step4_Continue_button_Add Comments About Your Order_button-_543ebe'))

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/Bank_method'))

WebUI.setText(findTestObject('Page_Add to cart/Page_Checkout/step5_add Comments About Your Order_comment'), 'This is the second random comment')

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/Conditions_agree_for_newbie'))

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/step5_Continue_conditions_button-payment-method'))

WebUI.click(findTestObject('Page_Add to cart/Page_Checkout/Confirm_order'))

WebUI.verifyElementText(findTestObject('Page_Add to cart/Page_Checkout/Page_Your order has been placed/Order_successfull'), 
    'Your order has been placed!')

