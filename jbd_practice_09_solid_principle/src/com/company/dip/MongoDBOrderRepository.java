package com.company.dip;

public class MongoDBOrderRepository implements OrderRepository {


	@Override
	public void saveOrder(int orderId) {
		System.out.println("Order saved in MongoDB :" + orderId);
	}

}
