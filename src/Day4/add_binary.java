package Day4;

public class add_binary {
    public static String addBinary(String a, String b) {
        String result = "";
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry == 1) {
            int sum = carry;

            if (i >= 0) {
                sum += a.charAt(i) - '0';
                i--;
            }

            if (j >= 0) {
                sum += b.charAt(j) - '0';
                j--;
            }

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        return result;
    }

    public static void main(String[] args) {
        String a = "1010";
        String b = "1011";

        String result = addBinary(a, b);
        System.out.println(result);
    }
}


//import java.math.BigInteger;
//
//class Solution {
//    public String addBinary(String a, String b) {
//        BigInteger num1 = new BigInteger(a, 2);
//        BigInteger num2 = new BigInteger(b, 2);
//        BigInteger sum = num1.add(num2);
//        return sum.toString(2);
//    }
//}