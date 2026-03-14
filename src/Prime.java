
/*import java.util.Scanner;


public class Prime {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any no.:");
		
		int n=sc.nextInt();
		int factor=0;
		for(int i=1;i<=n;i++){
			if(n%i==0){
				factor++;
			}
		}
			if(factor==2){
				System.out.println("Prime");
			}
			else{
				System.out.println("Not Prime");
			}
		

	}

}*/


import java.util.*;
class Prime{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=Math.sqrt(n);i++){
			if(n%i==0){
				System.out.println("Not Prime");
			}
			else{
				System.out.println("Prime");
				
			}
		}
		
	}
}