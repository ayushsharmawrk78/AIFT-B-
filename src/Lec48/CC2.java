package Lec48;

import java.util.Arrays;

public class CC2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int []arr = {2};
int amount =0;
int [][]dp= new int [arr.length][amount+1];
for(int i =0;i<dp.length;i++) {
	Arrays.fill(dp[i], -1);
}

System.out.println(coinchange(arr, 3, 0));
	}
	
	public static int coinchange(int []arr , int target , int i) {
		
		if(i==arr.length) {
			return 0;
		}
		if(target==0) {
			return 1;
		}
		int inc =0;
		int exc = 0;
		
		
		if(target>=arr[i]) {
			inc = coinchange(arr, target-arr[i], i);
		}
		
		exc = coinchange(arr, target,i+1);
		
		return inc+exc;
		
		
		
		
	}
	
	
	
	
	

}
