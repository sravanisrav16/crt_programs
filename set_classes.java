package cse;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
public class set_classes {
public static void main(String[] args) {
	Set<Integer> hs=new HashSet<>();
	hs.add(52);
	hs.add(96);
	hs.add(95);
	hs.add(3);
	hs.add(1);
	hs.add(96);
	hs.remove(1);
	System.out.println(hs);
	Set<Integer> li=new LinkedHashSet<>();
	li.add(33);
	li.addAll(hs);
	System.out.println(li);
	TreeSet<Integer> ts=new TreeSet<>();
	ts.addAll(li);
	System.out.println("this is flow teeset"+ts);
	Map<Integer, String> hm=new HashMap<>();
	hm.put(01, "sravs");
	hm.put(01, "priya");
	hm.put(01, "sowji");
	System.out.println("this is  form Map class"+hm);
	TreeMap<Integer, String> tm=new TreeMap<>();
	tm.put(02, "kala");
	tm.put(01, "rama");
	tm.put(9, "naik");
	tm.put(01, "sweety");
	tm.put(9, "surthi");
	System.out.println("this is form treeset class"+tm);
	for(Map.Entry<Integer, String> d: tm.entrySet()) {
		System.out.println(d.getKey()+" "+d.getValue());
	}
	LinkedHashMap<Integer, String> lk=new LinkedHashMap<>();
	lk.put(1, "");
	lk.put(2, "");
	lk.put(2, "Aits");
	
	System.out.println("Linked:"+lk);
}
}
