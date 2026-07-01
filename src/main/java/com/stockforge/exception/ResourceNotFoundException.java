package com.stockforge.exception;

public class ResourceNotFoundException extends StockForgeException{
	public ResourceNotFoundException(String msg) {
		super(msg);
	}
	public ResourceNotFoundException(String msg, Throwable cause) {
		super(msg,cause);
	}
}
