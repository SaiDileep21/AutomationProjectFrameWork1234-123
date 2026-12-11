package com.automation_project1;

import org.testng.annotations.Test;

public class ContactTest {

    @Test
    public void createContact() {

        String browser = System.getProperty("browser");
        String url = System.getProperty("url");
        String username = System.getProperty("username");
        String password = System.getProperty("password");

        System.out.println("Browser: " + browser);
        System.out.println("URL: " + url);
        System.out.println("Username: " + username);
        System.out.println("Password received: " + (password != null));

        System.out.println("execute create contact");
    }

    @Test
    public void editContact() {
        System.out.println("contact is edited");
    }

    @Test
    public void deleteContact() {
        System.out.println("execute delete contact");
    }
}
