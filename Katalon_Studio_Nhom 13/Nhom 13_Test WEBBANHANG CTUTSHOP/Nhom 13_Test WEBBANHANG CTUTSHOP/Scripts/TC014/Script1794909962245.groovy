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

WebUI.openBrowser(null)

WebUI.navigateToUrl('http://127.0.0.1:8000/admin/login/?next=/admin/')

WebUI.setText(findTestObject('TC014-Đăng nhập khi bỏ trống trường bắt buộc/Page_Log in  Django site admin/input_Username'), 
    'nbduy')

WebUI.click(findTestObject('TC014-Đăng nhập khi bỏ trống trường bắt buộc/Page_Log in  Django site admin/input_submit'))

//Lấy validationMessage của element #id_password
def Pass_message = WebUI.executeJavaScript(
	"return document.querySelector('#id_password').validationMessage;",
	null
)

//Check
WebUI.verifyMatch(
	Pass_message.toString(),
	"Please fill out this field.",
	false
)

WebUI.setEncryptedText(findTestObject('TC014-Đăng nhập khi bỏ trống trường bắt buộc/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.setText(findTestObject('TC014-Đăng nhập khi bỏ trống trường bắt buộc/Page_Log in  Django site admin/input_Username'), 
    '')

WebUI.click(findTestObject('TC014-Đăng nhập khi bỏ trống trường bắt buộc/Page_Log in  Django site admin/input_submit'))

//Lấy validationMessage của element #id_username
def Username_message = WebUI.executeJavaScript(
	"return document.querySelector('#id_username').validationMessage;",
	null
)

//Check
WebUI.verifyMatch(
	Username_message.toString(),
	"Please fill out this field.",
	false
)

WebUI.closeBrowser(null)