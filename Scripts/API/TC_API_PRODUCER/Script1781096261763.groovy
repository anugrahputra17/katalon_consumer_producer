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
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.TestObjectProperty
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.impl.HttpTextBodyContent

RequestObject req = new RequestObject('POST_CreatePost')
req.setRestUrl('https://jsonplaceholder.typicode.com/posts')
req.setRestRequestMethod('POST')

List<TestObjectProperty> headers = new ArrayList<>()
headers.add(new TestObjectProperty('Content-Type', ConditionType.EQUALS, 'application/json'))
req.setHttpHeaderProperties(headers)

def body = '{"title": "technical test IFG", "body": "Katalon as Producer", "userId": 1}'
req.setBodyContent(new HttpTextBodyContent(body, 'UTF-8', 'application/json'))

def response = WS.sendRequest(req)
WS.verifyResponseStatusCode(response, 201)

def json = new groovy.json.JsonSlurper().parseText(response.getResponseText())
assert json.title == 'technical test IFG'
assert json.id != null
