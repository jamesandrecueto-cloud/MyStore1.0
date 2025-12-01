package com.nttdata.mystore.utilities.website;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.pages.PageObject;



public class Website extends PageObject{

   //@Steps(Shared = true)
    //PageObject page;

    @Step("Navegar a la URL")
    public void navigateTo(String url) {
        setDefaultBaseUrl(url);
        open();

    }
}
