public class RetailMindRevenue {

    static int[] BIT = new int[6];

    static void update(int index, int value) {

        while (index < BIT.length) {
            BIT[index] += value;
            index += index & (-index);
        }
    }

    static int query(int index) {

        int sum = 0;

        while (index > 0) {
            sum += BIT[index];
            index -= index & (-index);
        }

        return sum;
    }

    public static void main(String[] args) {

        int revenue[] = {5000, 7000, 3000, 6000, 9000};

        for (int i = 0; i < revenue.length; i++) {
            update(i + 1, revenue[i]);
        }

        System.out.println("RetailMind Revenue Report");
        System.out.println("Total Revenue = ₹" + query(5));

        int day2to5 = query(5) - query(1);

        System.out.println("Revenue from Day 2 to Day 5 = ₹" + day2to5);
    }
}