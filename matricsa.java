


import java.util.Scanner;
public class matricsa {
	public static void main(String args[]) {
		int matrix [] [] = new int [3][3];
		int n = matrix.length, m = matrix[0].length;
		
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter 9 elements for the 3x3 matrix:");
		 for(int i = 0; i < n; i++) {
			 for(int j = 0; j < m; j++) {
				 matrix[i][j] = sc.nextInt();
			 }
		 }
		 
		 // output:
		 System.out.println("The matrix is:");
		 for(int i = 0; i <n; i++) {
			 for(int j = 0; j < m; j++) {
				 System.out.print( matrix[i][j] + " ");
			 }
			 System.out.println();
		 }
		 sc.close();
	}
	

}

    

