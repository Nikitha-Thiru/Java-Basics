package Practice;

import java.util.LinkedList;

public class SortLinkedlist {
	
	public static void main(String[] args) {
		
		LinkedList<Integer> obj = new LinkedList<Integer>();
		
		obj.add(87);
		obj.add(96);
		obj.add(65);
		obj.add(44);
		obj.add(20);
		
		System.out.println(obj);
		
		System.out.println("\nSorted List");
		
		for (int i = 0; i < obj.size() - 1; i++) {
			
            for (int j = 0; j < obj.size() - i - 1; j++) {
            	
                if (obj.get(j) > obj.get(j + 1)) {
             
                    int sort = obj.get(j);
                    obj.set(j, obj.get(j + 1));
                    obj.set(j + 1, sort);
                    
                }
            }
        }
		
		System.out.println(obj);

		
	}

}
