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

WebUI.setEncryptedText(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Log in  Django site admin/input_Password'), '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Log in  Django site admin/input_Password'))

WebUI.setText(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Log in  Django site admin/input_Username'), 'nbduy')

WebUI.click(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Site administration  Django site admin/a_Products'))

WebUI.click(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Select product to change  Django site admin/a_Add product'))

WebUI.setText(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Add product  Django site admin/input_Name'), 'ProductPriceTest')

WebUI.setText(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Add product  Django site admin/input_Price'), '-100000')

WebUI.click(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Add product  Django site admin/option_My tnh'))

WebUI.click(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Add product  Django site admin/input__save'))

def Msg = WebUI.getText(findTestObject('TC045-Nhập giá sản phẩm âm/Page_Select product to change  Django site admin/li_The product ProductPriceTest was added succ'))

WebUI.verifyMatch(Msg, 'The product “ProductPriceTest” was rejected because the price cannot be negative. Please enter a valid price.', false)