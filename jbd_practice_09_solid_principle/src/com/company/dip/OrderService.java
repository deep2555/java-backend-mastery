package com.company.dip;

public class OrderService {

	private OrderRepository order;
	

	public OrderService(OrderRepository order) {
		this.order = order;
	}


	void orderPlaced(int orderId) {
		System.out.println(orderId + " order placed successfull");
		order.saveOrder(orderId);
	}
	
}
