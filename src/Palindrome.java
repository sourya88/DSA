import java.util.*;
public class Palindrome {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enter a no.:");
int n=sc.nextInt();
int t=n;
int r=0;
while(n>0){
	 int d=n%10;
	r=r*10+d;
	n=n/10;
}
if(t==r){
	System.out.println("Palindrome");
}
else{
	System.out.println("Not Palindrome");
}
	}

}
