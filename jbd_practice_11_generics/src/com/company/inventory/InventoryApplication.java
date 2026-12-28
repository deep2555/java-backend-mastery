package com.company.inventory;

import java.util.ArrayList;
import java.util.List;

public class InventoryApplication {

	public static void main(String[] args) {

		List<ElectronicProduct> electronicColl = new ArrayList<>();
		List<ClothingProduct> clothCollec = new ArrayList<>();

		electronicColl.add(new ElectronicProduct(1001, "Laptop", 1200, 24));
		electronicColl.add(new ElectronicProduct(1002, "Mobile", 800, 12));
		electronicColl.add(new ElectronicProduct(1003, "Television", 1500, 36));

		clothCollec.add(new ClothingProduct(2001, "T-shirt", 30, "M"));
		clothCollec.add(new ClothingProduct(2002, "Jacket", 120, "L"));
		clothCollec.add(new ClothingProduct(2003, "Jeans", 60, "XL"));

		System.out.println(InventoryService.calculateInventoryValue(electronicColl));
		System.out.println(InventoryService.calculateInventoryValue(clothCollec));

		List<Product> destination = new ArrayList<>();

		InventoryService.transferProducts(electronicColl, destination);
		InventoryService.transferProducts(clothCollec, destination);

		System.out.println("destination: " + destination);

		System.out.println("Total source accounts: " + electronicColl.size());

		System.out.println("Total backup accounts: " + destination.size());

		System.out.println("Electronics count: " 
		        + InventoryService.countItems(electronicColl));

		System.out.println("Clothing count: " 
		        + InventoryService.countItems(clothCollec));

		System.out.println("Warehouse count: " 
		        + InventoryService.countItems(destination));

		
	}

}
