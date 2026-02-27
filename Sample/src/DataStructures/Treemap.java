package DataStructures;

import java.util.TreeMap;

public class Treemap {
	
    public static void main(String[] args) {
		
	    TreeMap<Integer, Integer> tree = new TreeMap<Integer, Integer>();
	
        tree.put(84, 84); 
        tree.put(98, 98);
        tree.put(29, 29);
        tree.put(50, 50);
        tree.put(76, 76);
    
        System.out.println(tree); 
        
    }

}
