package day15;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Map01 {

	public static void main(String[] args) {
		// Map : 값을 쌍으로 저장 key : value
		// - key는 중복불가능(key를 때로 set으로 가능), value는 중복가능
		// - HashMap(가장많이사용)
		
     Map<String, Integer> map = new HashMap<>();
		// put() 추가
		map.put("사과", 1500);
		map.put("수박", 30000);
		map.put("배", 2500);
		map.put("귤", 500);
		System.out.println(map);
		map.put("귤", 1000);
		System.out.println(map); //중복불가능 => vlaue를 덮어씀
		
		// get(key) = value를 리턴
		System.out.println(map.get("사과"));
		
		//keySet() : 키만 Set으로 리턴
		System.out.println(map.keySet());
		//values()
		System.out.println(map.values());
		
		//entrySet() : key=value를 한묶음으로 Set 리턴
		System.out.println(map.entrySet());
		
		//containsKey() : 해당 키가 존재하는지 확인 true / false
		System.out.println(map.containsKey("사과"));
	    System.out.println(map.size()); //총길이
		
		//출력
	    for(String key : map.keySet()) {
	    	System.out.println(map.get(key));
	    	System.out.println(key+":"+map.get(key));
	    }
	    
	    //iterator
	    Iterator<String> it = map.keySet().iterator();
	    while(it.hasNext()) {
	    	String key = it.next();
	    	System.out.println(key+":"+map.get(key));
	    }
	    
	    // remove(key) => value / remove(key,value) => boolean
	    System.out.println(map.remove("사과", 1500)); //사과 지움
	    System.out.println(map.remove("귤"));
	    System.out.println(map); //사과/귤 지움확인
	    
	    //clear()
	    map.clear();// map 다 지움
	    System.out.println(map); // 전체 지워짐 확인
	    System.out.println(map.isEmpty()); // 비워졌는지 참거짓 확인
	    
	}

}
