import java.util.Scanner;
public class Vowel3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : "); 
        String str = sc.nextLine();
        int a=0,e=0,i=0,o=0,u = 0;
        for(int j=0;j<str.length();j++){
            char ch = str.charAt(j);
            switch(ch){
                case 'a':
                case 'A':
                    a++;
                    break;
                case 'e':
                case 'E':
                    e++;
                    break;
                case 'i':
                case 'I':
                    i++;
                    break;
                case 'o':
                case 'O':
                    o++;
                    break;
                case 'u':
                case 'U':
                    u++;
                    break;
            }
        }
        System.out.println("Number of a's: "+a);
        System.out.println("Number of e's: "+e);
        System.out.println("Number of i's: "+i);
        System.out.println("Number of o's: "+o);
        System.out.println("Number of u's: "+u);
        sc.close();
    }
}
