/*
Given an integer array nums (which may contain positive, negative and zero values) and an integer K, return the length of the longest
contiguous subarray whose sum is exactly K. If no such subarray exists, return 0.
Input: First line contains N and K. Second line contains N space-separated integers.
Output: Print the length of the longest qualifying subarray
*/

import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;


public class LongestSubarrayWithSumK{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i =0;i<n;i++) nums[i] = sc.nextInt();
		int target = sc.nextInt();
		int ans = longestSubarray(nums,target);
		System.out.print(ans);
	}
	private static int longestSubarray(int[] nums,int target){
		Map<Long,Integer> map = new HashMap<>();
		map.put(0L,-1);
		long sum = 0;
		int length =0;
		for(int i =0;i<nums.length;i++){
			sum+=nums[i];
			if(map.containsKey(sum-target)){
				length = Math.max(length,i-map.get(sum-target));
			}
			if(!map.containsKey(sum)) map.put(sum,i);
		}
		return length;
	}
}