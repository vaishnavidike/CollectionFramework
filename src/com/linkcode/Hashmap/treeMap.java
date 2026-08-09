package com.linkcode.Hashmap;


import java.util.TreeMap;

public class treeMap {
	public static void main(String[] args) {
		TreeMap<String,Double> map=new TreeMap<String,Double>();
		System.out.println(map);
		map.put("Rahul", 89.99);
		map.put("Mahesh",89.99);
		map.put("Geeta", 77.88);
		map.put("Shreya", 99.99);
//     	map.put(37, 87);
//		map.put(null, null);
		System.out.println(map);
		System.out.println(map.isEmpty());
		System.out.println(map.containsKey("Geeta"));
		System.out.println(map.get("Shreya"));
		System.out.println(map.containsKey("Shruta"));
		System.out.println(map.keySet());
		System.out.println(map.entrySet());
		System.out.println(map.firstKey());
        System.out.println(map.clone());
        System.out.println(map.containsValue(99.98));
        System.out.println(map.hashCode());
        System.out.println(map.size());
	
		

//		Iterating hashMap
//		2.Enhance for loop
		for(String key:map.keySet()) {
			System.out.println(key+ " : "+map.get(key));
		}
		
		
//		3.ForEach Loop
		map.forEach((key,val)->System.out.println(key+" : "+val));;

	}
		
	}


