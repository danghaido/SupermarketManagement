package model;

public class OrderItem {
	private int id;
	private int selectedQuantity;
	
	public OrderItem() {}
	
	public OrderItem(int id, int selectedQuantity) {
		this.id = id;
		this.selectedQuantity = selectedQuantity;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public int getSelectedQuantity() {
		return selectedQuantity;
	}
	
	public void setSelectedQuantity(int selectedQuantity) {
		this.selectedQuantity = selectedQuantity;
	}
}
