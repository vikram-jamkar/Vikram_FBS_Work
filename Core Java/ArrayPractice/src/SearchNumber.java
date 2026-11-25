import java.util.Scanner;

public class SearchNumber {
                          public static void main(String [] args) {
                           Scanner sc =new Scanner (System.in);  
                           int[] arry = {10,20,30,40,50};
                           System.out.println("Enter number to search:");
                           int search = sc.nextInt();
                           boolean found= false;
                           for(int i =  0;  i< arry.length;i++) 
                           {
                        	   if(arry[i] ==search) {
                        		   System.out.println("Element found at index"+ i);
                        		  found = true; 
                        	        break;
                        	   }
                        	   if(found == false) 
                        	   {
                        		   System.out.println("not found");
                        	   }
                           }
                           
}
}