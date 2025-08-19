package cse;
import java.util.Scanner;
public class bubblesort {
	public static void main(String[] args) {
		Scanner ac=new Scanner(System.in);
		System.out.println("enter no of elements");
		int n=ac.nextInt();
		int arr[]=new int[n];
		System.out.println("enter"+n+"elements:");
		for(int i=0;i<n;i++)
		{
			arr[i]=ac.nextInt();
		}
		for(int i=0;i<n-1;i++)
		{
			for(int j=0;j<n-1;j++)
			{
				if(arr[j]>arr[j+1])
				{
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println("sorted array in ascending order:");
		for(int num:arr)
		{
			System.out.println(num+" ");
		}
	}
}
