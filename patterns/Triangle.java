package patterns;

// public class Triangle {
//     public static void main(String[] args) {
//         for(int i=0;i<4;i++){
//             for(int j=0;j<2*i+1;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

public class Triangle {
    public static void main(String[] args) {
        int n = 4; // number of rows
        for (int i = 0; i < n; i++) {
            // print spaces
            for (int s = 0; s < n - i - 1; s++) {
                System.out.print(" ");
            }
            // print stars
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
