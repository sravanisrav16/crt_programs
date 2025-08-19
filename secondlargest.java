package cse;
import java.util.Arrays;
public class secondlargest {
public static void main(String[] args) {
	int num[]= {15,3,9,27,12};
	Arrays.sort(num);
	int secondlargest=num[num.length-2];
	System.out.println("second largest:"+secondlargest);
}
}
/*second largest:15*/