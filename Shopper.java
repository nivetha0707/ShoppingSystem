package ShoppingSystem;

public class Shopper extends BasicFunctionalities implements ShopperInterface {

    private Shopping shopping;

    @Override
    public void setShopping(Shopping shopping) {
        this.shopping = shopping;
    }

    @Override
    public Shopping getShopping() {
        return shopping;
    }
}
