package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

// @beforesuite
	// @beforeclass
	// @beforetest
	// @beforemethod
	// @test
	// @aftermethod
	// @aftertest
	// @afterclass
	// @aftersuite

public class TestNgDemo {
	
	@BeforeTest
	public void setUp() 
	{
	   System.out.println("Browser opening");	
	}
	@BeforeMethod
	public void urlLoading() {
		
		System.out.println("Open url");
	}
	@Test(priority=3)
	public void test1(){
		System.out.println("Test 1");
		
	}
	@Test(priority=2, invocationCount = 3)
	public void test2(){
		System.out.println("Test 2");
		
	}
	@Test(priority=4, enabled = false)// can give true so it will run
	public void test3(){
		System.out.println("Test 3");
		
	}
	@Test(priority=1, groups = "smoke")
	public void test4(){
		System.out.println("Test 4");
		
	}
	@Test(groups = {"smoke","sanity"})
	public void test5() {
		System.out.println("Test 5");
	}
	
	@AfterMethod
	public void aftermethod() {
		System.out.println("Test Report");
	}
	@AfterTest
	public void tearDown() {
		System.out.println("Browser closing");
	}
} // if we doesnt give priority it will run first
