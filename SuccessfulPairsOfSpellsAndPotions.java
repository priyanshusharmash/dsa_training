import java.util.Scanner;
import java.util.Arrays;

public class SuccessfulPairsOfSpellsAndPotions{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int[] spells = new int[n];
		for(int i =0;i<n;i++) spells[i] = sc.nextInt();
		int[] potions = new int[m];
		for(int i = 0;i<m;i++) potions[i] = sc.nextInt();
		int success = sc.nextInt();
		int[] ans = successfulPairs(spells,potions,success);
		System.out.print(Arrays.toString(ans));
	}
	
	private static int[] successfulPairs(int[] spells, int[] potions, long success) {
		Arrays.sort(potions);
		for(int i =0;i<spells.length;i++){
			int curr = spells[i];
			int count =0;
			int low =0,high = potions.length-1;
			while(low<=high){
				int mid = low+(high-low)/2;
				if((long)curr*potions[mid] >=success){
					count = potions.length-mid;
					high =mid-1;
				}else low = mid+1;
			}
			spells[i] = count;
		}
		return spells;
	
	}
}