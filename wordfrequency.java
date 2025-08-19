package cse;
import java.util.HashMap;
public class wordfrequency {
public static void main(String[] args) {
	String sentence="java is Fun and java is powerful";
	String[]words=sentence.split(" ");
	HashMap<String,Integer>map=new HashMap<>();
	for(String word:words) {
		map.put(word, map.getOrDefault(word,0)+1);
	}
	System.out.println(map);
}
}
//{java=2, powerful=1, and=1, is=2, Fun=1}//