class Cashier {
    private int[] q7x;
    private int z4m;
    private int b9p;
    private double v2k;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        q7x = new int[201];
        z4m = n;
        b9p = 0;
        v2k = (100.0 - discount) / 100.0;
        for (int w8r = 0; w8r < products.length; w8r++) {
            q7x[products[w8r]] = prices[w8r];
        }
    }

    public double getBill(int[] product, int[] amount) {
        b9p++;
        double t5n = 0.0;
        for (int y1d = 0; y1d < product.length; y1d++) {
            t5n += (double) amount[y1d] * q7x[product[y1d]];
        }
        if (b9p % z4m == 0) {
            return t5n * v2k;
        }
        return t5n;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */