package com.stockforge.exception;

public class AuthorizationException extends StockForgeException{
	public AuthorizationException(String msg) {
		super(msg);
	}
	public AuthorizationException(String msg, Throwable cause) {
		super(msg,cause);
	}
}
