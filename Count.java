package Practice2;

import java.util.Arrays;

public class Count
{
    public static void main(String[] args) {
        System.out.println("Program start");
        int[] arr={1,1,2,2,3,4,4};
//        int left=0,right=arr.length-1;
//        int count=0;
//        while(left<right)
//        {
//            count++;
//            if(arr[left]==arr[left+1])
//            {
//                left++;
//            }
//            left++;
//        }
//        System.out.println(count);

        int length=removeDuplicates(arr);
        System.out.println(length);
        System.out.println(Arrays.toString(Arrays.copyOf(arr,length)));
    }

    static int removeDuplicates(int[] arr)
    {
        if(arr.length==0)
        {
            return 0;
        }
        int i=0;
        for(int j=1;j<arr.length;j++)
        {
            if(arr[j]!=arr[i])
            {
                i++;
                arr[i]=arr[j];
            }
        }
        return i+1;
    }

}
