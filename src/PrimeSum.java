import java.util.*;

public class PrimeSum {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner (System.in);
System.out.println("Enter any range:");
int n=sc.nextInt();
int sum=0;
for(int i=1;i<=n;i++){
	int factor =0;
	for(int j=1;j<=i;j++){
		if(i%j==0){
			factor++;
		}
	}
		if(factor==2){
			sum=sum+i;
			
		}
	}
System.out.println(sum);
	}

}
