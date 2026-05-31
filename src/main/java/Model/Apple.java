package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends model.Food implements model.Discountable {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super(amount,price);
        this.colour = colour;
        this.isVegetarian = true;
    }

    @Override
    public double price() {
        return this.amount * this.price;
    }

    @Override
    public double getDiscount(){
        if (colour == Colour.RED){
            return Discount.DISCOUNT_RED_APPLES;
        }
        return 0.0;
    }
}


