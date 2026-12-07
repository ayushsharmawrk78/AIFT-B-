package Lec48;

public class Coinchange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
int []arr = {1,2,5};
coinchange2("", 5, 0, arr,0);
	}
	
	public static void coin(String ans, int target  ,int cs) {
		
		if(cs==target) {
			System.out.println(ans);
			return;
		}
		if(cs>target)
		{
			return;
		}
		
//		coin(ans+"1", target, cs+1);
//		coin(ans+"2", target, cs+2);
//		coin(ans+"3", target, cs+3);
		
		for (int i = 1; i <=3; i++) {
			coin(ans+i, target, cs+i);
		}
		
	}
public static void coinchange(String ans, int target  ,int cs , int []arr) {
		
		if(cs==target) {
			System.out.println(ans);
			return;
		}
		if(cs>target)
		{
			return;
		}
		
for (int i = 0; i < arr.length; i++) {
	coinchange(ans+arr[i], target, cs+arr[i], arr);
}
		
	}
public static void coinchange2(String ans, int target  ,int cs , int []arr , int i) {
	
if(i>=arr.length) {
	
	if(cs==target) {
		System.out.println(ans);

	}
	return;

}
	if(cs==target) {
		System.out.println(ans);
		return;
	}
	if(cs>target)
	{
		return;
	}
	

coinchange2(ans+arr[i], target, cs+arr[i], arr,i);
coinchange2(ans, target, cs, arr,i+1);
}

}
