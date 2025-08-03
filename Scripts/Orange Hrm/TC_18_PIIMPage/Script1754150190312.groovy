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

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/i_dfgsjsjdh_oxd-icon bi-pencil-fill'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/li_Configuration_oxd-topbar-body-nav-tab --visited'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_-- Select --_oxd-button oxd-button--_54a3f3'))

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/h5_Configuration_oxd-text oxd-text--h5 oxd-_aa6719'))

WebUI.verifyElementText(findTestObject('Object Repository/Page_OrangeHRM/h5_Configuration_oxd-text oxd-text--h5 oxd-_aa6719'), 
    'Employee Information')

WebUI.closeBrowser()

