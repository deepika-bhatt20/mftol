package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/com/features",
glue={"com.stepdefinitions","com.helper"},
tags="@test",
plugin= "json:target/jsonReports/testreport.json")


public class Testrunner {

}
//this is  my flaky test sometimes its passes and sometimes its fails chexk it later how to apy wait 