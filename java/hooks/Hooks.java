package hooks;

import BaseClass.baseclass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks extends baseclass {

    @Before
    public void startBrowser() throws IOException {

        loadconfig();
        setup();
    }

    @After
    public void closeBrowser() {

        tearDown();
    }
}