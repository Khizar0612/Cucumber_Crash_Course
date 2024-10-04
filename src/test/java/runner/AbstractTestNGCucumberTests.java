package runner;

import org.testng.annotations.DataProvider;

public abstract class AbstractTestNGCucumberTests {
    protected Object[][] scenarios() {

        return null;
    }

    @DataProvider(parallel = true)
    public abstract Object[][] scenario();
}
