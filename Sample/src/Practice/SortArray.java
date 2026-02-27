package Practice;

public class SortArray {
	
	public static void main(String[] args) {
		
//        int[] arr = {87, 96, 65, 44, 20};  
//        
//        System.out.println("Original Array:");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println();
//        System.out.println("\nSorted Array:");
//        
//        for (int i = 0; i < arr.length - 1; i++) {
//            for (int j = 0; j < arr.length - i - 1; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int sort = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = sort;
//                }
//            }
//        }
//  
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println();
        
		
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
      
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
 
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
		
    }

}
