package Recursion;

import java.util.ArrayList;
import java.util.List;

public class SubSequence {
    static List<List<Integer>> ans = new ArrayList<>();
    public static void Subsequence(List<Integer> ls , int[] arr , int index){
        if(index >= arr.length){
            ans.add(new ArrayList<>(ls)); // add a copy
            return;
        }

        ls.add(arr[index]);
        Subsequence(ls, arr, index+1);
        ls.remove(Integer.valueOf(arr[index]));
        Subsequence(ls, arr, index+1);
    }

    public static void findSubsequence(int[] arr){
        List<Integer> ls = new ArrayList<>();
        Subsequence(ls, arr, 0);
    }
    public static void main(String[] args){
        int[] arr = {1,2,3};
        findSubsequence(arr);
        System.out.println(ans);
    }
}
