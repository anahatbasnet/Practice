import java.util.HashMap;

public class HashDuplicate  {
    public static boolean hashDuplicate(int arr[]){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i =0;i <arr.length;i++){
            if(map.containsKey(arr[i])){
                return true;
            }
            map.put(arr[i],i);
        }

        return false;
    }
    public static void main(String[] args) {
        int  arr[] = {1,2,3,3,4};
        boolean result = hashDuplicate(arr);
        if(result == true){
            System.out.println("Yes there is duplicate values");
        }else{
            System.out.println("no duplicate values");
        }


    }
}
