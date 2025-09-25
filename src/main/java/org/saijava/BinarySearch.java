package org.saijava;
public class BinarySearch {
    public static void main(String args[])
    {
        int index;
        int[] num=new int[]  {4,5,6,7,0,1,2};
//                {5,1,2,3,4},t=1;//                {4,5,6,7,8,1,2,3},t=8;
//                {1,3,5},t=2;//                {4,5,6,7,0,1,2},t=5;
        index= search(num,5);
        System.out.println(index);
    }
    //Leet code solution
    public static int search(int[] A, int target)
    {
        int lo = 0;
        int hi = A.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (A[mid] == target) return mid;
            if (A[lo] <= A[mid]) {
                if (target >= A[lo] && target < A[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            } else {
                if (target > A[mid] && target <= A[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }
        return A[lo] == target ? lo : -1;
    }
    //My Solution
//        public static int search(int[] nums, int target)
//        {
//        int low=0,high=nums.length-1,mid=(low+high)/2;
//        int flag = 0;
//        System.out.println(low+""+mid+""+high);
//        while(((low >=0)&&(high<nums.length)) || (low==high)|| !(low>high))
//        {
//            System.out.println("this is insied loop:"+low+""+mid+""+high);
//            if((low == high)||(low==mid)||(high==mid))
//            {
//                if( nums[low] == target)
//                {
//                    flag=1;
//                    return low;
//                }
//                else if(nums[mid]==target)
//                {
//                    flag=1;
//                    return mid;
//                }
//                else if(nums[high]== target)
//                {
//                    flag=1;
//                    return high;
//                }
//                else{
//                    return -1;
//                }
//            }
//            if((high-low)==2)
//            {
//                if (nums[low] == target) {
//                    flag = 1;
//                    return low;
//                }
//                else if (nums[high] == target) {
//                    flag = 1;
//                    return high;
//                }
//                else if (nums[mid] == target) {
//                    flag = 1;
//                    return mid;
//                }
//                else{
//                    return -1;
//                }
//            }
//
//            if(nums[low] == target) {
//                flag = 1;
//                return low;
//            }
//            if (nums[high] == target) {
//                flag = 1;
//                return high;
//            }
//            if (nums[mid] == target) {
//                flag = 1;
//                return mid;
//            }
//
////            if(nums[mid]< nums[high])
////            {
//                if((target>=nums[mid]) && (target<=nums[high]))
//                {
//                    flag=1;
//                    low=mid;
//                    mid=(low+high)/2;
//                    continue;
//                }
////            }
////            if((nums[mid]>nums[high]))
////            {
//                if((target>=nums[mid+1]) && (target<=nums[high]))
//                {
//                    flag=1;
//                    low=mid+1;
//                    mid=(low+high)/2;
//                    continue;
//                }
//                if((target>=nums[mid-1]) && (target<=nums[high]))
//                {
//                    flag=1;
//                    low=mid-1;
//                    mid=(low+high)/2;
//                    continue;
//                }
////            }
////            if((nums[mid]>nums[low]))
////            {
//
//                if((target>=nums[low]) && (target<=nums[mid-1]))
//                {
//                    flag=1;
//                    high=mid-1;
//                    mid=(low+high)/2;
//                    continue;
//                }
//                if((target>=nums[low]) && (target<=nums[mid+1]))
//                {
//                    flag=1;
//                    high=mid+1;
//                    mid=(low+high)/2;
//                    continue;
//                }
////            }
//
////              if(nums[mid]>nums[low])
////              {
//                if((target>=nums[low])&&(target<=nums[mid]))
//                {
//                    flag=1;
//                    high=mid;
//                    mid=(low+high)/2;
//                    continue;
//                }
//              }
//            if(flag==0)
//            {
//                return -1;
//            }
////        }
//        return -1;
//    }
    //Below code will pass 176 test case out of 196 in leet code.
//    public static int search(int[] nums, int target)
//    {
//        int low=0,high=nums.length-1,mid=(low+high)/2;
//        int flag = 0;
//        while(((low >=0)&&(high<nums.length)) || (low==high)|| !(low>high))
//        {
//
//            if((low == high)||(low==mid)||(high==mid))
//            {
//                if( nums[low] == target)
//                {
//                    flag=1;
//                    return low;
//                }
//                else if(nums[mid]==target)
//                {
//                    flag=1;
//                    return mid;
//                }
//                else if(nums[high]== target)
//                {
//                    flag=1;
//                    return high;
//                }
//                else{
//                    return -1;
//                }
//            }
//            if((high-low)==2)
//            {
//                if(nums[low] == target) {
//                    flag = 1;
//                    return low;
//                }
//                else if (nums[high] == target) {
//                    flag = 1;
//                    return high;
//                }
//                else if (nums[mid] == target) {
//                    flag = 1;
//                    return mid;
//                }
//                else{
//                    return -1;
//                }
//            }
//
//            if(nums[low] == target) {
//                flag = 1;
//                return low;
//            }
//            if (nums[high] == target) {
//                flag = 1;
//                return high;
//            }
//            if (nums[mid] == target) {
//                flag = 1;
//                return mid;
//            }
//
//            if(nums[mid]< nums[high])
//            {
//                if((target>=nums[mid]) && (target<=nums[high]))
//                {
//                    flag=1;
//                    low=mid;
//                    mid=(low+high)/2;
//                    continue;
//                }
//            }
//            if((nums[mid]>nums[high]))
//            {
//                if((target>=nums[mid+1]) && (target<=nums[high]))
//                {
//                    flag=1;
//                    low=mid+1;
//                    mid=(low+high)/2;
//                    continue;
//                }
//                if((target>=nums[mid-1]) && (target<=nums[high]))
//                {
//                    flag=1;
//                    low=mid-1;
//                    mid=(low+high)/2;
//                    continue;
//                }
//            }
//            if((nums[mid]>nums[low]))
//            {
//
//                if((target>=nums[low]) && (target<=nums[mid-1]))
//                {
//                    flag=1;
//                    high=mid-1;
//                    mid=(low+high)/2;
//                    continue;
//                }
//                if((target>=nums[low]) && (target<=nums[mid+1]))
//                {
//                    flag=1;
//                    high=mid+1;
//                    mid=(low+high)/2;
//                    continue;
//                }
//            }
//
//            if(nums[mid]>nums[low])
//            {
//                if((target>=nums[low])&&(target<=nums[mid]))
//                {
//                    flag=1;
//                    high=mid;
//                    mid=(low+high)/2;
//                    continue;
//                }
//            }
//            if(flag==0)
//            {
//                return -1;
//            }
//        }
//        return -1;
//    }
}
