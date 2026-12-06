import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class ScoreOfParentheses{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		int ans = scoreOfParentheses(s);
		System.out.print(ans);
	}
	private static int scoreOfParentheses(String s) {
		Deque<Integer> stack = new ArrayDeque<>();
		int score =0;
		for(int i =0;i<s.length();i++){
			char ch = s.charAt(i);
			if(ch=='(') {
				stack.push(score);
				score =0;
			}
			else{
				if(s.charAt(i-1)=='('){
					score = stack.pop() + 1;
				}else{
					score =stack.pop() + score*2;
				}
			}
		}
		return score;
	}
}