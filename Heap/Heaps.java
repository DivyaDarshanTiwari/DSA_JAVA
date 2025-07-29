package Heap;


import java.util.*;

public class Heaps {

    private ArrayList<Integer> heapArrayList;

    Heaps(){
        heapArrayList = new ArrayList<>();
    }

    public int getParentIndex(int index){
        return (index - 1) / 2;
    }

    public int getLeftChildIndex(int index){
        return index * 2 + 1;
    }

    public int getRightChildIndex(int index){
        return index * 2 + 2;
    }

    public boolean checkParentPresent(int index){
        return index > 0 ;
    }

    public boolean checkLeftChildPresent(int index){
        return index*2+1 < heapArrayList.size() ;
    }
    public boolean checkRightChildPresent(int index){
        return index*2+2 < heapArrayList.size();
    }

    public void swap(int i, int j){
        int temp = heapArrayList.get(i);
        heapArrayList.set(i , heapArrayList.get(j));
        heapArrayList.set(j , temp);
    }
    public void add(int value){
        heapArrayList.add(value);
        heapifyup();
    }

    public int pop() throws Exception{
         if(heapArrayList.isEmpty()) throw new Exception("the heap is empty");

         int minValue = heapArrayList.get(0);
         int lastValue = heapArrayList.remove(heapArrayList.size() - 1);
         if(!heapArrayList.isEmpty()){
            heapArrayList.set(0, lastValue);
            heapifydown();
         }

         return minValue;
    }

    public int peek() throws Exception{
        if(heapArrayList.isEmpty()) throw new Exception("heap is empty");

        return heapArrayList.get(0);
    }


    private void heapifydown() {
        int currindex = 0;

        while (checkLeftChildPresent(currindex)) {
            int smallerChildIndex = getLeftChildIndex(currindex);
            if(checkRightChildPresent(currindex) && heapArrayList.get(smallerChildIndex) > heapArrayList.get(getRightChildIndex(currindex))){
                smallerChildIndex = getRightChildIndex(currindex);
            }

            if (heapArrayList.get(currindex) < heapArrayList.get(smallerChildIndex)) break;

            swap(currindex, smallerChildIndex);

            currindex = smallerChildIndex;
        }

    }

    private void heapifyup() {
        int lastIndex = heapArrayList.size() - 1; 
        if(!checkParentPresent(lastIndex)){
            return;
        }
        while (checkParentPresent(lastIndex) && heapArrayList.get(getParentIndex(lastIndex)) > heapArrayList.get(lastIndex)) {
            int parentIndex = getParentIndex(lastIndex);
            swap(lastIndex, parentIndex);
            lastIndex = parentIndex;
        }
    }

    public static void main(String[]args){
        Heaps heap = new Heaps();
    
    heap.add(10);
    heap.add(5);
    heap.add(20);
    heap.add(2);
    heap.add(15);

    try{
        System.out.println("Min value (peek): " + heap.peek()); // Should print 2
        heap.pop();
        System.out.println("Min value (peek): " + heap.peek()); 
        while (true) {
        System.out.println("Popped: " + heap.pop());
    }
    }catch(Exception e){
        System.out.println(e);
    }

    
    }
    
}