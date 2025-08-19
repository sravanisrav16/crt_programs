package cse;
class birds{
	void sound() {
		System.out.println("birds make sounds");
	}
}
	class parrot extends birds{
	 void sound() {
		 System.out.println("parrot chirps");
	}
}
public class overriding{
	public static void main(String[] args) {
		birds S=new parrot();
		S.sound();
	}
}
//parrot chirps//