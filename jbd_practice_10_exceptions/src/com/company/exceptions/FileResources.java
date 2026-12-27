package com.company.exceptions;

public class FileResources implements AutoCloseable {

	public FileResources() {
		System.out.println("file opened");
	}

	public void readFile() {
		System.out.println("Reading file");
		throw new RuntimeException("file reading failed::");
	}

	@Override
	public void close() throws Exception {

		System.out.println("Closing file");
		throw new RuntimeException("closing file failed::");
	}

}
