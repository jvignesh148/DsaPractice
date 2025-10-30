import java.util.Scanner;
public class StringPermutation {
    public static void permutate(String input,String output){
        if(input.length()==0) {
            System.out.print(output+" ");
            return ;
        }
        for(int i=0;i<input.length();i++) {
            char c = input.charAt(i);
            String reg = input.substring(0, i) + input.substring(i + 1);
            permutate(reg, output + c);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str=sc.nextLine();
        sc.close();
        System.out.println("Output is : ");
        permutate(str,"");
    }
}
