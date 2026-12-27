package com.company.exceptions;

public class FileResourseApplication {

	public static void main(String[] args) throws Exception {
		
		try(FileResources resourseFile =  new FileResources() ){
			
			resourseFile.readFile();
			
		} catch (RuntimeException e) {
			System.out.println("primary exception :" + e.getMessage());
			System.out.println("number of supressed exception: "+ e.getSuppressed().length);
			
			for(Throwable supp: e.getSuppressed()) {
				System.out.println("supressed exception : "+ supp);
			}
		}
	}
}
