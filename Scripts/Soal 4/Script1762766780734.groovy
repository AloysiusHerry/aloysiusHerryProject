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
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys
import org.openqa.selenium.chrome.ChromeOptions

import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testdata.ExcelData as ExcelData

String excelFile = 'Data Files/data'

ExcelData data = TestDataFactory.findTestData(excelFile)

int rowCount = data.getRowNumbers()

println(rowCount)

String website = data.getValue('Website', 1)

String username = data.getValue('Username', 1)

String password = data.getValue('Password', 1)

WebUI.openBrowser(findTestData('data').getValue('Website', 1))

WebUI.maximizeWindow()

WebUI.click(findTestObject('Object Repository/Soal 4/button_makeAppointment'))

WebUI.setText(findTestObject('Object Repository/Soal 4/input_username'), findTestData('data').getValue('Username', 1))

WebUI.setText(findTestObject('Object Repository/Soal 4/input_password'), findTestData('data').getValue('Password', 1))

WebUI.click(findTestObject('Object Repository/Soal 4/button_login'))

for (int i = 1; i <= rowCount; i++) {
	String facility = data.getValue('Fasilitas', i)

    String healthcareProgramTxt = data.getValue('Healthcare Program', i)

    String visitDate = data.getValue('Visit Date', i)

    String comment = data.getValue('Comment', i)

    WebUI.click(findTestObject('Object Repository/Soal 4/button_makeAppointment'))

    WebUI.selectOptionByValue(findTestObject('Object Repository/Soal 4/field_facility'), facility, true)

    WebUI.click(findTestObject('Object Repository/Soal 4/input_ceklis'))
	
	// buat xpath dinamis
	String xpathValue = "//*[@id='radio_program_${healthcareProgramTxt.toLowerCase()}']"
	
	TestObject healthcareProgram = new TestObject().addProperty("xpath", ConditionType.EQUALS, xpathValue)

    WebUI.click(healthcareProgram)

	WebUI.click(findTestObject('Object Repository/Soal 4/field_visitDate'))
	
    WebUI.setText(findTestObject('Object Repository/Soal 4/field_visitDate'), visitDate)

    WebUI.setText(findTestObject('Object Repository/Soal 4/input_comment'), comment)

    WebUI.click(findTestObject('Object Repository/Soal 4/button_bookAppointment'))

    WebUI.takeScreenshot('Data Files/Capture/Appointment Confirmation_' + i + '.jpg')

    WebUI.click(findTestObject('Object Repository/Soal 4/button_goToHomepage'))

}

WebUI.click(findTestObject('Object Repository/Soal 4/toggle_button'))

WebUI.click(findTestObject('Object Repository/Soal 4/menu_history'))

WebUI.takeFullPageScreenshot('Data Files/Capture/History_' + 1 + '.jpg')

WebUI.delay(2)

WebUI.click(findTestObject('Object Repository/Soal 4/toggle_button'))

WebUI.click(findTestObject('Object Repository/Soal 4/logout'))

WebUI.closeBrowser()

