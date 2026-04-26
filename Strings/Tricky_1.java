package Strings;

public class Tricky_1 {
    public static void main(String[] args) {
        String str = "1xyz23";
        char[] ch = str.toCharArray();
        String temp = "";
        int sum = 0;

        for (int i = 0; i < ch.length; i++) {
            if (ch[i] >= '0' && ch[i] <= '9') {
                temp += ch[i]; // digit hole string e jog kore jabo
            } else {
                if (!temp.equals("")) {
                    sum += Integer.parseInt(temp); // letter pele age j gathered digit ta jog
                    temp = ""; // abar notun kore suru korbo
                }
            }
        }

        // jodi last e kono digit thake (like 123xyz)
        if (!temp.equals("")) {
            sum += Integer.parseInt(temp);
        }

        System.out.println(sum);
    }
}


/*
 * string = "123xyz"  o/p 123
 * String = "1xyz23"  o/p  24
 */