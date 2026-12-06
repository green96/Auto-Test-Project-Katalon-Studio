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

WebUI.navigateToUrl('http://127.0.0.1:8000/')

// Phóng to cửa sổ trình duyệt
WebUI.maximizeWindow()

WebUI.setText(findTestObject('TC003-Tìm sản phẩm với tên tồn tại/Page_CTUT SHOP/input_Search'), SearchText)

WebUI.click(findTestObject('TC003-Tìm sản phẩm với tên tồn tại/Page_CTUT SHOP/button_Tm'))

def actualText = WebUI.getText(findTestObject('TC003-Tìm sản phẩm với tên tồn tại/Page_CTUT SHOP/strong_Samsung Galaxy Tab S8 Ultra_1'))

//So Sánh 2 cái
//Nếu actualText = ExpectedSearchResults ==> true không thì false
WebUI.verifyMatch(actualText, ExpectedSearchResults, false)

WebUI.closeBrowser(null)