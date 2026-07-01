package com.stockforge.exception;

public class StockForgeException extends RuntimeException {

	public StockForgeException(String msg) {
		
		super(msg);
	}
	public StockForgeException(String msg, Throwable cause) {
		super(msg,cause);
	}
}
