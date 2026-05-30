package Pages;

import BaseClass.baseclass;
import Locators.loginlocators;

public class loginpage extends baseclass {

    loginlocators loginlocator;

    public loginpage() {

        loginlocator = new loginlocators(driver);
    }

    public void entercredentials(String username , String password){

        loginlocator.email.sendKeys(username);
        loginlocator.pass.sendKeys(password);
    }

    public void clicksignin(){

        loginlocator.signinbtn.click();
    }
}