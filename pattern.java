import java.util.Scanner;
public class pattern{
	public static void main(String[] arg){
	
		Scanner sc = new Scanner(System.in);
 		System.out.print("enter the nos");
		int n = sc.nextInt();
		for(int i =0;i<n;i++){
			System.out.print("*");
		}
		System.out.println();
		for(int i=0 ;i<n;i++){
			System.out.print("*");
			System.out.println();
		}
	}
}