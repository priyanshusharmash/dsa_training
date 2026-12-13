import java.util.Scanner;

public class FindMinimumInRotatedSortedArray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i =0;i<n;i++) nums[i] = sc.nextInt();
		int ans = findMin(nums);
		System.out.print(ans);
	}
	private static int findMin(int[] nums) {
		int low = 0, high = nums.length-1,ans = Integer.MAX_VALUE;
		while(low<=high){
			int mid = low +(high-low)/2;
			if(nums[low]<=nums[mid]){
				ans = Math.min(ans,nums[low]);
				low = mid +1;
			}else{
				ans = Math.min(ans,nums[mid]);
				high = mid-1;
			}
		}
		return ans;
	}
}