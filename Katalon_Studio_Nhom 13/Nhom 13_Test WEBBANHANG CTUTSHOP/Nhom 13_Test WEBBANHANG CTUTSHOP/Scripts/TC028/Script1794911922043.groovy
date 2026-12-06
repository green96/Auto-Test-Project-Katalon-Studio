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

WebUI.setText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Log in  Django site admin/input_Username'), 
    'nbduy')

WebUI.setEncryptedText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Log in  Django site admin/input_Password'))

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Site administration  Django site admin/a_Products'))

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Select product to change  Django site admin/a_Add product'))

WebUI.setText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/input_Name'), 
    'PC PRO')

WebUI.setText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/input_Price'), 
    '5')

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/input__save'))

def CategoryMsg = WebUI.getText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/li_This field is required'))

WebUI.verifyMatch(CategoryMsg, 'This field is required.', false)

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/option_Laptop'))

WebUI.setText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/input_Name'), 
    '')

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/input__save'))

def NameMsg = WebUI.getText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/li_This field is required'))

WebUI.verifyMatch(NameMsg, 'This field is required.', false)

WebUI.setText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/input_Name'), 
    'PC PRO')

WebUI.setText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/input_Price'), 
    '')

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/input__save'))

WebUI.click(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/li_This field is required'))

def PriceMsg = WebUI.getText(findTestObject('TC028-Thêm sản phẩm khi thiếu trường bắt buộc/Page_Add product  Django site admin/li_This field is required'))

WebUI.verifyMatch(PriceMsg, 'This field is required.', false)