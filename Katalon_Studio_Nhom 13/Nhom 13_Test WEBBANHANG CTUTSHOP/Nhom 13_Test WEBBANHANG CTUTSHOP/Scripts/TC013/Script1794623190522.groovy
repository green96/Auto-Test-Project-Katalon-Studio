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

// Phóng to cửa sổ trình duyệt
WebUI.maximizeWindow()

WebUI.setEncryptedText(findTestObject('TC013-Đăng nhập với mật khẩu sai/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeFIxZLGII2etw==')

WebUI.click(findTestObject('TC013-Đăng nhập với mật khẩu sai/Page_Log in  Django site admin/input_Password'))

WebUI.setText(findTestObject('TC013-Đăng nhập với mật khẩu sai/Page_Log in  Django site admin/input_Username'), 'nbduy')

WebUI.click(findTestObject('TC013-Đăng nhập với mật khẩu sai/Page_Log in  Django site admin/input_submit'))

def loginMsg = WebUI.getText(findTestObject('TC013-Đăng nhập với mật khẩu sai/Page_Log in  Django site admin/p_Please enter the correct username and password'))

WebUI.verifyMatch(loginMsg, 'Please enter the correct username and password for a staff account. Note that both fields may be case-sensitive.', false)
//Please enter the correct username and password for a staff account. Note that both fields may be case-sensitive.

WebUI.closeBrowser(null)