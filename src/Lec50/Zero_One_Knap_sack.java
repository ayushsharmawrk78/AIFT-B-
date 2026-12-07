package Lec50;

import java.util.Arrays;

public class Zero_One_Knap_sack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int []weights = {2,3,4,6};
int cap = 6;
int []cost = {7,1,8,2};

int[][]dp = new int [cap+1][cost.length];

for(int []arr:dp) {
	Arrays.fill(arr, -1);
}
System.out.println(knap(weights, cost, 0, cap,dp));

	}
	public static int knap(int []weights,int []cost ,int i,int cap,int [][]dp) {
		if(cap==0||i==cost.length) {
			return 0;
		}
		
		
		if(cap<0) {
			return 0;
		}
		
		
		int inc =  0;
		int exc =0;
		if(dp[cap][i]!=-1) {
			return dp[cap][i];
		}
		if(cap>=weights[i]) {
			inc= cost[i]+knap(weights, cost, i+1, cap-weights[i],dp);
		}
		exc = knap(weights, cost, i+1, cap,dp) ;
	
	
		return dp[cap][i]= Math.max(inc,exc );
				
	}

}
