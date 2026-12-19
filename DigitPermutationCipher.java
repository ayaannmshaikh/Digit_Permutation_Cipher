import java.util.Scanner;
public class DigitPermutationCipher
{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("Number: ");
        int num = sc.nextInt();
        System.out.println("Key: ");
        int key = sc.nextInt();
        int ln = String.valueOf(num).length();
        int lk = String.valueOf(key).length();
        if(ln!=lk){
            System.out.println("INVALID KEY SIZE");
            return;
        }
        String k = String.valueOf(key);
        for(int i = 0; i<k.length(); i++){
            String d = k.substring(i,i+1);
            if(k.substring(0,i).indexOf(d)>=0){
                System.out.println("REPEATED KEYS");
                return;
            }
            int digit = Integer.parseInt(d);
            if(digit < 1 || digit > ln){
                System.out.println("INVALID KEY DIGITS");
                return;
            }
        }
        char digits[] = new char[ln];
        String n = String.valueOf(num);
        for(int i = 0; i<digits.length; i++){
            int pos = Integer.parseInt(k.substring(i,i+1));
            digits[pos - 1] = n.charAt(i);
        }
        String enc = "";
        for(int i = 0; i<digits.length; i++){
            enc += digits[i];
            int encrypted = Integer.parseInt(enc);
            System.out.println("The encrypted number is " +encrypted);
        }
    }
}
