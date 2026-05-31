package service;

import model.Discountable;
import model.Food;

public class ShoppingCart {
    private Food[] elements;    // !!! Добавь в него поле — массив элементов из объектов типа Food.

    public ShoppingCart(Food[] elements) {
        this.elements = elements;      // !!! Понадобится конструктор с одним параметром — массивом элементов Food
    }

    public double getTotalPrice(){     // стоимость без скидок
        double price = 0;
        for (int i =0; i < elements.length; i++){
            price = price + elements[i].price();
        }
        return price;
    }

    public double getDiscountedPrice(){
        double price = 0;
        for (int i =0; i < elements.length; i++) {
            double priceProduct = elements[i].price();
            double discount = ((Discountable) elements[i]).getDiscount();
            double priceOfDiscount = priceProduct - (priceProduct - discount / 100);
            price = price + priceOfDiscount;
        }
        return price;
    }

    public double getVegeterianPrice() {
        double price = 0;
        for (int i = 0; i < elements.length; i++){
            if (elements[i].isVegetarian()) {
                price = price + elements[i].price();
            }
        }
        return price;
    }
}