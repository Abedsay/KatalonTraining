<?xml version="1.0" encoding="UTF-8"?>
<TestSuiteEntity>
   <description></description>
   <name>multi tcs</name>
   <tag></tag>
   <isRerun>false</isRerun>
   <mailRecipient></mailRecipient>
   <numberOfRerun>3</numberOfRerun>
   <pageLoadTimeout>10</pageLoadTimeout>
   <pageLoadTimeoutDefault>true</pageLoadTimeoutDefault>
   <rerunFailedTestCasesOnly>false</rerunFailedTestCasesOnly>
   <rerunImmediately>true</rerunImmediately>
   <testSuiteGuid>a9a13af3-89b2-4860-957b-73ded8a76a6e</testSuiteGuid>
   <testCaseLink>
      <guid>c2cbee90-7866-40dd-88ac-7e4986e14abf</guid>
      <isReuseDriver>false</isReuseDriver>
      <isRun>true</isRun>
      <testCaseId>Test Cases/Data Driven/airbnb automation</testCaseId>
      <testDataLink>
         <combinationType>ONE</combinationType>
         <id>03809c24-7ba5-4bb9-a2b9-eac4d10fc073</id>
         <iterationEntity>
            <iterationType>ALL</iterationType>
            <value></value>
         </iterationEntity>
         <testDataId>Data Files/cities</testDataId>
      </testDataLink>
      <testDataLink>
         <combinationType>ONE</combinationType>
         <id>00fe2c11-5d67-4982-8ed6-09605521c18c</id>
         <iterationEntity>
            <iterationType>ALL</iterationType>
            <value></value>
         </iterationEntity>
         <testDataId>Data Files/db cities</testDataId>
      </testDataLink>
      <testDataLink>
         <combinationType>ONE</combinationType>
         <id>eca75940-81da-4460-b143-ff8459a817fe</id>
         <iterationEntity>
            <iterationType>ALL</iterationType>
            <value></value>
         </iterationEntity>
         <testDataId>Data Files/excel cities</testDataId>
      </testDataLink>
      <usingDataBindingAtTestSuiteLevel>true</usingDataBindingAtTestSuiteLevel>
      <variableLink>
         <testDataLinkId>03809c24-7ba5-4bb9-a2b9-eac4d10fc073</testDataLinkId>
         <type>DATA_COLUMN</type>
         <value>city</value>
         <variableId>e0265bf2-73df-4f45-b917-8a587f11ed3e</variableId>
      </variableLink>
      <variableLink>
         <testDataLinkId>00fe2c11-5d67-4982-8ed6-09605521c18c</testDataLinkId>
         <type>DATA_COLUMN</type>
         <value>expectedResult</value>
         <variableId>b338a781-91c1-4946-a16a-b6c5978a7542</variableId>
      </variableLink>
   </testCaseLink>
</TestSuiteEntity>
