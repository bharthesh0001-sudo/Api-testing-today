package tests.data;

import org.testng.annotations.DataProvider;

public class TestDataProvider {
    @DataProvider(name="UserData")

    public Object[][] userData(){
        return  new Object[][]{
                {"Bharthesh","QA"},
                {"Ravi","Automation"}

        };
    }

}
