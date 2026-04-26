package my_final_basics;

public class decimal_to_binary {
    public static void main(String[] args) {
        int num=11;
        String store="";
        while(num>0){
            int rem= num%2;
            store= rem + store;
            num=num/2;
        }
        System.out.println(store);
    }
}
