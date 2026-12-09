public class Delivery {
    private int deliveryId;
    private int billId;
    private String customerAddress;
    private String deliveryPartnerName;
    private String deliveryStatus; 
    public Delivery() {
    }
    public Delivery(int deliveryId, int billId, String customerAddress, String deliveryPartnerName, String deliveryStatus) {
        this.deliveryId = deliveryId;
        this.billId = billId;
        this.customerAddress = customerAddress;
        this.deliveryPartnerName = deliveryPartnerName;
        this.deliveryStatus = deliveryStatus;
    }
    public int getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(int deliveryId) {
		this.deliveryId = deliveryId;
	}
	public int getBillId() {
		return billId;
	}
	public void setBillId(int billId) {
		this.billId = billId;
	}
	public String getCustomerAddress() {
		return customerAddress;
	}
	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}
public String getDeliveryPartnerName() {
		return deliveryPartnerName;
	}
	public void setDeliveryPartnerName(String deliveryPartnerName) {
		this.deliveryPartnerName = deliveryPartnerName;
	}
	public String getDeliveryStatus() {
		return deliveryStatus;
	}
	public void setDeliveryStatus(String deliveryStatus) {
		this.deliveryStatus = deliveryStatus;
	}
    @Override
    public String toString() {
        return "\n--- Delivery Details ---\n"
             + "Delivery ID      : #" + deliveryId + "\n"
             + "Linked Bill ID   : #" + billId + "\n"
             + "Delivery Address : " + customerAddress + "\n"
             + "Delivery Partner : " + deliveryPartnerName + "\n"
             + "Status           : " + deliveryStatus + "\n"
             + "------------------------";
    }
}