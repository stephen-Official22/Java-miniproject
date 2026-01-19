import java.util.Scanner;
public class mini{
    public static void main(String[]args){
        Scanner saca = new Scanner(System.in);
     int otp = (int)(Math.random() * 9000)+1000;
        System.out.println("please enter opt" + otp);
        int otpCode = saca.nextInt();
    }
}