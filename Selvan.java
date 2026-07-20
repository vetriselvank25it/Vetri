	import java.util.Scanner;
	class Selvan{
		public static void main(String[] args){
			Scanner myobj=new Scanner(System.in);
			int a,b,c;
			a=myobj.nextInt();
			b=myobj.nextInt();
			c=myobj.nextInt();
			if(a<b&&a<c){
				System.out.println("a is greater");

			}
			else if(b<c&&b<a){
				System.out.println("b is greater");
			}
			else{
				System.out.println("c is greater");
			}
		}
	}