package model;

import java.util.Date;

public class Order {
	private int id;
	private String status;
	private float discount;
	private Date date;
	
	public Order() {}
	
	public Order(int id, String status, float discount, Date date) {
		this.id = id;
		this.status = status;
		this.discount = discount;
		this.date = date;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public float getDiscount() {
		return discount;
	}
	
	public void setDiscount(float discount) {
		this.discount = discount;
	}
	
	public Date getDate() {
		return date;
	}
	
	public void setDate(Date date) {
		this.date = date;
	}
}
