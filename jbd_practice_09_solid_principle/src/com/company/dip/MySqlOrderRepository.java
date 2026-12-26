package com.company.dip;

public class MySqlOrderRepository implements OrderRepository{

	@Override
	public void saveOrder(int orderId) {
		System.out.println("Order saved in MySQL: "+ orderId);
		
	}

	
}
