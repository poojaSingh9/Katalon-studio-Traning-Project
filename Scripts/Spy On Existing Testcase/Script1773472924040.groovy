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

WebUI.navigateToUrl(GlobalVariable.URL)

WebUI.click(findTestObject('Page_CURA Healthcare Service/a_btn-make-appointment'))

WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Username'), GlobalVariable.USERNAME)

WebUI.click(findTestObject('Page_CURA Healthcare Service/input_Password'))

WebUI.setEncryptedText(findTestObject('Page_CURA Healthcare Service/input_Password'), GlobalVariable.PASSWORD)

WebUI.click(findTestObject('Page_CURA Healthcare Service/button_btn-login'))

WebUI.selectOptionByValue(findTestObject('Page_CURA Healthcare Service/select_Facility'), 'Hongkong CURA Healthcare Center', 
    false)

WebUI.click(findTestObject('Page_CURA Healthcare Service/input_Apply for hospital readmission'))

WebUI.click(findTestObject('Page_CURA Healthcare Service/input_radio_program_medicare'))

WebUI.click(findTestObject('Page_CURA Healthcare Service/input_dd_mm_yyyy'))

WebUI.click(findTestObject('Page_CURA Healthcare Service/td_18'))

WebUI.setText(findTestObject('Page_CURA Healthcare Service/textarea_Comment'), 'Na')

WebUI.click(findTestObject('Page_CURA Healthcare Service/button_btn-book-appointment'))

WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/h2_Appointment Confirmation'), 'Appointment Confirmation')

WebUI.waitForElementVisible(findTestObject('Page_CURA Healthcare Service/h2_Appointment Confirmation'), 3)

WebUI.closeBrowser()

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.URL)

WebUI.click(findTestObject('Page_CURA Healthcare Service/a_btn-make-appointment'))

WebUI.setText(findTestObject('Page_CURA Healthcare Service/input_Username'), GlobalVariable.USERNAME)

WebUI.click(findTestObject('Page_CURA Healthcare Service/input_Password'))

WebUI.setEncryptedText(findTestObject('Page_CURA Healthcare Service/input_Password'), GlobalVariable.PASSWORD)

WebUI.click(findTestObject('Page_CURA Healthcare Service/button_btn-login'))

WebUI.selectOptionByValue(findTestObject('Page_CURA Healthcare Service/select_Facility'), 'Hongkong CURA Healthcare Center', 
    false)

WebUI.click(findTestObject('Page_CURA Healthcare Service/input_Apply for hospital readmission'))

WebUI.click(findTestObject('Page_CURA Healthcare Service/input_radio_program_medicare'))

WebUI.click(findTestObject('Page_CURA Healthcare Service/input_dd_mm_yyyy'))

WebUI.click(findTestObject('Page_CURA Healthcare Service/td_18'))

WebUI.setText(findTestObject('Page_CURA Healthcare Service/textarea_Comment'), 'Na')

WebUI.click(findTestObject('Page_CURA Healthcare Service/button_btn-book-appointment'))

WebUI.verifyElementText(findTestObject('Page_CURA Healthcare Service/h2_Appointment Confirmation'), 'Appointment Confirmation')

WebUI.waitForElementVisible(findTestObject('Page_CURA Healthcare Service/h2_Appointment Confirmation'), 3)

WebUI.closeBrowser()

