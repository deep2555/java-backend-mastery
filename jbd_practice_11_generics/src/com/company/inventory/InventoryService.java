package com.company.inventory;

import java.util.List;

public class InventoryService {

	// first method T
	public static double calculateInventoryValue(List<? extends Product> collect) {
		double totalPrice = 0;

		for (Product coll : collect) {
			System.out.println(coll);
			totalPrice += coll.getProductPrice();
		}
		return totalPrice;

	}
	// second method

	public static <T> void transferProducts(List<? extends T> source, List<? super T> destination) {

		for (T data : source) {
			destination.add(data);
		}
		System.out.println("backup in destination successfull");
	}

	public static int countItems(List<?> items) {

		return items.size();
	}
}
