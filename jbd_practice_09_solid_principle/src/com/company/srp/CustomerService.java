package com.company.srp;

public class CustomerService {

	CustomerValidator cust = new CustomerValidator();
	CustomerRepository custRepo = new CustomerRepository();
	NotificationService notify = new NotificationService();
	
	void registerCustomer(String name, String email) {
		
		if(cust.validate(name, email)) {
			custRepo.saveCustomer(name, email);
			notify.sendWelcomeEmail(email);
		}else {
			throw new IllegalArgumentException("problem saving the customer");
		}
		
		
	}
}
