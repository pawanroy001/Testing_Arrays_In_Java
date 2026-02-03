package Arrays;

public class Two_D_Array {
	public static void main(String[] args) {
		
		int[][] student = new int[2][2];
		
		int arraySize = student.length;
		System.out.println("Size od the Array: "+arraySize);
		
		int empId = 50045811;
		
		for(int i =0;i<2;i++) {
			for(int j = 0; j<2;j++) {
				student[i][j] = empId++;
			}
		}
		
		for(int i =0;i<2;i++) {
			for(int j = 0; j<2;j++) {
				 System.out.println("Student Id is : "+student[i][j]);
			}
		}
	}

}
