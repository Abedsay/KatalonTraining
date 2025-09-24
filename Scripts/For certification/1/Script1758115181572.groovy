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

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('https://example.com')
WebUI.verifyTextPresent('Example Domain', false)
WebUI.closeBrowser()

//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'sads' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'sads')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'dd' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'dd')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'sd' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'sd')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 's' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 's')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'a' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'a')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'football' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'football')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'x' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'x')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'google' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'google')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'youtube' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'youtube')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)
//// Open browser with Google homepage
//WebUI.openBrowser('https://www.google.com')
//// Set text 'Katalon' in the Google search input field
//WebUI.setText(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), 'Katalon')
//// Send ENTER key to perform the search
//WebUI.sendKeys(findTestObject('Object Repository/testObjects Youtube/Page_YouTube/input_Skip navigation_search_query'), Keys.ENTER)

