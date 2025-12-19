import  java.util.scanner;
public class factorial{
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		System.out.print("enter the number");
		int num = sc.nextInt(
		int fac = 1;
		for(int i = num; i>0;i--){
			fac = fac*i;
		}
		System.out.print("factorial is "+ fac);
}	}
