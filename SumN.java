import java.util.Scanner;
public class SumN{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the nos terms");
		int nos = sc.nextInt();
		int sum = 0;
		for (int i = 0;i<nos+1;i++){
			sum = sum + i;
		}
		
		System.out.print("sum is "+sum);
	}
}

		