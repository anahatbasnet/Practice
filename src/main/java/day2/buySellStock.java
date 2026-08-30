package main.java.day2;

public class buySellStock {
    public static int buySell(int arr[]){
        int highestProfit =0;
        for(int i =0;i<arr.length;i++){
            for(int j =i+1; j<arr.length;j++){
                if(arr[j]-arr[i]>0){
                    int currentProfit = arr[j]-arr[i];
                    if(currentProfit>highestProfit){
                      highestProfit=currentProfit;
                    }
                }

            }
        }
        return highestProfit;
    }
    public static void main(String[] args) {
        int arr[] = {7, 1, 5, 3, 6, 4};

        int result = buySell(arr);

        System.out.println("Maximum Profit: " + result);

    }

}
