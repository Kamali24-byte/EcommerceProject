package hooks;

import io.cucumber.java.*;

public class Hooks {

    @Before
    public void beforeScenario() {
        System.out.println("Before Scenario");
    }

    @After
    public void afterScenario() {
        System.out.println("After Scenario");
    }

    @BeforeStep
    public void beforeStep() {
        System.out.println("Before Step");
    }

    @AfterStep
    public void afterStep() {
        System.out.println("After Step");
    }
}