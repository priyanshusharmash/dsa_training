import java.util.Scanner;
import java.util.Arrays;

public class RemoveDuplicatesFromSortedArrayII{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i =0;i<n;i++) nums[i] = sc.nextInt();
		int ans = removeDuplicates(nums);
		System.out.print(ans);
		System.out.print(Arrays.toString(nums));
	}
	private static int removeDuplicates(int[] nums) {
		int low =0,high=0;
		while(high<nums.length){
			int freq = 0,current = nums[high];
			while(high<nums.length && nums[high] == current) {
				freq++;
				high++;
			}
			if(freq >= 2){
				nums[low] = current;
				nums[low+1]=current;
				low+=2;
			}
			else nums[low++] = current;
		}
		return low;
	}
}