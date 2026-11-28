
public class PrimeNumberArray {
	
	public static void main(String[] args) {
		int[] arr = {11,11,12,13,14,15,16,16,26};
		
		for(int i = 0;  i < arr.length;i++){
		     int count=0;
			
		     for(int j = 1; j<=arr[i];j++){
			
		    	 if(arr[i]%j==0){
				
		    		 count++;
		    		 }		
		            }//end ineer loop
		      if(count==2){
		    System.out.println(arr[i]);}
		 }
	}
	
}
