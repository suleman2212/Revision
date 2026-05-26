package Practice2;

import java.util.Scanner;

public class Palindrome
{
    public static void main(String[] args) {
        //String str="madam";
        Scanner s=new Scanner(System.in);
        String str=s.nextLine().trim().toLowerCase().replace(" ","");

        int left=0;
        int right=str.length()-1;
        boolean flag=true;
        while(left<=right)
        {
            if(str.charAt(left)!=str.charAt(right))
            {
                flag=false;
                break;
            }
            left++; right--;
        }
        if(flag)
        {
            System.out.println(str+" is an valid Palindrome");
        }else {
            System.out.println(str+" is not a Palindrome");
        }
    }
}
