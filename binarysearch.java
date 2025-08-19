package cse;

import java.util.Arrays;

public class binarysearch {
public static void main(String[] args) {
	int[]arr= {5,2,4,9,3};
	int key=5;
	int index=Arrays.binarySearch(arr, key);
	if(index>=0)
	{
		System.out.println(key+"found at index"+index);
	}
	else
	{
		System.out.println(key+"not found");
	}
}
}
