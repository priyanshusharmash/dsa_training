import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;

public class ReplaceElementsInAnArray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i =0;i<n;i++) nums[i] = sc.nextInt();
		int i = sc.nextInt();
		int[][] operations = new int[i][2];
		for(int j =0;j<i;j++){
			operations[j][0]=sc.nextInt();
			operations[j][1]=sc.nextInt();
		}
		int[] ans = arrayChange(nums,operations);
		System.out.print(Arrays.toString(nums));
		
	}
	private static int[] arrayChange(int[] nums, int[][] operations) {
		int ptr =0,i=0;
		Map<Integer,Integer> map = new HashMap<>();
		while(i<operations.length){
			if(ptr<nums.length && nums[ptr]==operations[i][0]){
				nums[ptr] = operations[i][1];
				map.put(nums[ptr],ptr);
				ptr++;
				i++;
			}else if(map.containsKey(operations[i][0])){
				nums[map.get(operations[i][0])] = operations[i][1];
				map.put(operations[i][1],map.get(operations[i][0]));
				map.remove(operations[i][0]);
				i++;
			}else{
				map.put(nums[ptr],ptr);
				ptr++;
			}
		}
		return nums;
	}
}