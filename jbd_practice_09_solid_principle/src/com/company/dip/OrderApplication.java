package com.company.dip;

public class OrderApplication {

	public static void main(String[] args) {
		
		OrderService order = new OrderService(new MySqlOrderRepository());
		order.orderPlaced(1001);
		
		OrderService order2 = new OrderService(new MongoDBOrderRepository());
		order2.orderPlaced(1002);
	}
}
