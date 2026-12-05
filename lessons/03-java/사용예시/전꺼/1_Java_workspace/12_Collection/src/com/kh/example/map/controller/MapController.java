package com.kh.example.map.controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;

import com.kh.example.map.model.compare.MapComparator;
import com.kh.example.map.model.vo.Snack;

public class MapController {
	public void doMap() {
		HashMap<String, Snack> map = new HashMap<>();
		
		// put(K key, V value):V
		Snack s1 = map.put("새우깡", new Snack("짠맛", 1500));
		System.out.println(s1);
		map.put("다이제", new Snack("단맛", 2500));
		map.put("포테이토칩", new Snack("짠맛", 1500));
		map.put("고소미", new Snack("고소한맛", 1000));
		System.out.println(map);
		
		Snack s2 = map.put("새우깡", new Snack("매운맛", 1500));
		System.out.println(s2); // 짠맛 1500원
		System.out.println(map);
		
		// containsKey(object key):boolean
		// containsValue(object value):boolean
		System.out.println(map.containsKey("새우깡"));
		System.out.println(map.containsKey("홈런볼"));
		System.out.println(map.containsValue(new Snack("짠맛", 1500)));
		
		
		// get(Object key):V
		System.out.println(map.get("새우깡"));
		System.out.println(map.get("홈런볼"));
		
		// map 엘리먼트 접근
		// 1. values():Collection<V>
		System.out.println(map.values());
		
		// 2. keySet():Set<K>
		Set<String> set1 = map.keySet();
		System.out.println(set1);
		Iterator<String> it1 = set1.iterator();
		while(it1.hasNext()) {
			String key = it1.next();
			Snack snack = map.get(key);
			System.out.println(key + " = " + snack);
		}
		
		System.out.println();
		
		// 3. entrySet():Set<Map.Entry<K, V>> 
		Set<Entry<String, Snack>> set2 = map.entrySet();
		Iterator<Entry<String, Snack>> it2 = set2.iterator();
		while(it2.hasNext()) {
			Entry<String, Snack> entry = it2.next();
			String key = entry.getKey();
			Snack value = entry.getValue();
			System.out.println(key + " = " + value);
		}
		
		System.out.println();
		
		Map<String, Snack> map2 = new TreeMap<>(map);
		System.out.println(map2);
		
		TreeMap<String, Snack> map3 = new TreeMap<>(new MapComparator());
		map3.putAll(map);
		System.out.println(map3);
		
		// size():int
		System.out.println(map3.size());
		
		// remove(Object key):V
		System.out.println(map3.remove("다이제"));
		System.out.println(map3);
		
		
		
		// remove(Object key, Object value):boolean
		map3.remove("고소미", new Snack("고소한맛", 1000));
		System.out.println(map3);
		
		// clear():void
		// isEmpty():void
		System.out.println(map3.isEmpty());
		map3.clear();
		System.out.println(map3);
		System.out.println(map3.isEmpty());
		
		
	}
	
	public void doProperties() {
		Properties prop = new Properties();
//		prop.put("뭐지", "이상하다");
//		prop.put(10, 20);
//		System.out.println(prop);
		
		
		
		// setProperty(String key, String value):Object
		System.out.println(prop.setProperty("채소", "오이"));  // 
		prop.setProperty("과일", "사과");
		prop.setProperty("간식", "젤리");
		System.out.println(prop);
		
		System.out.println(prop.setProperty("채소", "피망"));
		System.out.println(prop);
		
		// getProperty(String key):String
		// getProperty(String key, String defaultValue):String
		System.out.println(prop.getProperty("채소"));
		System.out.println(prop.getProperty("견과"));
		System.out.println(prop.getProperty("채소", "땅콩")); // null값 반환X
		System.out.println(prop.getProperty("견과", "땅콩")); // 그래서
		
		
		
	}
	
	public void fileSave() {
		try(FileOutputStream fos = new FileOutputStream("test.properties");) {
			Properties prop = new Properties();
			prop.setProperty("title", "Properties Practice");
			prop.setProperty("width", "100");
			prop.setProperty("height", "200");
			prop.setProperty("language", "kor");
			
			
			// store(OutputStream out, String comments):void
			// store(Writer writer, String comments):void
			prop.store(fos, "Properties Test File");
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
	public void fileSave2() {
		try(FileOutputStream fos = new FileOutputStream("test.xml");) {
			Properties prop = new Properties();
			prop.setProperty("title", "Properties Practice");
			prop.setProperty("width", "100");
			prop.setProperty("height", "200");
			prop.setProperty("language", "kor");
			
			
			// store(OutputStream out, String comments):void
			// store(Writer writer, String comments):void
			prop.storeToXML(fos, "Properties(XML) Test File");
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
	public void fileOpen() {
		try(FileInputStream fis = new FileInputStream("test.properties");) {
			Properties prop = new Properties();
			System.out.println(prop);
			
			
			// load(InputStream inStream):void
			// load(Reader reader):void
			prop.load(fis);
			System.out.println(prop);
			
			// loadFromXML(InputStream in):void
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
	

}
