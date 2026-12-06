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

WebUI.setEncryptedText(findTestObject('TC022-Hủy thao tác xóa Category/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC022-Hủy thao tác xóa Category/Page_Log in  Django site admin/input_Password'))

WebUI.setText(findTestObject('TC022-Hủy thao tác xóa Category/Page_Log in  Django site admin/input_Username'), 'nbduy')

WebUI.click(findTestObject('TC022-Hủy thao tác xóa Category/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC022-Hủy thao tác xóa Category/Page_Site administration  Django site admin/a_Categogys'))

WebUI.click(findTestObject('TC022-Hủy thao tác xóa Category/Page_Select categogy to change  Django site admin/a_CAT_NHOMXX_KEEP01'))

WebUI.click(findTestObject('TC022-Hủy thao tác xóa Category/Page_CAT_NHOMXX_KEEP01  Change categogy  Django site admin/a_Delete'))

WebUI.click(findTestObject('TC022-Hủy thao tác xóa Category/Page_Are you sure  Django site admin/a_No, take me back'))

WebUI.click(findTestObject('TC022-Hủy thao tác xóa Category/Page_CAT_NHOMXX_KEEP01  Change categogy  Django site admin/a_Categogys'))

def ActualcategogyMsg = WebUI.getText(findTestObject('TC022-Hủy thao tác xóa Category/Page_Select categogy to change  Django site admin/a_CAT_NHOMXX_KEEP01'))

WebUI.verifyMatch(ActualcategogyMsg, 'CAT_NHOMXX_KEEP01', false)

//Lưu ý sẽ click cái đầu tiên để KEEP

