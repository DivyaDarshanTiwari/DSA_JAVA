package Greedy;

import java.util.PriorityQueue;

    class Pair{
        int p;
        int w;
        double p_w;
        Pair(int p,int w,double p_w){
            this.p = p;
            this.w = w;
            this.p_w = p_w;
        }
    }

public class Knapsack {


    public static double maximumProfit(int[] profit , int[] weight, int W){
        int length =  profit.length;
        Double sum = 0.0;
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)-> Double.compare(b.p_w , a.p_w));
        for(int i=0;i<length;i++){
            double p_w =(double) profit[i]/weight[i];
            pq.offer(new Pair(profit[i], weight[i], p_w));
        }

        while(!pq.isEmpty()){
            Pair x = pq.poll();
            if(W == 0){
                break;
            }
            if(x.w <= W){
                sum += x.p;
                W -= x.w;
            }else{
                sum += W*x.p_w; 
                W = 0;
            }
        }



        return sum;
    }
    public static void main(String[] args){
        int p[] = {3, 3, 2, 5, 1};
        int w[] = {10, 15, 10, 12, 8};
        int W = 10;

        double max_profit = maximumProfit(p,w,W);

        System.out.println(max_profit);


    }
}
