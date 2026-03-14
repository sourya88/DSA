import java.util.*;
public class ArmStrong {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enter any no.:");
int n=sc.nextInt();
int t=n;
int l=String.valueOf(n).length();
double sum=0;
for(int i=0;i<l;i++){
	int r=n%10;
	sum=sum+Math.pow(r,l);
	n=n/10;
}
if(sum==t){
	System.out.println("ArmStrong");
	
}
else{
	System.out.println("Not ArmStrong");
}
	}

}
