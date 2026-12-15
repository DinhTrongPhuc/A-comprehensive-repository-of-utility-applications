import java.security.SecureRandom;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // System.out.println("hello World from java with love");
        // final float PI = 3.14f;

        String txt = "FirstText ";
        String txt2 = " FirstText    ";

        System.out.println(txt.trim().equals(txt2.trim()));

        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println("This is called String concatenation same as using + operator: " + sb);

        // random number
        int randomNumber = (int) (Math.random() * 101);
        // random token
        SecureRandom secureRandom = new SecureRandom();
        int otp = secureRandom.nextInt(1_000_000);
        // random string
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder sbrandom = new StringBuilder(10);

        for (int i = 0; i < 10; i++) {
            int index = random.nextInt(chars.length());
            sbrandom.append(chars.charAt(index));
        }
        String result = sbrandom.toString();

        // print
        // System.out.println(randomNumber);
        // System.out.println(otp);
        // System.out.println(result);
        // System.out.println(generationRandomString(6));
    }

    public static String generationRandomString(int LenghtOfString) {
        String result = "";
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        for (int i = 0; i <= LenghtOfString; i++) {
            int index = (int) (Math.random() * chars.length());
            result += chars.charAt(index);
        }
        return result;
    }
}