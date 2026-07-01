package com.stockforge.exception;

public class BusinessException extends StockForgeException{
	public BusinessException(String msg) {
		super(msg);
	}
	public BusinessException(String msg, Throwable cause) {
		super(msg,cause);
	}
}
