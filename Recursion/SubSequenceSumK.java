package Recursion;

import java.util.List;
import java.util.ArrayList;

public class SubSequenceSumK {
    static List<List<Integer>> ans = new ArrayList<>();
    static int k;
    public static void subSequence(List<Integer> ls , int[] arr, int index,int sum){
        if(sum>k) return;
        if(index>= arr.length){
            if(sum == k){
                ans.add(new ArrayList<>(ls));
            }
            return;
        }
        ls.add(arr[index]);
        subSequence(ls, arr, index+1 , sum+arr[index]);
        ls.remove(ls.size()-1);
        subSequence(ls, arr, index+1, sum);
    }
    public static void main(String[]args){
        int[] arr = {1,2,3};
        k = 3;
        List<Integer> ls = new ArrayList<>();
        subSequence(ls,arr,0,0);
        System.out.println(ans);
    }
}
