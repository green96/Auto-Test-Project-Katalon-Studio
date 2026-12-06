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

WebUI.setText(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Log in  Django site admin/input_Username'), 
    'nbduy')

WebUI.setEncryptedText(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Log in  Django site admin/input_Password'), 
    'Lfa4xqSFphpKpAp7hcJtaw==')

WebUI.setEncryptedText(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Site administration  Django site admin/a_Categogys'))

WebUI.click(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Select categogy to change  Django site admin/a_Add categogy'))

WebUI.setText(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Add categogy  Django site admin/input_Slug'), 
    'cat-nhomxx-test02')

WebUI.click(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Add categogy  Django site admin/input__save'))

def nameMsg = WebUI.getText(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Add categogy  Django site admin/li_This field is required'))

WebUI.verifyMatch(nameMsg, 'This field is required.', false)

WebUI.setText(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Add categogy  Django site admin/input_Slug'), 
    '')

WebUI.setText(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Add categogy  Django site admin/input_Name'), 
    'CAT_NHOMXX_TEST01')

WebUI.click(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Add categogy  Django site admin/input__save'))

def passMsg = WebUI.getText(findTestObject('TC018-Thêm Category khi thiếu trường bắt buộc/Page_Add categogy  Django site admin/li_This field is required'))

WebUI.verifyMatch(passMsg, 'This field is required.', false)
