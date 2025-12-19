import java.util.Scanner;
public class ReverseNum{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the number");
		
		int num = sc.nextInt();
		int sum = 0;
		int rem =0;
		while(num>0){
			rem = num%10;
			num = num/10;
			sum = sum*10 + rem;
		}
		System.out.print("new number is "+ sum);
	}
}