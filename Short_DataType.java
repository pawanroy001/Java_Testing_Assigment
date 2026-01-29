package PrimitiveDataTypes;

public class Short_DataType {
	public static void main(String[] args) {
		// using short data type;
		
		   short min = Short.MIN_VALUE; // -32768
		   
	       short max = Short.MAX_VALUE; // 32767
	       
	       System.out.println("Minimum short value: " + min);
	       System.out.println("Maximum short value: " + max);
	       
	       // Example of overflow
	       short overflow = (short) (min - 1);
	       System.out.println("Overflow example: " + overflow);
		
	}
}
