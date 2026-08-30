package main.java.day2;

public class onePassBuySell {

    public static int onePassBs(int arr[]) {

        int minPrice = arr[0];
        int maxProfit = 0;

        for(int i = 1; i < arr.length; i++) {

            if(arr[i] < minPrice) {
                minPrice = arr[i];
            }

            int currentProfit = arr[i] - minPrice;

            if(currentProfit > maxProfit) {
                maxProfit = currentProfit;
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {

        int arr[] = {7, 1, 5, 3, 6, 4};

        int result = onePassBs(arr);

        System.out.println("Maximum Profit: " + result);
    }
}