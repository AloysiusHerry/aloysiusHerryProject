import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.RequestObject as RequestObject
import com.kms.katalon.core.testobject.ResponseObject as ResponseObject
import com.kms.katalon.core.testobject.TestObjectProperty as TestObjectProperty
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent as HttpTextBodyContent
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.model.FailureHandling

WebUI.callTestCase(findTestCase('Soal5_CreateAPIUser'), [:], FailureHandling.STOP_ON_FAILURE)

// Ambil data dari Data File
def data = TestDataFactory.findTestData('Data Files/dataAPI')
// Loop setiap baris di Data File
for (int i = 1; i <= data.getRowNumbers(); i++) {
    def username = data.getValue('username', i)

    println("=== GET DATA USER: $username ===")

    // 🔹 Buat Request Object dinamis (tanpa harus ada di Object Repository)
    RequestObject getRequest = new RequestObject("GetUser_$username")

    getRequest.setRestRequestMethod('GET')

    getRequest.setRestUrl("https://petstore.swagger.io/v2/user/$username")

    // Tambahkan Header
    getRequest.setHttpHeaderProperties([new TestObjectProperty('Accept', ConditionType.EQUALS, 'application/json')])

    // Kirim Request
    ResponseObject response = WS.sendRequest(getRequest)

    // Tampilkan hasil
    println('Status Code: ' + response.getStatusCode())

    println('Response Body:\n' + response.getResponseText())

    // Verifikasi status & validasi isinya
    WS.verifyResponseStatusCode(response, 200)

    WS.verifyElementPropertyValue(response, 'username', username)

    println("✅ User $username berhasil diverifikasi")
}

