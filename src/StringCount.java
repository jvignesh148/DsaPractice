import java.util.*;
public class StringCount {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
      //  String str=scan.next();


//        Input:
//        s = aaaabbbccc
//        Output: a4b3c3
//        Explanation: a repeated 4 times consecutively b 3 times, c also 3 times.
       /* int n=str.length();
        for(int i=0;i<str.length();i++){
               int c=1;
               while(i<n-1 && str.charAt(i)==str.charAt(i+1)){
                   c++;
                   i++;
               }
               System.out.print(str.charAt(i)+""+c);
        }*/


       /* String str2=scan.next();
        int[]fre=new int[26];
        for(char c:str.toCharArray()) {
            fre[c-'a']++;
        }
        for(char c:str2.toCharArray()){
            fre[c-'a']++;
        }
        int max=0;
        boolean odd=false;
        for(int i=0;i<26;i++){
            max+=(fre[i]/2)*2;
            if(fre[i]%2==1){
                odd=true;
            }
        }
        if(odd){
            max+=1;
        }

    System.out.println(max);*/


    /*String str=scan.nextLine();
    String[]parts=str.trim().split("\\s+");
    int[]nums=new int[parts.length];
    int odd=0;
    for(int i=0;i<parts.length;i++){
        nums[i]=Integer.parseInt(parts[i]);
        if(nums[i]%2!=0){
            odd++;
        }

    }
    if(odd%2!=0){
        System.out.println("-1");
    }
    else{
        System.out.println(odd/2);
    }*/




       /* int n=scan.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int []fre=new int[10];
        int max=0;
        int ele=arr[0];
        for(int i=0;i<n;i++){
            fre[arr[i]]++;

        }
        for(int i=0;i<fre.length;i++){
            if(fre[i]>max){
                max=fre[i];
                ele=i;
            }
        }
        if(max>=(n/2)){
            System.out.println(ele);
        }
        else{
            System.out.println("-1");
        }*/



        int n=scan.nextInt();
        int n1=scan.nextInt();
        for(int i=n;i<=n1;i++){
            int[]fre=new int[10];
            int temp=i;
            int num=i;
            while(num>0){

                int dig=num%10;
                fre[dig]++;
                num/=10;
            }
            boolean flag=true;
            for(int j=0;j<fre.length;j++){
                if(fre[j]>1){
                    flag =false;
                    break;
                }
            }
            if(flag){
                System.out.print(temp+" ");
            }
        }


}
}
