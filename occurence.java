package cse;
public class occurence {
public static void main(String[] args) {
	String text="programming";
	int first=text.indexOf('g');
	int last=text.lastIndexOf('g');
	String text1="java is fun";
	String fullname="sravs mude"; 
	String[]parts=fullname.split(" ");
	String text2="helloWorld";
	String sentence="java is powerfull";
	System.out.println(sentence.toUpperCase());
	System.out.println("before:"+text2+"'");
	System.out.println("after:"+text2.trim()+"'");
	System.out.println("first:"+first+",last:"+last);
	System.out.println(text1.replace(" ","-"));
	System.out.println("first:"+parts[0]+",last:"+parts[1]);
}
}
