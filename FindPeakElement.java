import java.util.Scanner;

public class FindPeakElement{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i =0;i<n;i++) nums[i] = sc.nextInt();
		int ans = findPeakElement(nums);
		System.out.print(ans);
	}
	private static int findPeakElement(int[] nums) {
		int low = 0,high =nums.length-1;
		while(low<high){
			int mid = low+(high-low)/2;
			if(nums[mid]<nums[mid+1]) low=mid+1;
			else high =mid;
		}
		return low;
	}
}