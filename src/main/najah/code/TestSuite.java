package main.najah.code;

import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.jupiter.api.DisplayName;

@Suite
@SelectPackages("main.najah.test")
@DisplayName("All Tests")
class TestSuite {

}
