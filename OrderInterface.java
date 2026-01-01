package CanteenSystem;

public interface OrderInterface {
    public Customer getCustomer();
    public void setCustomer(Customer customer);
    public int getCustomerId();
    public void setCustomerId(int customerId);
    public int getBillAmount();
    public void setBillAmount(int billAmount);
    public void placeOrder();
    public void cancelOrder();

}
