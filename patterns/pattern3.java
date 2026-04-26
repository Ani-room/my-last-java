package patterns;

public class pattern3 {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){ //soutln (i* "*") krle 2 to 3 te asto python e
            System.out.print("*");
            }
            System.out.println();
        }
        
    }
}
