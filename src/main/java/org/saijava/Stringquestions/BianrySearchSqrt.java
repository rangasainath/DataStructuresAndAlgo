package org.saijava.Stringquestions;

public class BianrySearchSqrt {
    public static void main(String args[]) {
        long search;
        search = mySqrt(17);
        System.out.println("thsi is the square root of x"+""+search);
    }
    public static int mySqrt(int x) {
        if (x == 0) return 0;
        int start = 1, end = x;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (mid <= x / mid && (mid + 1) > x / (mid + 1))// Found the result
                return mid;
            else if (mid > x / mid)// Keep checking the left part
                end = mid;
            else
                start = mid + 1;// Keep checking the right part
        }
        return start;
    }
//    public static long mySqrt(int x)
//    {
//        // int[] arr = new int[x-1];
//        //   for(int i=0;i<x;i++)
//        //   {
//        //       arr[i]=i+1;
//        //   }
//        long low=1,high=x;
//        long mid=0;
//        if(x==1)
//        {
//            return 1;
//        }
//        while((low>=1)&&(low<high)&& (high<=x))
//        {
//                mid=low+(high-low)/2;
//                if((mid*mid)>x)
//                {
//                    high=mid-1;
//                }
//                else if((mid*mid)==x)
//            {
//                return mid;
//            }
//            else
//            {
//                low=mid+1;
//            }
//                if(low==high)
//                {
//                    if((low*low)==x)
//                    {
//                        return low;
//                    }
//                    else if((low*low)>x)
//                    {
//                        return low-1;
//                    }
//                    else
//                    {
//                        return low;
//                    }
//                }
//        }
//    return 0;
//    }

}

