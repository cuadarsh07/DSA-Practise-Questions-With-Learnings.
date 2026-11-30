class Cashier {
    private final int n;
    private final double discountFactor;
    private final int[] priceMap;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountFactor = (100 - discount) / 100.0;
        this.priceMap = new int[201]; // 1 <= products[i] <= 200
        this.customerCount = 0;

        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0.0;
        for (int i = 0; i < product.length; i++) {
            total += priceMap[product[i]] * amount[i];
        }

        customerCount++;
        if (customerCount % n == 0) {
            total *= discountFactor;
        }

        return total;
    }
}
