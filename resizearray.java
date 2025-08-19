package cse;
import java.util.Arrays;
public class resizearray {
 public static void main(String[]args) {
	 int[]arr= {1,2,3,4,5};
	 arr=Arrays.copyOf(arr, 10);
	 System.out.println("Resized Array:"+Arrays.toString(arr));
 }
}
/*Resized Array:[1, 2, 3, 4, 5, 0, 0, 0, 0, 0]*/