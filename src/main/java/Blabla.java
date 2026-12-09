import java.util.Scanner;

public class Blabla {
    public static void main(String[] args) {

      /* String str1="qa";
       String str2="fullstack";

      StringBuilder str = new StringBuilder();
      str.append(str1);
      str.append(str2);
      String strResultB = str.toString();

        System.out.println(strResultB);
       */

        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        int a = scanner.nextInt();
        System.out.printf("вы ввели строку: %s  и число %d",s,a);
    }
}
