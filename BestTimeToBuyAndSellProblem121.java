package com.dsa;

public class BestTimeToBuyAndSellProblem121 {

	public static void main(String[] args) {
		int[] prices= {4,2,8,5,9,2,1,6,8,10,3,5};
		
		int minProfit=Integer.MAX_VALUE;
		int maxProfit=0;
		
		for (int price : prices) {
			if(price<minProfit) {
				minProfit=price;
			}
			if(price-minProfit>maxProfit) {
				maxProfit=price-minProfit;
			}
		}
		System.out.println(maxProfit);

	}

}
