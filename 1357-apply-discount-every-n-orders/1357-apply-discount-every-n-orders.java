class Cashier {
    private final int n;
    private final int discount;
    private final int[] priceOf = new int[201]; // product ID -> price
    private int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            priceOf[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        long bill = 0; // max 200 * 1000 * 1000 = 2e8, fits in int, long is just safe
        for (int j = 0; j < product.length; j++) {
            bill += (long) priceOf[product[j]] * amount[j];
        }
        if (count % n == 0) {
            return bill * (100 - discount) / 100.0;
        }
        return (double) bill;
    }
}