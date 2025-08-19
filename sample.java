package cse;
/*
abstract class detail {
	abstract void name();
	abstract void surname();
}
public class sample extends detail{
	void name() {
		System.out.println("dinesh");
	}
	void surname() {
		System.out.println("komma");
	}

	public static void main(String args[]) {
		sample s=new sample();
		s.name();
		s.surname();
	//	System.out.println(s.name);
		//System.out.println(s.surname);
	}
}
*/
class phone {
	void voicecall() {
		System.out.println("Make Voice calls");
	}
	void sms()
	{
		System.out.println("we can send sms");
	}
}
interface camera{
	void click();
	void record();
}
interface player {
	void play();
	void pause();
}
interface insta{
	void like();
	void comment();
	void share();
}
 class smartphone extends phone implements camera,player
{
	public void click() {
		System.out.println("You can make multiple clicks");
	}
	public void play() {
		System.out.println("play the song");
	}
	public void record() {
		System.out.println("tou can record ");
	}
	public void pause() {
		System.out.println("you can pause the play");
	}
	public void like() {
		System.out.println("you lke the post");
	}
	public void comment() {
		System.out.println("you will comment the post");
	}

}
public class sample {
	public static void main(String[] args) {
		smartphone s = new smartphone();
		s.click();
		s.play();
		s.record();
		s.pause();
		s.voicecall();
		s.sms();
		s.like();
		s.comment();
		
	}
}