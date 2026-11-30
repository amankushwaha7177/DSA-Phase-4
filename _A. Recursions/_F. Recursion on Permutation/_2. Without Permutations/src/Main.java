import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};

        List<List<Integer>> result = new ArrayList<>();
        fun(0, nums, result);
        System.out.println(result);
    }

    public static void fun(int i, int[] arr, List<List<Integer>> result)
    {
        if(i == arr.length){
            List<Integer> curr = new ArrayList<>();
            for(int elm : arr){
                curr.add(elm);
            }
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int ind = i; ind <= arr.length-1; ind++){
            int temp = arr[i];
            arr[i] = arr[ind];
            arr[ind] = temp;

            fun(i+1, arr, result);

            temp = arr[i];
            arr[i] = arr[ind];
            arr[ind] = temp;
        }

    }
}