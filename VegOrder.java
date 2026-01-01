package CanteenSystem;

public class VegOrder extends Order{
//    private int customerId;
//    private int billAmount;
//    private Customer customer;//version2

    public VegOrder(int customerId,Customer customer ){
        this.setCustomerId(customerId);
        this.setCustomer(customer);

    }

    public VegOrder(){

    }

//    public int getCustomerId() {
//        return customerId;
//    }
//
//    public void setCustomerId(int customerId) {
//        this.customerId = customerId;
//    }
//
//    public int getBillAmount() {
//        return billAmount;
//    }
//
//    public void setBillAmount(int billAmount) {
//        this.billAmount = billAmount;
//    }
//    public void placeOrder(){//version2 here param is removed as the address from where it is accessed is been here
//      // parameter vanthu antha value iruntha tha ennala execute pana mudium .ilana athu execute agathu.
//
//        this.billAmount=this.customer.getQuantity()*100;
//        System.out.println("Order Placed");
//        System.out.println("Bill Amount:");
//        System.out.println(this.billAmount);
//
//    }
//    public void cancelOrder(){
//        System.out.println("Ordered cancelled");
//    }
    public void addSalad(){
        System.out.println("salad added");
    }

//    public Customer getCustomer() {
//        return customer;
//    }
//
//    public void setCustomer(Customer customer) {
//        this.customer = customer;
//    }
}
