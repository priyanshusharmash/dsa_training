import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class KthDistinctStringInAnArray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String[] arr = new String[n];
		for(int i =0;i<n;i++) arr[i] = sc.next();
		int k = sc.nextInt();
		String ans = kthDistinct(arr,k);
		System.out.print(ans);
	}
	private static String kthDistinct(String[] arr, int k) {
		int count =0;
		Map<String,Integer> map = new HashMap<>();
		for(String s : arr) map.put(s,map.getOrDefault(s,0)+1);
		for(String s:arr){
			int freq = map.get(s);
			if(freq==1){
				count++;
			}
			if(count==k) return s;
		}
		return "";
	
	}
}