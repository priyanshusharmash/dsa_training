import java.util.Scanner;

public class ReplaceAllDigitswithCharacters{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		String ans = replaceDigits(str);
		System.out.print(ans);
	}
	private static String replaceDigits(String s) {
		StringBuilder sb = new StringBuilder();
		for(int i =1;i<s.length();i+=2){
			sb.append(s.charAt(i-1));
			int resultant = s.charAt(i-1)+ Integer.parseInt(""+s.charAt(i));
			sb.append((char) resultant);
		}
		if(s.length()%2!=0) sb.append(s.charAt(s.length()-1));
		return sb.toString();
	
	}
}