package selenium;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.Test;

public class Testing3 {
	SoftAssert softAssert = new SoftAssert();
  @Test(priority=1) //create new user test@test.com
  public void createUser()
  {
	  System.out.println("I'm in home test");
	  System.out.println("Before Assretion");
	  Assert.assertTrue(4>3, "Verifying element");//we use regular assert in industry
	  System.out.println("After Assertion");
	  Assert.assertEquals("abc", "abc"); 
	  System.out.println("After Second assert");
  }
  
  @Test (priority=2)//edit user test@test.com
  public void editUser()
  {
	  System.out.println("Before Assretion");
	  softAssert.assertTrue(2>3,"Verifying Element");
	  System.out.println("After Assertion");
	  softAssert.assertAll();//similar to error collector in junit , without this line failures will not occur
  }
 @Test(priority=3) //Delete user test@test.com
  public void deleteUser()
  {
	  System.out.println("I'm in end test");
	  System.out.println("Before Assertion");
	  softAssert.assertTrue(2>3, "Verifying element1");//we use regular assert in industry
	  System.out.println("After Assertion");
	  softAssert.assertEquals("abc", "abc1"); 
	  System.out.println("After Second assert");
	  softAssert.assertAll();
  }
}
