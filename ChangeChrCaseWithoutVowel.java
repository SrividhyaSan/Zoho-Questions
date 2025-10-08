import java.util.Scanner;
public class ChangeChrCaseWithoutVowel {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
//    String a = sc.nextLine();
    String a = "AdieU";
    StringBuilder s= new StringBuilder();
for (int i = 0; i < a.length(); i++) {
    if (a.charAt(i) != 'a' && a.charAt(i) != 'e' && a.charAt(i) != 'i' && a.charAt(i) != 'o' && a.charAt(i) != 'u' && a.charAt(i) != 'A' &&
            a.charAt(i) != 'E' && a.charAt(i) != 'I' && a.charAt(i) != 'O' && a.charAt(i) != 'U') {
        s.append("#");
        if(a.charAt(i)<97) {
            s.append((char)(a.charAt(i)+32));
        }
        else {
            s.append((char)(a.charAt(i)-32));
        }
    }
}  System.out.println("res: "+s);
}}
