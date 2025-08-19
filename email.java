package cse;
public class email {
public static void main(String[] args) {
	String email="sravss16@gmail.com";
	String domain=email.substring(email.indexOf("@")+1);
	String sentence="java programming is fun";
	String storeusername="sravs";
	String inputusername="sravs";
	if(storeusername.equalsIgnoreCase(inputusername))
	{
		System.out.println("login successfull");
	}
	else
	{
		System.out.println("invalid username");
	}
	System.out.println("domain:"+domain);
	System.out.println(sentence.contains("programming"));
}
}
