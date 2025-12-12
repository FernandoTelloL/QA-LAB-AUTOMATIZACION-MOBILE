package com.ct.mobile.view;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;


public class ProductGalleryView {

    public static By getProductByContentDesc(String contentDesc) {
        return AppiumBy.accessibilityId(contentDesc);
    }


    public static By getCartBadge() {
        return By.id("com.saucelabs.mydemoapp.android:id/cartTV");
    }
}



