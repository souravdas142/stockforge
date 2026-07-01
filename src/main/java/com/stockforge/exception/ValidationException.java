package com.stockforge.exception;

public class ValidationException extends StockForgeException{
	public ValidationException(String msg) {
		super(msg);
	}
	public ValidationException(String msg, Throwable cause) {
		super(msg,cause);
	}
}
