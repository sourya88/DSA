import java.util.*;
public class Perfect {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enetr a no.");
int n=sc.nextInt();
int sum=0;
for(int i=1;i<n;i++){
	if(n%i==0){
		sum=sum+i;
	}
}
if(sum==n){
	System.out.println(+n+ " is  a Perfect No." );
}
else{
	System.out.println(+n+ " is  a Not Perfect No." );
}
	}

}
