import java.util.Arrays;

public class SumOfTwoArrays {

	public static void main(String[] args) {
		
		int[] arr1 = new int[]{10,20,30,40,50};
		int[] arr2 = new int[]{1,2,3,4,5,6,7};
		
		int[] sumArr = new int[arr1.length];
		
		for(int i =0; i<arr1.length;i++) {
			    sumArr[i] = arr1[i] + arr2[i];
			
		}
		
		System.out.println("arr1"+ Arrays.toString(arr1));
		System.out.println("arr2"+Arrays.toString(arr2));
		System.out.println("sumArr"+Arrays.toString(sumArr));
		

	}

}
