package com.runner;

import com.base.BaseClass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(features= ".\\src\\test\\resources\\com.feature",
    glue= {"com.stepdefinition","hooks"},
publish = true,
dryRun = true,
plugin = {"json:Nakuri/Nakuri.json",
"html:Nakuri/Nakuri.html","pretty","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"})

public class NakuriRunner extends BaseClass {
}