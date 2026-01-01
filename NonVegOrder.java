package CanteenSystem;

public class NonVegOrder extends Order{
//    private int customerId;
//    private int billAmount;
//    private Customer customer1;//version2
//


    public NonVegOrder(int customerId){
        this.setCustomerId(customerId);
    }


    public NonVegOrder(){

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
//    public void placeOrder(){
//        this.billAmount=this.customer1.getQuantity()*200;//version2
//        System.out.println("Order Placed");
//        System.out.println("Bill Amount");
//        System.out.println(this.billAmount);
//
//    }
//    public void cancelOrder(){
//        System.out.println("Ordered cancelled");
//    }
    public void addExtraChicken(){
        System.out.println("Extra Chicken added");
    }

//    public Customer getCustomer() {
//        return customer1;
//    }
//
//    public void setCustomer(Customer customer) {
//        this.customer1 = customer;
//    }
}