import java.util.Scanner;
public class hcf{
	public static void main(String[] args){
		Scanner sc= new Scanner(System.in);
		System.out.print("enter the first number");
		int num1 = sc.nextInt();
		System.out.print("enter the second number");
		int num2 = sc.nextInt();
		int result = 1;
		for(int i=2;i<10;i++){
			if(num1 % i == 0 && num2 % i == 0){
				result = result*i;
			}
		}
		System.out.print("result is "+result);
	}
}