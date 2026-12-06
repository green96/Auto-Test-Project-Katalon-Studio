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

WebUI.click(findTestObject('TC007-Mở chi tiết từ nhiều sản phẩm khác nhau/Page_CTUT SHOP/a_Xem chi tit sn phm'))

def ActualItemTitle1 = WebUI.getText(findTestObject('TC007-Mở chi tiết từ nhiều sản phẩm khác nhau/Page_CTUT SHOP/font_Iphone 11 pro Max'))

WebUI.verifyMatch(ActualItemTitle1, 'IPHONE 11 PRO MAX', false)

WebUI.click(findTestObject('TC007-Mở chi tiết từ nhiều sản phẩm khác nhau/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC007-Mở chi tiết từ nhiều sản phẩm khác nhau/Page_CTUT SHOP/a_Xem chi tit sn phm_1'))

def ActualItemTitle2 = WebUI.getText(findTestObject('TC007-Mở chi tiết từ nhiều sản phẩm khác nhau/Page_CTUT SHOP/font_Iphone 12 pro max'))

WebUI.verifyMatch(ActualItemTitle2, 'IPHONE 12 PRO MAX', false)

WebUI.closeBrowser(null)
