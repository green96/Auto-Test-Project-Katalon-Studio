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

WebUI.setEncryptedText(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Log in  Django site admin/input_Password'))

WebUI.setText(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Log in  Django site admin/input_Username'), 'nbduy')

WebUI.click(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Site administration  Django site admin/a_Users'))

WebUI.click(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Select user to change  Django site admin/a_Add user'))

WebUI.setText(findTestObject('Object Repository/TC047-Thêm User với username đã tồn tại/Page_Log in  Django site admin/input_Username'),'v_test')

WebUI.setEncryptedText(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Add user  Django site admin/input_Password'), 
    'cvW8qx4B2o3F4VwP/kNsqA==')

WebUI.click(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Add user  Django site admin/input_Password'))

WebUI.setEncryptedText(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Add user  Django site admin/input_Password confirmation'), 
    'cvW8qx4B2o3F4VwP/kNsqA==')

WebUI.click(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Add user  Django site admin/input_Password confirmation'))

WebUI.click(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Add user  Django site admin/input__save'))

def AddUserNameMsg = WebUI.getText(findTestObject('TC047-Thêm User với username đã tồn tại/Page_Add user  Django site admin/li_A user with that username already exists'))

WebUI.verifyMatch(AddUserNameMsg, 'A user with that username already exists.', false)

