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
//import Web driver
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.WebDriverWait
import org.openqa.selenium.support.ui.ExpectedConditions
import java.time.Duration
WebUI.openBrowser(null)

WebUI.navigateToUrl('http://127.0.0.1:8000/admin/login/?next=/admin/')

WebUI.setText(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Log in  Django site admin/input_Username'), 
    'nbduy')

WebUI.setEncryptedText(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Log in  Django site admin/input_Password'), 
    '3n8BkLzOQeHPGOzrvSM+nA==')

WebUI.click(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Log in  Django site admin/input_submit'))

WebUI.click(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Site administration  Django site admin/a_Users'))

WebUI.click(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Select user to change  Django site admin/a_Add user'))

// Lấy WebDriver hiện tại của Katalon
def driver = DriverFactory.getWebDriver()

// Chờ ô Username xuất hiện
def wait = new WebDriverWait(driver, Duration.ofSeconds(10))

def username = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.name('username')
    )
)

// Xóa dữ liệu cũ
username.clear()

// Nhập Username sai định dạng
username.sendKeys('UserName!')

WebUI.setEncryptedText(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Add user  Django site admin/input_Password'), 
    '+kxG8kHOm0tOjZYhNujPPA==')

WebUI.setEncryptedText(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Add user  Django site admin/input_Password confirmation'), 
    '+kxG8kHOm0tOjZYhNujPPA==')

WebUI.click(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Add user  Django site admin/input__save'))

def UsernameMsg = WebUI.getText(findTestObject('TC037-Thêm người dùng với username sai định dạng/Page_Add user  Django site admin/li_Enter a valid username. This value may contai'))

WebUI.verifyMatch(UsernameMsg, 'Enter a valid username. This value may contain only letters, numbers, and @/./+/-/_ characters.', false)

//Required. 150 characters or fewer. Letters, digits and @/./+/-/_ only.
