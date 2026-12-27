import java.util.Scanner;
import java.util.Arrays;

public class MagneticForceBetweenTwoBalls{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i =0;i<n;i++) nums[i] = sc.nextInt();
		int m = sc.nextInt();
		int ans = maxDistance(nums,m);
		System.out.print(ans);
	}
	private static int maxDistance(int[] position, int m) {
		Arrays.sort(position);
		int low = 1, high = position[position.length-1]-position[0];
		while(low<=high){
			int mid = low+(high-low)/2;
			if(canPlace(position,m,mid)) low = mid+1;
			else high = mid-1;
		}
		return high;
	}
	private static boolean canPlace(int[] position, int m, int force){
		int prev = position[0],balls=1;
		for(int i =1;i<position.length;i++){
			int current = position[i];
			if(current-prev>=force){
				prev = current;
				balls++;
			}
		}
		return balls >= m;
	}
}