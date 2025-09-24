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

// Open browser with the URL https://wikipedia.org
WebUI.openBrowser('https://wikipedia.org')

// Set text "Software testing" in the search input field
WebUI.setText(findTestObject('Object Repository/Airbnb Pages/Page_search/input_Where_bigsearch-query-location-input'), 'Software testing')

// Send ENTER key to perform the search
WebUI.sendKeys(findTestObject('Object Repository/Airbnb Pages/Page_search/input_Where_bigsearch-query-location-input'), Keys.ENTER)

// Verify that the article title contains "Software testing"
WebUI.verifyTextPresent('Software testing', false)

// Close the browser
WebUI.closeBrowser()
// Open browser with the URL https://wikipedia.org
WebUI.openBrowser('https://wikipedia.org')

// Set text "Software testing" in the search input field
WebUI.setText(findTestObject('Object Repository/Airbnb Pages/Page_search/input_Where_bigsearch-query-location-input'), 'Software testing')

// Send ENTER key to perform the search
WebUI.sendKeys(findTestObject('Object Repository/Airbnb Pages/Page_search/input_Where_bigsearch-query-location-input'), Keys.ENTER)

// Verify that the article title contains "Software testing"
WebUI.verifyTextPresent('Software testing', false)

// Close the browser
WebUI.closeBrowser()
// Open browser with the URL https://wikipedia.org
WebUI.openBrowser('https://wikipedia.org')

// Set text "Software testing" in the search input field
WebUI.setText(findTestObject('Object Repository/Airbnb Pages/Page_search/input_Where_bigsearch-query-location-input'), 'Software testing')

// Send ENTER key to perform the search
WebUI.sendKeys(findTestObject('Object Repository/Airbnb Pages/Page_search/input_Where_bigsearch-query-location-input'), Keys.ENTER)

// Verify that the article title contains "Software testing"
WebUI.verifyTextPresent('Software testing', false)

// Close the browser
WebUI.closeBrowser()
// Open browser with the URL https://stackoverflow.com
WebUI.openBrowser('https://stackoverflow.com')

// Verify that the text "Questions" is present on the page
WebUI.verifyTextPresent('Questions', false)

// Close the browser
WebUI.closeBrowser()
// Open browser with the URL https://google.com
WebUI.openBrowser('https://google.com')

// Set text "Katalon Studio" in the search input field
WebUI.setText(findTestObject('Object Repository/Airbnb Pages/Page_search/input_Where_bigsearch-query-location-input'), 'Katalon Studio')

// Send ENTER key to perform the search
WebUI.sendKeys(findTestObject('Object Repository/Airbnb Pages/Page_search/input_Where_bigsearch-query-location-input'), Keys.ENTER)

// Verify that the search results page contains the text "Katalon Studio"
WebUI.verifyTextPresent('Katalon Studio', false)

// Close the browser
WebUI.closeBrowser()
// Open browser with the URL https://katalon.com
WebUI.openBrowser('https://katalon.com')

// Verify that the text "Katalon" is present on the page
WebUI.verifyTextPresent('Katalon', false)

// Close the browser
WebUI.closeBrowser()
// Open browser with the URL https://katalon.com
WebUI.openBrowser('https://katalon.com')

// Verify that the text "Katalon" is present on the page
WebUI.verifyTextPresent('Katalon', false)

// Close the browser
WebUI.closeBrowser()
// Open browser with the URL https://example.com
WebUI.openBrowser('https://example.com')

// Verify that the text "Example Domain" is present on the page
WebUI.verifyTextPresent('Example Domain', false)

// Close the browser
WebUI.closeBrowser()