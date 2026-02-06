package com.kafka.consumer;

import java.io.Serializable;

public final class ConversionModel implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private final String id;
	private final String from;
	private final String to;
	private final int quantity;
	private final Double rate;
	private final double totalAmount;
	

	public ConversionModel() {
		
		super();
		this.id = "";
		this.from = "";
		this.to = "";
		this.quantity = 0;
		this.rate = null;
		this.totalAmount = 0.0;
	}

	public ConversionModel(String id, String from, String to, int quantity, double rate, double totalAmount) {
		super();
		this.id = id;
		this.from = from;
		this.to = to;
		this.quantity = quantity;
		this.rate = rate;
		this.totalAmount=totalAmount;
	}

	public String getId() {
		return id;
	}

	public String getFrom() {
		return from;
	}

	public String getTo() {
		return to;
	}

	public int getQuantity() {
		return quantity;
	}

	public double getRate() {
		return rate;
	}

	public double getTotalAmount() {
		return totalAmount;
	}
	
	
}
