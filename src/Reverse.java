import java.util.*;
public class Reverse {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner (System.in);
System.out.println("Enter any no.:");
int n=sc.nextInt();int r=0;int t=n;
while(n!=0){
	int d=n%10;
	r=r*10+d;
	n=n/10;
}
System.out.println("Reverse of "+t+" is "+r);
	}

}
