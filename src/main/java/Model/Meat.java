package model;


public class Meat extends model.Food implements model.Discountable {
    public Meat(int amount, double price) {
        super(amount,price);
        this.isVegetarian = false;
    }

    @Override
    public double price() {
        return this.amount * this.price;
    }

    @Override
    public double getDiscount(){
        return 0.0;
    }
}
