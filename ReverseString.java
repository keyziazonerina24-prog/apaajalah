import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Isikan Kata/Kalimat:");
        String kalimat =sc.nextLine();
        int size = kalimat.length();
        
        StackString rs = new StackString(size);
        

        String result="";
        for(int i=0; i<size;i++){
            String huruf = kalimat.charAt(i)+"";
            rs.push(huruf);
        }

        for(int i=0; i<size;i++){
            String huruf = rs.pop ();
            result += huruf;
        }

        System.out.println(result);
        // tambahkan Palindrome
        if (kalimat.toLowerCase().equals(result.toLowerCase())){
            System.out.println(" kalimat palindrome");
        } else {
            System.out.println(" kalimat bukan palindrome");
        }

    }

}
