package Arrays;

public class one_D_Array_with_Loop {
	public static void main(String[] args) {
		int[] arr = new int[5];
		
		int empId = 50045811;
		
		for(int i = 0; i<5;i++) {
			arr[i] = empId++;
		}
		
		for(int i = 0; i<5;i++) {
			System.out.println(arr[i]);
		}
	}

}
