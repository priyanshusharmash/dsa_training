import java.util.Scanner;

public class MinimumNumberOfDaysToMakeMBouquets{

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] bloomDay = new int[n];
		for(int i =0;i<n;i++) bloomDay[i] = sc.nextInt();
		int m = sc.nextInt();
		int k = sc.nextInt();
		int ans = minDays(bloomDay,m,k);
		System.out.print(ans);
	}
	private static int minDays(int[] bloomDay, int m, int k) {
		if(m*k > bloomDay.length) return -1;
		int low = 1,high =0;
		for(int curr:bloomDay) high = Math.max(high,curr);
		while(low<=high){
			int mid = low+(high-low)/2;
			boolean select = canSelect(bloomDay,mid,m,k);
			if(select){
				high = mid-1;
			}else low = mid+1;
		}
		return low;
	}
	private static boolean canSelect(int[] arr,int days,int m,int k){
		int count =0,bouquets=0;
		for(int curr:arr){
			if(curr>days) count=0;
			else count++;
			
			if(count==k){
				bouquets++;
				count=0;
			}
		}
		return bouquets>=m;
	}
}