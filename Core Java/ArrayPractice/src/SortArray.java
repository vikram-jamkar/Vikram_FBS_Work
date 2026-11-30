
public class SortArray {

	public static void main(String[] args) {
		int[] arry = {40,10,50,20,30};
		
		System.out.println("Orignal Arrays");

		for(int i =0;i<arry.length;i++) {
		
		System.out.print(" ["+arry[i]+"] ");
		}
      
		System.out.println(); 
		
		//Assending order
		
		for(int i =0;i<arry.length;i++) {
		
	     for(int j = i+ 1;j<arry.length;j++) {
		  
	    	if(arry[i]>arry[j]) {
		   
	    		int temp =arry[i];
			    arry[i] = arry[j];
			    arry[j] = temp;}}}
		
		System.out.print("Ascending Order:=");
		for(int i = 0; i<arry.length;i++) {
			System.out.print("["+arry[i]+"]");
		}
	    System.out.println();
	    
      //Descending Order
	    System.out.print("Descending Order:");
	for(int i = 0; i<arry.length;i++) {
		for(int  j =i+1;j<arry.length;j++) {
			if(arry[i]<arry[j]) {
				int temp =arry[i];
				arry[i] =arry[j];
				arry[j]= temp;}
				}
	 System.out.print("["+arry[i]+"]");}
}}
