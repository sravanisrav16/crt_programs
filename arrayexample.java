package cse;

import java.util.Arrays;

public class arrayexample {
public static void main(String[] args) {
	int[]ages= {10,50,3};
	int[]age=new int[5];
	age [0]=5;
	age [1]=52;
	age [2]=33;
	age [3]=56;
	age [4]=23;
	System.out.println(age);
	for(int num:age) {
		System.out.println(num);
	}
	System.out.println("this is form to sring method");
	System.out.println(Arrays.toString(age));
	System.out.println("sorting....");
	Arrays.sort(age);
	for(int i=0;i<age.length;i++) {
		System.out.println(age[i]);
	}
	System.out.println(Arrays.toString(age));
}
}
