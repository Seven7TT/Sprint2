import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {


    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, "red");
        Apple greenApple = new Apple(8, 60, "green");

        Food[] listProducts = {meat, redApple, greenApple};
        // !!! Создай массив продуктов из этих элементов и проинициализируй корзину с помощью созданного массива.

        ShoppingCart cart = new ShoppingCart(listProducts);

        System.out.println("Общая сумма товаров без скидки: " + cart.getTotalPrice() + " руб");
        System.out.println("Общая сумма товаров со скидкой: " + cart.getDiscountedPrice() + " руб");
        System.out.println("Общая сумма вегетарианских продуктов без скидки: " + cart.getVegeterianPrice() + " руб");
    }
}