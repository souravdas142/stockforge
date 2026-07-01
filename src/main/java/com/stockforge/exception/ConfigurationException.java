package com.stockforge.exception;

public class ConfigurationException extends StockForgeException {
	public ConfigurationException(String msg) {
		super(msg);
	}
	
	public ConfigurationException(String msg, Throwable cause) {
		super(msg,cause);
	}
}
