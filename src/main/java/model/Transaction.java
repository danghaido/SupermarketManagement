package model;

import java.util.Date;

public class Transaction {
	private int id;
	private Date paymentDate;
	private float totalPayment;
	private String paymentType;
	
	private String customerName;
	private int quantity;
	
	public Transaction() {}
	
	public Transaction(int id, Date paymentDate, float totalPayment, String paymentType) {
		this.id = id;
		this.paymentDate = paymentDate;
		this.totalPayment = totalPayment;
		this.paymentType = paymentType;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public Date getPaymentDate() {
		return paymentDate;
	}
	
	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}
	
	public float getTotalPayment() {
		return totalPayment;
	}
	
	public void setTotalPayment(float totalPayment) {
		this.totalPayment = totalPayment;
	}
	
	public String getPaymentType() {
		return paymentType;
	}
	
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	
	public String getCustomerName() {
		return customerName;
	}
	
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
}
