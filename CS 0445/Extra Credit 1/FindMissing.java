public class FindMissing{

     public static void main(String []args){
         
         
        int[][] arr = {
        {1,3,4,5,6,7,8,9,10},
        {1,2,4,5,6,7,8,9,10},
        {1,2,3,5,6,7,8,9,10},
        {1,2,3,4,6,7,8,9,10},
        {1,2,3,4,5,7,8,9,10},
        {1,2,3,4,5,6,8,9,10},
        {1,2,3,4,5,6,7,9,10},
        {1,2,3,4,5,6,7,8,10},
        {1,3,4,5,6,7,8,9,10,11},
        {1,2,4,5,6,7,8,9,10,11},
        {1,2,3,5,6,7,8,9,10,11},
        {1,2,3,4,6,7,8,9,10,11},
        {1,2,3,4,5,7,8,9,10,11},
        {1,2,3,4,5,6,8,9,10,11},
        {1,2,3,4,5,6,7,9,10,11},
        {1,2,3,4,5,6,7,8,10,11},
        {1,2,3,4,5,6,7,8,9,11}};
        
        for (int i = 0; i < arr.length; i++){ System.out.println(printer(arr[i]) + "missing " + binaryMissing(arr[i]));}
     }
	 
	 public static int binaryMissing(int[] array)
	 {
		int min = 0;
        int max = array.length - 1;
        int length = max - min + 1;
        int mid = min + length / 2;
        
        for (int i = 0; i < array.length; i++)
        {            
            if (length == 2){return array[min] + 1;} //Returns missing when length between min and max == 2
            
            if (array[mid] - mid == array[min] - min){min = mid;} //Changes min to the mid point so that it is the new indexing of array (Missing number in right side)
            else {max = mid;} //(Missing number in left side)
			
            length = max - min + 1; //Changing length acording to max and min
            mid = min + length / 2; //Changing mid index according to max and min
            
            
        }
		
		return 0; //Just in case
	}
	
	public static String printer(int[] array) // Array Printer
	{
	    String list = "";
	    for (int i = 0; i < array.length; i++)
	    {
	        list += array[i] + " ";
	    }
	    
	    return list;
	}
}