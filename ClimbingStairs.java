import java.util.Scanner;

public class ClimbingStairs{
	Integer[] memo = new Integer[n];
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int ans = climbStairs(n);
		System.out.print(ans);
	}
	private static int climbStairs(int n) {
		if(n==0) return 1;
        if(n<0) return 0;
        if(memo[n]!=null) return memo[n];
        memo[n] = climbStairs(n-1)+climbStairs(n-2);
        return memo[n];
	}
}