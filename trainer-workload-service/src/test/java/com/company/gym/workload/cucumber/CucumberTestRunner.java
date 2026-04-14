package com.company.gym.workload.cucumber;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber") //JUnit needs to use Cucumber
@SelectClasspathResource("features") //the folder with my scenario
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.company.gym.workload.cucumber") //here my classes Steps for linking scenario and code
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-reports.html") //report in target folder
public class CucumberTestRunner {

}