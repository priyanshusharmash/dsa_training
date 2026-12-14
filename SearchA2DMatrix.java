import java.util.Scanner;

public class SearchA2DMatrix{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int[][] matrix = new int[n][m];
		for(int i =0;i<n;i++){
			for(int j =0;j<m;j++) matrix[i][j] = sc.nextInt();
		}
		int target = sc.nextInt();
		boolean ans = searchMatrix(matrix,target);
		System.out.print(ans);
	}
	private static boolean searchMatrix(int[][] matrix, int target) {
		int low = 0,high = matrix.length*matrix[0].length -1;
		while(low<=high){
			int mid = low +(high-low)/2;
			if(matrix[mid/matrix[0].length][mid%matrix[0].length] == target) return true;
			else if(matrix[mid/matrix[0].length][mid%matrix[0].length]<target) low=mid+1;
			else high = mid-1;
		}
		return false;
	}
}