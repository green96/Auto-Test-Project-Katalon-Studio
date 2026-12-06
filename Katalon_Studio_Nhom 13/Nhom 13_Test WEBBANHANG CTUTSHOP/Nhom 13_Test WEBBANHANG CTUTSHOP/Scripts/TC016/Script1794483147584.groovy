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
//import thư viện Selenium WebDriver ==> để sử dụng các hàm,thuộc tính... của Selenium WebDriver trực tiếp bên trong Katalon Studio (VD: getTitle(),findElements(By.tagName("h1"))...)
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.WebDriver as WebDriver
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.By as By

WebUI.openBrowser(null)

WebUI.navigateToUrl('http://127.0.0.1:8000/admin')

// Lấy WebDriver từ Katalon
// Phóng to cửa sổ trình duyệt
WebUI.maximizeWindow()

WebDriver driver = DriverFactory.getWebDriver()

/*
Các phương thức thường dùng
Code											Kết quả
driver.getTitle()								Title của trang HTML
driver.findElements(By.tagName("h1"))			Tất cả H1
driver.findElements(By.cssSelector("h1,h2,h3"))	Tất cả H1, H2, H3
driver.findElements(By.tagName("a"))			Tất cả liên kết
driver.findElements(By.tagName("button"))		Tất cả nút
 */
// Hàm lấy tất cả tên sản phẩm đang hiển thị
def getProductTitles = {
	List<WebElement> titles = driver.findElements(By.cssSelector('h6 strong'))

	List<String> productNames = []

	for (WebElement title : titles) {
		if (title.isDisplayed()) {
			productNames.add(title.getText())
		}
	}
	
	println('Danh sách sản phẩm: ' + productNames)

	return productNames
}

WebUI.setEncryptedText(findTestObject('TC016-Chuyển từ Admin sang Guest bằng View Site/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeH+28M2cy1qyQ==')

WebUI.setEncryptedText(findTestObject('TC016-Chuyển từ Admin sang Guest bằng View Site/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.setText(findTestObject('TC016-Chuyển từ Admin sang Guest bằng View Site/Page_Log in  Django site admin/input_Username'), 
    'nbduy')

WebUI.click(findTestObject('TC016-Chuyển từ Admin sang Guest bằng View Site/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC016-Chuyển từ Admin sang Guest bằng View Site/Page_Site administration  Django site admin/a_View site'))

//Lưu danh sách sản phẩm đã return từ hàm getProductTitles vào biến ActualDefaultcategory
def ActualDefaultcategory = getProductTitles()

// Chuyển Biến ExpectedDefaultResult String thành List đề so sánh với ActualDefaultcategory
def ExpectedList = ExpectedDefaultResult.replaceAll('^\\[|\\]$', '').split(',\\s*').collect({
		it.trim()
	})

// Kiểm tra kết quả
WebUI.verifyEqual(ActualDefaultcategory, ExpectedList)

// Kiểm tra kết quả
WebUI.closeBrowser(null)

