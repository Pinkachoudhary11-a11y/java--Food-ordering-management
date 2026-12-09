import java.util.List;
public class Bill {
    private int billId;
    private String customerName;
    private List<Order> orderedItems;
    private double subtotal;
    private double gstAmount;
    private double finalAmount;
    public Bill() {
    }
    public Bill(int billId, String customerName, List<Order> orderedItems, double subtotal, double gstAmount, double finalAmount) {
        this.billId = billId;
        this.customerName = customerName;
        this.orderedItems = orderedItems;
        this.subtotal = subtotal;
        this.gstAmount = gstAmount;
        this.finalAmount = finalAmount;
    }
    public int getBillId() {
		return billId;
	}
	public void setBillId(int billId) {
		this.billId = billId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public List<Order> getOrderedItems() {
		return orderedItems;
	}
	public void setOrderedItems(List<Order> orderedItems) {
		this.orderedItems = orderedItems;
	}
	public double getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}
	public double getGstAmount() {
		return gstAmount;
	}
	public void setGstAmount(double gstAmount) {
		this.gstAmount = gstAmount;
	}
	public double getFinalAmount() {
		return finalAmount;
	}
	public void setFinalAmount(double finalAmount) {
		this.finalAmount = finalAmount;
	}
	@Override
    public String toString() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("\n================ FINAL BILL ================\n");
        receipt.append("Bill ID       : #").append(billId).append("\n");
        receipt.append("Customer Name : ").append(customerName).append("\n");
        receipt.append("--------------------------------------------\n");
        for (Order item : orderedItems) {
            receipt.append(item.getName())
                   .append(" x ").append(item.getQuantity())
                   .append(" = Rs.").append(item.getTotalAmount()).append("\n");
        }
        receipt.append("--------------------------------------------\n");
        receipt.append("Subtotal      : Rs.").append(subtotal).append("\n");
        receipt.append("GST (5%)      : Rs.").append(gstAmount).append("\n");
        receipt.append("Grand Total   : Rs.").append(finalAmount).append("\n");
        receipt.append("============================================\n");
        return receipt.toString();
    }
}