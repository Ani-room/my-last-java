package placement;

public class amr_qsn_1 {
    public static void main(String[] args) {
        	int num=153;
// 		int digit=0;  
		int sum=0;
		while(num>0){
		    String s=Integer.toString(num);
		    int digit=s.length();
		    {
		    int r=num%10;
		    sum=sum+ (int)Math.pow(r,digit);
		    num=num/10;
		    }
		    
		}
		System.out.print(sum);
    }
}


//amr qsn gholo  153 k
// 1^1  + 5^2 + 3^3 kore tola


// arekta hoi 3^1 + 5^2 + 1^3   seta hoi
/*
 * public class amr_qsn_1 {
    public static void main(String[] args) {
        	int num=153;
		int digit=0;  
		int sum=0;
		while(num>0){
		    digit++;
		    {
		    int r=num%10;
		    sum=sum+ (int)Math.pow(r,digit);
		    num=num/10;
		    }
		    
		}
		System.out.print(sum);
    }
}
 */