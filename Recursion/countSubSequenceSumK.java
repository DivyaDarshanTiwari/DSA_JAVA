package Recursion;

import java.util.ArrayList;
import java.util.List;

public class countSubSequenceSumK {
    static int k = 5;
    public static int subSequence(List<Integer> ls,int[] arr,int index,int sum){
        if(index>=arr.length){
            if(sum == k){
                return 1;
            }
            return 0;
        }
        ls.add(arr[index]);
        int l = subSequence(ls, arr, index+1, sum+arr[index]);
        ls.remove(ls.size()-1);
        int r = subSequence(ls, arr, index+1, sum);
        return l+r;
    }
    public static void main(String[]args){
        int[] arr = {1,2,3,4,5};
        k = 5;
        List<Integer> ls = new ArrayList<>();
        int x = subSequence(ls,arr,0,0);
        System.out.println(x);
    }
}
