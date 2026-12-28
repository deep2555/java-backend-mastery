package com.company.bank;

import java.util.List;

public class AccountBackupService {

	public static <T> void  backupAccount(List<? extends T> source, 
			List<? super T> destination){
		
		for (T data :source) {
			destination.add(data);
		}
		System.out.println("backup complete successfull");

	}
}
