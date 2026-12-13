import java.util.Scanner;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class Shift2DGrid{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		int n = sc.nextInt();
		int[][] grid = new int[m][n];
		for(int i =0;i<m;i++){
			for(int j =0;j<n;j++) nums[i][j] = sc.nextInt();
		}
		int k = sc.nextInt();
		List<List<Integer>> ans = shiftGrid(grid,k);
		System.out.print(ans.toString());
	}
	private static void List<List<Integer>> shiftGrid(int[][] grid, int k) {
		int[] arr = new int[grid.length*grid[0].length];
		List<List<Integer>> list = new ArrayList<>();
		int ptr =0,steps = k%arr.length;
		for(int i=0;i<grid.length;i++){
			for(int j =0;j<grid[0].length;j++){
				arr[ptr++]=grid[i][j];
			}
		}
		rotateArray(arr,0,arr.length-1);
		rotateArray(arr,0,steps-1);
		rotateArray(arr,steps,arr.length-1);
		ptr =0;
		for(int i =0;i<grid.length;i++){
			List<Integer> row = new ArrayList<>();
			for(int j =0;j<grid[0].length;j++){
				row.add(arr[ptr++]);
			}
			list.add(row);
		}
		return list;
	}
	private static void rotateArray(int[] arr,int low,int high){
		while(low<high){
			int temp = arr[low];
			arr[low]=arr[high];
			arr[high]=temp;
			low++;
			high--;
		}
	}
}