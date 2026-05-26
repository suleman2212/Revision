package Practice2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class TwoSum
{
    public static void main(String[] args) {
        int[] arr={1,2,4,6,10};
        int target=8;
        //int[] result=sum(arr,target);
        int[] result=sum2(arr,target);
        System.out.println(Arrays.toString(result));
    }

    // The contains and the indexOf are time complexity of O(n) so the approach becomes O(N^2)
    public static int[] sum(int [] arr, int target)
    {
        ArrayList<Integer> num=new ArrayList<>();
        //HashMap<Integer,Integer> num=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            int n=target-arr[i];//  arr[i]-target;
            if(num.contains(n))
            {
                return new int[]{num.indexOf(n),i};
            }
            num.add(arr[i]);
        }
        return new int[]{-1,-1};

    }

    public static int[] sum2(int[] arr,int target)
    {
        HashMap<Integer,Integer> num=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            int n=target-arr[i];
            if(num.containsKey(n))
            {
                return new int[]{num.get(n),i};
            }
            num.put(arr[i],i);
        }
        return new int[]{-1,-1};
    }

}
