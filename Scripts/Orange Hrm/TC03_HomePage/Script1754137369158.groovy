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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_Username_username'), 'Admin')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_OrangeHRM/input_Password_password'), 'hUKwJTbofgPU9eVlw/CnDQ==')

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_Password_oxd-button oxd-button--medi_8860b7'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/a_Admin_oxd-main-menu-item'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_Reset_oxd-button oxd-button--medium _ccdd19'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/i_Add_oxd-icon bi-plus oxd-button-icon'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/div_User Role_oxd-select-text-input'))

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input'), 'Kis')

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/div_Status_oxd-select-text oxd-select-text--focus'))

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_Username_oxd-input oxd-input--focus'), 'Kishore')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_OrangeHRM/input_Confirm Password_oxd-input oxd-input--active'), 
    '9NLz+4tGZcQ=')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_OrangeHRM/input_Password_oxd-input oxd-input--focus'), 'HgfndFDYxR+t4WIGqIdM7g==')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_OrangeHRM/input_Confirm Password_oxd-input oxd-input--active'), 
    '1YyENg9tUroIIoCt1c4ZHg==')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_OrangeHRM/input_Password_oxd-input oxd-input--focus'), '1YyENg9tUrqJ3GoHmUyK/w==')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_OrangeHRM/input_Confirm Password_oxd-input oxd-input--active'), 
    '1YyENg9tUrqJ3GoHmUyK/w==')

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_Cancel_oxd-button oxd-button--medium_160139'))

WebUI.doubleClick(findTestObject('Object Repository/Page_OrangeHRM/span_Employee Name_oxd-text oxd-text--span _b7143a'))

WebUI.closeBrowser()

