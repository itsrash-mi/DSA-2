class Cashier {
    int n;
    int discount;
    Map<Integer, Integer> map = new HashMap<>();
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            this.map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        this.count++;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += amount[i] * this.map.get(product[i]);
        }

        if (this.count % this.n == 0) {
            return bill * ((100 - this.discount) / 100.0);
        }

        return bill;
    }
}