package com.stockforge.exception;

public class DatabaseException extends StockForgeException{
	public DatabaseException(String msg) {
		super(msg);
	}
	public DatabaseException(String msg, Throwable cause) {
		super(msg,cause);
	}
}
