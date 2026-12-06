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

WebUI.setEncryptedText(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Log in  Django site admin/input_Password'))

WebUI.setText(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Log in  Django site admin/input_Username'), 'nbduy')

WebUI.click(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Site administration  Django site admin/a_Change password'))

WebUI.setEncryptedText(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Password change  Django site admin/input_Old password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Password change  Django site admin/input_Old password'))

WebUI.setEncryptedText(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Password change  Django site admin/input_New password'), 
    'e1JSJQf3f0pZC94Np+EYxA==')

WebUI.click(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Password change  Django site admin/input_New password'))

WebUI.setEncryptedText(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Password change  Django site admin/input_New password confirmation'), 
    'e1JSJQf3f0pZC94Np+EYxA==')

WebUI.click(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Password change  Django site admin/input_New password confirmation'))

WebUI.click(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Password change  Django site admin/input_default'))

def PasswordChangedMsg = WebUI.getText(findTestObject('TC023-Đổi mật khẩu với thông tin hợp lệ/Page_Password change successful  Django site admin/p_Your password was changed'))

WebUI.verifyMatch(PasswordChangedMsg, 'Your password was changed.', false)