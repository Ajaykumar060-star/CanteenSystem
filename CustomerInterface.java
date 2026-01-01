package CanteenSystem;

public interface CustomerInterface {

    public int getQuantity();
    public void setQuantity(int quantity);
    public String getFoodType();
    public void setFoodType(String foodType);
    public VegOrder getVegorder();
    public void setVegorder(VegOrder vegorder);
    public NonVegOrder getNonvegorder();
    public void setNonvegorder(NonVegOrder nonvegorder);

}
