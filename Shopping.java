package ShoppingSystem;

public abstract class Shopping extends BasicFunctionalities implements ShoppingInterface {

    public void addToCart(int items) {
        setItems(items);
        int total = items * 150;
        setTotal(total);

        System.out.println("Added to Cart");
        System.out.println("Total");
        System.out.println(total);
    }

    public void checkout() {
        System.out.println("Checkout Complete");
    }
}

