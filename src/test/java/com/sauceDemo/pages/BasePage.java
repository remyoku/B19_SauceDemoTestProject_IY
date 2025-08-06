package com.sauceDemo.pages;

import com.sauceDemo.utilities.Driver;
import org.openqa.selenium.devtools.v133.page.Page;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    public BasePage (){
        PageFactory.initElements(Driver.get(),this);
    }
}
