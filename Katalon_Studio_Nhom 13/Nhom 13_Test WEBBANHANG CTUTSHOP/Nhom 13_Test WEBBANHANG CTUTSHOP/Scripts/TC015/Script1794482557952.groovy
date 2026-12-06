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

WebUI.setText(findTestObject('TC015-Kiểm tra che ký tự mật khẩu/Page_Log in  Django site admin/input_Username'), 'nbduy')

WebUI.setEncryptedText(findTestObject('TC015-Kiểm tra che ký tự mật khẩu/Page_Log in  Django site admin/input_Password'), 
    'Mo1gD6y3E6nVyEsrfSg5FA==')

// Kiểm tra Password có được che hay không
WebUI.verifyElementAttributeValue(
	findTestObject('TC015-Kiểm tra che ký tự mật khẩu/Page_Log in  Django site admin/input_Password'),
	'type',
	'password',
	10
)

/*
Thành phần			Ý nghĩa
findTestObject()	Tìm ô Password
'type'				Thuộc tính HTML cần kiểm tra
'password'			Giá trị mong đợi
10					Thời gian chờ tối đa (giây)
 */

// Kiểm tra kết quả
WebUI.closeBrowser(null)