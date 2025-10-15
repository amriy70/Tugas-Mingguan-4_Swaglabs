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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.saucedemo.com/v1/index.html')

'Masukkan username "standard_user"'
WebUI.setText(findTestObject('login-page/fieldUsername'), 'standard_user')

'Masukkan password "secret_sauce"'
WebUI.setText(findTestObject('login-page/fieldPassword'), 'secret_sauce')

'Klik button "Login"'
WebUI.click(findTestObject('login-page/buttonLogin'))

'verifikasi login berhasil, dan menampilkan page inventory product'
WebUI.verifyElementText(findTestObject('inventory-page/labelProducts'), 'Products')

'Klik button add to cart'
WebUI.click(findTestObject('Object Repository/inventory-page/buttonAddToCart'))

'Ikon keranjang menunjukkan item produk bertambah'
WebUI.verifyElementText(findTestObject('Object Repository/inventory-page/textviewTotalCart'), '1')

'Klik ikon keranjang untuk melanjutkan ke page "cart"'
WebUI.click(findTestObject('Object Repository/inventory-page/textviewTotalCart'))

'Verifikasi sudah berada di page "cart"'
WebUI.verifyElementText(findTestObject('Object Repository/cart-page/headerYourCart'), 'Your Cart')

'Klik button checkout untuk melanjutkan ke page "checkout information"'
WebUI.click(findTestObject('Object Repository/cart-page/buttonCheckout'))

'Verifikasi sudah berada di page "checkout information"'
WebUI.verifyElementText(findTestObject('Object Repository/checkout step one (checkout information)-page/headerCheckoutYourInformation'), 
    'Checkout: Your Information')

'buyer tidak mengisi informasi first name'
WebUI.setText(findTestObject('Object Repository/checkout step one (checkout information)-page/inputCheckoutFirstname'), 
    '')

'buyer tidak mengisi informasi last name'
WebUI.setText(findTestObject('Object Repository/checkout step one (checkout information)-page/inputCheckoutLastname'), '')

'buyer tidak mengisi informasi postal code'
WebUI.setText(findTestObject('Object Repository/checkout step one (checkout information)-page/inputCheckoutPostalcode'), 
    '')

WebUI.click(findTestObject('checkout step one (checkout information)-page/buttonContinue'))

'menampilkan pesan Error: First Name is required'
WebUI.verifyElementText(findTestObject('checkout step one (checkout information)-page/messageErrorFirstname is required'), 'Error: First Name is required')

WebUI.closeBrowser()

