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

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.util.KeywordUtil

// Step 1 - POST /user - Create user 
def createResponse = WS.sendRequest(findTestObject('POST_CreateUser'))
WS.verifyResponseStatusCode(createResponse, 200)
KeywordUtil.logInfo("created user success")

// Step 2 - Get /user/{username} - Get user by username
WebUI.delay(2)
def getResponse = WS.sendRequest(findTestObject('GET_UserByUsername'))
WS.verifyResponseStatusCode(getResponse, 200)
WS.verifyElementPropertyValue(getResponse, 'username', 'darma')
KeywordUtil.logInfo("user retrieved success")

// Step 3 Put /user/{username} - Updated user 
def updateResponse = WS.sendRequest(findTestObject('PUT_UpdateUser'))
WS.verifyResponseStatusCode(updateResponse, 200)
KeywordUtil.logInfo("user updated success")

// Step 4 - Verify update
WebUI.delay(2)
def verifyResponse = WS.sendRequest(findTestObject('GET_UserByUsername'))
WS.verifyResponseStatusCode(verifyResponse, 200)
WS.verifyElementPropertyValue(verifyResponse, 'lastName', 'lastdarma')
KeywordUtil.logInfo("update user success")
