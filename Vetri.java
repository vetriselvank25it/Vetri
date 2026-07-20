import java.util.Scanner;
class Vetri{
	public static void main(String[] args)
	{
		Scanner myobj=new Scanner(System.in);
		int a,b;
		a=myobj.nextInt();
		b=myobj.nextInt();
		if(a>b){
			System.out.println("a is greater");
		}
		else{
			System.out.println("b is greater");
		}
	}
}