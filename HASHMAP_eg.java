package cse;
import java.util.HashMap;
public class HASHMAP_eg {
public static void main(String[] args) {
	HashMap<String,String>map=new HashMap<>();
	map.put("india", "newdelhi");
	map.put("srilanka","columbo");
	map.put("china", "beijing");
	map.put("nepal","katmandu");
	System.out.println(map.get("srilanka"));
}
}