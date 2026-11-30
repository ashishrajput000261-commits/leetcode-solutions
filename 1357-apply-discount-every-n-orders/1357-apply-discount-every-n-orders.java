class Cashier {
    private final int n;
    private final double discountFactor;
    private final int[] priceById;
    private int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountFactor = (100 - discount) / 100.0;
        this.priceById = new int[201];
        this.count = 0;

        for (int i = 0; i < products.length; i++) {
            priceById[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0.0;
        for (int i = 0; i < product.length; i++) {
            bill += priceById[product[i]] * amount[i];
        }

        if (++count % n == 0) {
            bill *= discountFactor;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */