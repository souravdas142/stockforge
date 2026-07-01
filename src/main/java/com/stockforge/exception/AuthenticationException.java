package com.stockforge.exception;

public class AuthenticationException extends StockForgeException{
	public AuthenticationException(String msg) {
		super(msg);
	}
	public AuthenticationException(String msg, Throwable cause) {
		super(msg,cause);
	}
}
