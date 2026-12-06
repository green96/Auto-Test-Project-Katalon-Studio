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
//Import thư viện Selenium WebDriver + XPath
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By
import com.kms.katalon.core.webui.driver.DriverFactory

WebUI.openBrowser(null)

WebUI.navigateToUrl('http://127.0.0.1:8000/admin/login/?next=/admin/')

WebUI.setEncryptedText(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Log in  Django site admin/input_Password'))

WebUI.setText(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Log in  Django site admin/input_Username'), 
    'nbduy')

WebUI.click(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Site administration  Django site admin/a_Categogys'))

WebDriver driver = DriverFactory.getWebDriver()
//Tìm theo Xpath
String existCategory = driver.findElement(
	By.xpath("//table[@id='result_list']//a[normalize-space()='Laptop']")
).getText().trim()

println("Existing Category: " + existCategory)

WebUI.click(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Select categogy to change  Django site admin/a_Add categogy'))

WebUI.setText(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Add categogy  Django site admin/input_Name'), 
    'Laptop')

WebUI.setText(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Add categogy  Django site admin/input_Slug'), 
    'pc')

WebUI.click(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Add categogy  Django site admin/input__save'))

def acutualMsg = WebUI.getText(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Select categogy to change  Django site admin/li_The categogy Laptop was added successfully'))

def newCategory = WebUI.getText(findTestObject('TC044-Thêm Category trùng tên đã tồn tại/Page_Select categogy to change  Django site admin/a_Laptop_1'))

//Nếu existCategory khác newCategory ==> true(pass) ngược lại thì false(fail)
WebUI.verifyNotMatch(existCategory, newCategory, false)

WebUI.verifyMatch(acutualMsg, 'name already exists', false)

