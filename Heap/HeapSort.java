package Heap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class HeapSort {

    //i is root from who we check if the child are smaller to satisfy the max heap property
    static void heapify(List<Integer> arr, int size , int i){
        int largest = i;
        int left = i*2 +1;
        int right = i*2 +2;

        if(left < size && arr.get(left) > arr.get(largest)){
            largest = left;
        }
        if(right < size && arr.get(right) > arr.get(largest)){
            largest = right;
        }

        if(largest != i){
            int temp = arr.get(largest);
            arr.set(largest , arr.get(i));
            arr.set(i , temp);

            heapify(arr, size, largest);
        }
    }

    static void HeapSortFunc(List<Integer> arr){
        int size = arr.size();

        for(int i = size/2 -1;i>= 0 ; i--){
            heapify(arr, size , i);
        }

        for(int i = size-1 ; i>= 0 ;i--){

            int temp = arr.get(i);
            arr.set(i , arr.get(0));
            arr.set(0 , temp);

            heapify(arr, i, 0);
        }
    }
    public static void main(String[]args){
        Integer[] ar = {9, 4, 3, 8, 10, 2, 5};
        List<Integer> arr = new ArrayList<>(Arrays.asList(ar));
        
        HeapSortFunc(arr);

        for(int i = 0;i<arr.size() ; i++){
            System.out.print(arr.get(i) + " ");
        }
    }
}
