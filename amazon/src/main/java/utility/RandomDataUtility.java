package utility;

import com.github.javafaker.Faker;

public class RandomDataUtility {
Faker fake= new Faker();  //Faker class
	
	public String randomUserName() {
		return fake.name().username();  
	}
	
	public String randomEmailid() {
		return fake.internet().emailAddress();
	}
	
	public String randomFullName() {
		return fake.name().fullName();
	}
	
	public String randomAddress() {
		return fake.address().fullAddress();
	}
	
	public String randomMobileNumber() {
		return fake.phoneNumber().cellPhone();
	}
	
	public String randomProduct() {
		return fake.commerce().productName();
	}
	
}
