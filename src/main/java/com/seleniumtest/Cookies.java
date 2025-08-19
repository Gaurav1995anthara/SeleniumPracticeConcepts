package com.seleniumtest;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://text-compare.com/");
		
		//getCookies
		Set<Cookie> cookie = driver.manage().getCookies();
		System.out.println(cookie.size());
		
		for(Cookie i : cookie) {
			System.out.println("Domain : "+i.getDomain());
			System.out.println("Nmae : " +i.getName());
			System.out.println("Value : "+i.getValue());
		}
		
		//Add Cookie
		Cookie co = new Cookie("gaurav","1234");
		driver.manage().addCookie(co);
		
		//Delete particular cookie (object)
		driver.manage().deleteCookie(co);
		
		// delete particular cookie with name
		driver.manage().deleteCookieNamed("gaurav");
		
		//delete all the cookie
		driver.manage().deleteAllCookies();
		
	}

}
