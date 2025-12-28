package ShoppingSystem;

public class Main {
    public static void main(String args[]) {

        ShopperInterface s1 = new Shopper();
        ShopperInterface s2 = new Shopper();

        OnlineShoppingInterface o = new OnlineShopping();
        InStoreShoppingInterface i = new InStoreShopping();

        // set the two shoppers information
        s1.setShoppingType("online");
        s2.setShoppingType("instore");

        if (s1.getShoppingType() == "online") {
            System.out.println("===== SHOPPER 1: ONLINE =====");
            o.setCartId(101);
            o.addToCart(3);
            o.applyPromoCode();
        }
        else if (s2.getShoppingType() == "online") {
            System.out.println("===== SHOPPER 2: ONLINE =====");
            o.setCartId(102);
            o.addToCart(2);
            o.applyPromoCode();
        }

        if (s1.getShoppingType() == "instore") {
            System.out.println("===== SHOPPER 1: INSTORE =====");
            i.setCartId(101);
            i.addToCart(3);
            i.useLoyaltyCard();
        }
        else if (s2.getShoppingType() == "instore") {
            System.out.println("===== SHOPPER 2: INSTORE =====");
            i.setCartId(102);
            i.addToCart(2);
            i.useLoyaltyCard();
        }
    }
}
