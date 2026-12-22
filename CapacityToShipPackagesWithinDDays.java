import java.util.Scanner;

public class CapacityToShipPackagesWithinDDays{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i =0;i<n;i++) sc.nextInt();
		int days = sc.nextInt();
		int ans = shipWithinDays(nums,days);
		System.out.print(ans);
	}
	
	private static int shipWithinDays(int[] weights, int days) {
		int max = 0,min = 0;
		for(int weight : weights){
			max = max+weight;
			min = Math.max(min,weight);
		}
		while(min<=max){
			int mid = min+(max-min)/2;
			if(canShip(weights,mid,days)) {
				max = mid-1;
			}else{
				min = mid+1;
			}
		}
		return min;
	}
	
	private static boolean canShip(int[] arr,int capacity,int days){
		int sum =0, currentDay=1;
		for(int i =0;i<arr.length;i++){
			sum+=arr[i];
			if(sum>capacity){
				sum = arr[i];
				currentDay++;
			}
		}
		return currentDay<=days;
	}

}