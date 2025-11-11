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
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent

WebUI.callTestCase(findTestCase('Soal5_CreateAPIUser'), [:], FailureHandling.STOP_ON_FAILURE)

def data = TestDataFactory.findTestData('Data Files/dataAPI')

for (int i = 1; i <= data.getRowNumbers(); i++) {
	username    = data.getValue('username_update', i)
	firstName   = data.getValue('firstName_update', i)
	lastName    = data.getValue('lastName_update', i)
	email       = data.getValue('email_update', i)
	password    = data.getValue('password_update', i)
	phone       = data.getValue('phone_update', i)
	userStatus  = data.getValue('userStatus_update', i).toInteger()
	
	def updateRequest = new RequestObject("UpdateUser_${username}")
	updateRequest.setRestRequestMethod("PUT")
	updateRequest.setRestUrl("https://petstore.swagger.io/v2/user/${username}")
	updateRequest.setHttpHeaderProperties([
		new TestObjectProperty("Content-Type", ConditionType.EQUALS, "application/json")
	])

	def updatedJson = """
    {
      "id": ${i},
      "username": "${username}",
      "firstName": "${firstName}",
      "lastName": "${lastName}",
      "email": "updated_${email}",
      "password": "${password}",
      "phone": "${phone}",
      "userStatus": "${userStatus}",
    }
    """
	updateRequest.setBodyContent(new HttpTextBodyContent(updatedJson, "UTF-8", "application/json"))

	ResponseObject updateResponse = WS.sendRequest(updateRequest)
	WS.verifyResponseStatusCode(updateResponse, 400)
	println("✅ User ${username} updated successfully.")
}
