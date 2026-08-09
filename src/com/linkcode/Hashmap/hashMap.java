package com.linkcode.Hashmap;

import java.util.HashMap;

public class hashMap {
	public static void main(String[] args) {
		HashMap<String,Double> map=new HashMap<String,Double>();
		System.out.println(map);
		map.put("rahul", 89.99);
		map.put("Mahesh",89.99);
		map.put("Geeta", 77.88);
		map.put("Shreya", 99.99);
//		map.put(37, 87);
		map.put(null, null);
		
		System.out.println(map);
		System.out.println(map.isEmpty());
		System.out.println(map.containsKey("Geeta"));
		System.out.println(map.get("Shreya"));
		System.out.println(map.containsKey(99.99));
		System.out.println(map.keySet());
		System.out.println(map.entrySet());
		
//		Iterating hashMap
//		2.Enhance for loop
		for(String key:map.keySet()) {
			System.out.println(key+ " : "+map.get(key));
		}
		
		
//		3.ForEach Loop
		map.forEach((key,val)->System.out.println(key+" : "+val));;

	}

}

