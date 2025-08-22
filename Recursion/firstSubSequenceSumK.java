package Recursion;

import java.util.ArrayList;
import java.util.List;

public class firstSubSequenceSumK {
        static List<List<Integer>> ans = new ArrayList<>();
    static int k;
    public static boolean subSequence(List<Integer> ls , int[] arr, int index,int sum){
        if(sum>k) return false;
        if(index>= arr.length){
            if(sum == k){
                ans.add(new ArrayList<>(ls));
                return true;
            }
            return false;
        }
        ls.add(arr[index]);
        boolean x = subSequence(ls, arr, index+1 , sum+arr[index]);
        if(x){
            return x;
        }
        ls.remove(ls.size()-1);
        x = subSequence(ls, arr, index+1, sum);
        if(x){
            return x;
        }
        return false;
    }
    public static void main(String[]args){
        int[] arr = {1,2,3,4,5};
        k = 5;
        List<Integer> ls = new ArrayList<>();
        subSequence(ls,arr,0,0);
        System.out.println(ans);
    }
    
}
