import java.util.Arrays;

public class CombineTwoArrays {

	public static void main(String[] args) {
		int[] arr1 = {1,2,3,4,5,6,7};
		int[] arr2 = new int[] {8,9,10,11,12,13,14};
		
		int[] CombineArry = new int [arr1.length +arr2.length];
		
		for(int i = 0 ; i < arr1.length;i++) {
			CombineArry[i] = arr1[i];  
		}
		
		for(int i = 0; i<arr2.length;i++) {
			CombineArry[arr1.length+i] =arr2[i];
		}
		System.out.println("Combinearry"+Arrays.toString(CombineArry));
	}

}
