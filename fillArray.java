package cse;

import java.util.Arrays;

public class fillArray {
public static void main(String[] args) {
	int [] arr=new int[5];
	Arrays.fill(arr, 1);
	System.out.println(Arrays.toString(arr));
}
}
/*[1, 1, 1, 1, 1]*/