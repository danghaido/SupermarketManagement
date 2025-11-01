package model;

public class ItemStat extends Item {
	private float totalRevenue;
	private float totalSaleQuantity;
	
	public ItemStat() {}
	
	public ItemStat(int id, String name, String description, float price, float totalRevenue, float totalSaleQuantity) {
		super(id, name, description, price);
		this.totalRevenue = totalRevenue;
		this.totalSaleQuantity = totalSaleQuantity;
	}
	
	public float getTotalRevenue() {
		return totalRevenue;
	}
	
	public void setTotalRevenue(float totalRevenue) {
		this.totalRevenue = totalRevenue;
	}
	
	public float getTotalSaleQuantity() {
		return totalSaleQuantity;
	}
	
	public void setTotalSaleQuantity(float totalSaleQuantity) {
		this.totalSaleQuantity = totalSaleQuantity;
	}
}
