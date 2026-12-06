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

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm'))

// Đọc dữ liệu Excel lưu vào biến testData
def testData = findTestData('Test Data_TC006')

def ActualItemTitle = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_Iphone X'))

//testData.getValue(1, 1) ==> chỉ lấy giá trị cột 1 hàng 1
//Nếu ActualItemTitle = ExpectedItemTitle(testData.getValue(1, 1).trim()) ==> true không thì false
WebUI.verifyMatch(ActualItemTitle, testData.getValue(1, 1).trim(),false)

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm_1'))

def ActualItemTitle1 = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_Iphone 11 pro Max'))

//Nếu ActualItemTitle = ExpectedItemTitle(testData.getValue(1, 2).trim()) ==> true không thì false
WebUI.verifyMatch(ActualItemTitle1, testData.getValue(1, 2).trim(), false)

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm_2'))

def ActualItemTitle2 = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_Iphone 12 pro max'))


WebUI.verifyMatch(ActualItemTitle2, testData.getValue(1, 3).trim(),false)

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm_3'))

def ActualItemTitle3 = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_Samsung Galaxy S20'))


WebUI.verifyMatch(ActualItemTitle3, testData.getValue(1, 4).trim(), false)

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm_4'))

def ActualItemTitle4 = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_Samsung Galaxy S23'))


WebUI.verifyMatch(ActualItemTitle4, testData.getValue(1, 5).trim(), false)

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm_5'))

def ActualItemTitle5 = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_Ipad 9 Pro'))


WebUI.verifyMatch(ActualItemTitle5, testData.getValue(1, 6).trim(), false)

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm_6'))

def ActualItemTitle6 = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_iPad Pro M1 11 inch WiFi Cellular 2TB (2021'))


WebUI.verifyMatch(ActualItemTitle6, testData.getValue(1, 7).trim(), false)

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm_7'))

def ActualItemTitle7 = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_Samsung Galaxy Tab S8 Ultra'))


WebUI.verifyMatch(ActualItemTitle7, testData.getValue(1, 8).trim(), false)

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Trang ch'))

WebUI.click(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/a_Xem chi tit sn phm_8'))

def ActualItemTitle8 = WebUI.getText(findTestObject('TC006-Mở chi tiết sản phẩm đang hiển thị/Page_CTUT SHOP/font_iMac 27 inch 2013'))


WebUI.verifyMatch(ActualItemTitle8, testData.getValue(1, 9).trim(), false)

// Kiểm tra kết quả
WebUI.closeBrowser(null)
