import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class MinimumNumberOfFoodBucketsToFeedTheHamsters{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		int ans = minimumBuckets(s);
		System.out.print(ans);
	}
	public int minimumBuckets(String hamsters) {
		int n = hamsters.length();
		char[] arr = hamsters.toCharArray();
		int count = 0;

		for (int i = 0; i < n; i++) {

			if (arr[i] != 'H') continue;
			if (i > 0 && arr[i - 1] == 'B') {
				continue;
			}
			if (i + 1 < n && arr[i + 1] == '.') {
				arr[i + 1] = 'B';
				count++;
			}
			else if (i > 0 && arr[i - 1] == '.') {
				arr[i - 1] = 'B';
				count++;
			}
			else {
				return -1;
			}
		}

		return count;
	}
}