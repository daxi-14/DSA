class Cashier {
    private Map<Integer, Integer> pp;
    int counter = 0;
    int total;
    int dis;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        total = n;
        dis = discount;
        
        pp = new HashMap<>();
        for (int i=0;i<products.length;i++) {
            pp.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        counter++;

        double bill = 0.0;
        for (int i=0;i<product.length;i++) {
            bill += (pp.get(product[i]) * amount[i]);
        }

        if (counter % total == 0) {
            bill *= ((100.0 - dis) / 100.0);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna