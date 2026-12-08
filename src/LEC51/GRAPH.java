package LEC51;

import java.util.HashMap;

public class GRAPH {

	
	HashMap<Integer, HashMap<Integer, Integer>>map;
	
	public GRAPH(int v) {
		map = new HashMap<>();
		for(int i=1;i<=v;i++) {
			map.put(i, new HashMap<>());
		}
	}
	
	public void addedge(int v1 , int v2 , int cost) throws Exception {
		if(!map.containsKey(v1)||!map.containsKey(v2)) {
			throw new Exception("Vertex Don't exist");
		}
		
		map.get(v1).put(v2, cost) ;
		map.get(v2).put(v1, cost);
	}
	public   boolean hasedge(int v1 , int v2){
		return map.get(v1).containsKey(v2);
	}
	
	
	public void remove (int v1 , int  v2) {
	   if(hasedge(v1, v2)) {
		   map.get(v1).remove(v2);
		   map.get(v2).remove(v1);
	   }
	}
	
	
	public void display() {
		
		for(Integer key :map.keySet()) {
			System.out.println(key +"------->"+map.get(key));
		}
	}
	
	
	
	
}
