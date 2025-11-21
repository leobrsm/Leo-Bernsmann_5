package p3;

public class P3_main {
	public static void main(String[] args) {
		int [] [] matrix = { {1,2,3}, {4,5,6}, {7,8,9},};
		
		//a)
		
		for(int i = 0; i < matrix.length ; i++) {
			for(int j = 0; j < matrix.length; j++) {
				matrix[i][j]+=1;
				System.out.print(matrix [i] [j]+ " ");
			}
			System.out.println();	
		}
		//b)
		System.out.println();
	
		
		int summe = 0;
		for(int i = 0; i < matrix.length ; i++) {
			for(int j = 0; j < matrix.length; j++) {
				summe += matrix[i][j];
			}
		}
		System.out.print("Summe: " + summe);
		System.out.println();
		
		
		System.out.println();
		
		//c)
		
		int [][] matrixB = new int[matrix.length][matrix[0].length];
		
		for(int i = 0; i < matrix.length ; i++) {
			for(int j = 0; j < matrix.length; j++) {
				matrixB[j][2-i] = matrix[i][j];
				
		for(int a = 0; a < matrixB.length; a++) {
			for(int b = 0; b < matrixB.length; b++) {
				System.out.print(matrixB[a][b]);
			}
			System.out.println();
		}
				
			}
		}
		
		
		}
	}
	

