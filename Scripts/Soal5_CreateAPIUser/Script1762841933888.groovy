import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent

// === 1️ Ambil data dari Data Files ===
def data = TestDataFactory.findTestData('Data Files/dataAPI')

// Loop semua baris data
for (int row = 1; row <= data.getRowNumbers(); row++) {
	
	// Buat map untuk tiap kolom
	def userData = [
		id          : data.getValue('id', row).toInteger(),
		username    : data.getValue('username', row),
		firstName   : data.getValue('firstName', row),
		lastName    : data.getValue('lastName', row),
		email       : data.getValue('email', row),
		password    : data.getValue('password', row),
		phone       : data.getValue('phone', row),
		userStatus  : data.getValue('userStatus', row).toInteger()
	]

	// === 2️ Ubah map menjadi JSON ===
	String userJson = JsonOutput.toJson(userData)
	println("Sending JSON: " + userJson)

	// === 3️ Buat request API ===
	RequestObject request = new RequestObject("CreateUser")
	request.setRestUrl("https://petstore.swagger.io/v2/user")
	request.setRestRequestMethod("POST")

	// Header
	ArrayList<TestObjectProperty> headers = new ArrayList<>()
	headers.add(new TestObjectProperty("Content-Type", ConditionType.EQUALS, "application/json"))
	request.setHttpHeaderProperties(headers)

	// Body
	request.setBodyContent(new HttpTextBodyContent(userJson, "UTF-8", "application/json"))

	// === 4️ Kirim request ===
	ResponseObject response = WS.sendRequest(request)

	println("Status code: " + response.getStatusCode())
	println("Response: " + response.getResponseText())

	// === 5️ Verifikasi ===
	WS.verifyResponseStatusCode(response, 200)
	println("✅ User '${userData.username}' created successfully!\n")
}
