package array.jagged;

import java.util.Scanner;

public class JaggedArray {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		//School
		int [][][] ar = new int [2][][];
		
		//Class
		ar[0] = new int[2][];
		ar[1] = new int[3][];
		
		//Student
		ar[0][0] = new int[2];
		ar[0][1] = new int[3];
		
		ar[1][0] = new int[2];
		ar[1][1] = new int[2];
		ar[1][2] = new int[3];
		
		
		for(int i = 0; i<ar.length; i++)
		{
			for(int j = 0; j<ar[i].length; j++)
			{
				for(int k = 0; k<ar[i][j].length; k++)
				{
					System.out.println("School  "+(i+1)+" Class "+(j+1)+" Student "+(k+1)+" ");
					ar[i][j][k]= scan.nextInt();
				}
			}
		}
		
		System.out.println("The ages are: ");
		for(int i = 0; i<ar.length; i++)
		{
			for(int j = 0; j<ar[i].length; j++)
			{
				for(int k = 0; k<ar[i][j].length; k++)
				{
					System.out.print(ar[i][j][k]+" ");
				}
				System.out.println();
			}
			System.out.println();
		}
		
		
		
		

	}

}
