import java.util.Scanner;


public class Count {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter any no.:");
		int n=sc.nextInt();int count=0;int t=n;
		while(n!=0){
			int d=n%10;
			count++;
			n=n/10;
		}
		System.out.println("No. of digits of  "+t+" is "+count);
	}

}
