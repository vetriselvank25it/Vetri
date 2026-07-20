import java.util.Scanner;
class Vote{
	public static void main(String[] args){
		Scanner myobj=new Scanner(System.in);
		int a;
		a=myobj.nextInt();
		if(a>=18){
			System.out.println("Eligiable to vote");
		}
		else{
			System.out.println("Not Eligiable to vote");
		}
	}
}