package cse;
import java.util.Arrays;
public class mergeArrays {
public static void main(String[] args) {
	int[]arr1= {1,2,3};
	int[]arr2= {4,5,6};
	int merged[]=Arrays.copyOf(arr1,arr1.length+arr2.length);
	for(int i=0;i<arr2.length;i++) {
		merged[arr1.length+i]=arr2[i];
	}
	System.out.println(Arrays.toString(merged));
}			
}
/*[1, 2, 3, 4, 5, 6]*/