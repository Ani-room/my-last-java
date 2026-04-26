package Benjamin_bulbs;

/* You are given n number of bulbs. They are all switched off. A weird fluctuation in voltage hits the circuit n times. 
In the 1st fluctuation all bulbs are toggled, in the 2nd fluctuation every 2nd bulb is toggled, in the 3rd fluctuation every 3rd bulb is toggled and so on.
 You've to find which bulbs will be switched on after n fluctuations.

 Take as input a number n, representing the number of bulbs. Print all the bulbs that will be on after the nth fluctuation in voltage.

Input Format

integer 'n'

Output Format

b1 b2 b3 b4 .. all bulbs that will be on after nth wave */
public class benjamin_bulb {
    
    public static int bulbs(int n) {
        int arr[]=new int[n];
        int count=0;
        for(int i=1;i<=n;i++){ //for finding toggle position
            for(int j=0;j<n;j++){ // for traversing all bulbs
                if( (j+1) %i==0){
                    if(arr[j]==0){
                        arr[j]=1;
                    }
                    else{
                        arr[j]=0;
                    }
                }
            }
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                count++;
            }
        }return count;
    }
    public static void main(String[] args) {
        int a=bulbs(5);
        System.out.println(a);
    }
}
