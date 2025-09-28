import java.util.*; 
//package filewrite;

public class reversenum {
	public static void main(String arg[]) {
		Scanner sc =new Scanner(System.in);
		int num =sc.nextInt();
		int reverse =0;
		while(num!=0) {
			int sum = num%10;
			 reverse=reverse*10+sum;
			 num/=10;
			 
		}
		System.out.println("reverse"+reverse);
	}

}
