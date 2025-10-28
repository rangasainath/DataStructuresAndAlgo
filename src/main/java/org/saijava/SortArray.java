package org.saijava;

import java.util.Arrays;
import java.util.stream.IntStream;

public class SortArray {
    public static void main(String[] args) {

        int[] nums = new int[]{-2,3,-5};
//                {5,1,1,2,0,0};
        int[] arr = new int[nums.length];
        arr= recursesortArray(nums,nums.length);
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }

    }
    public static int[] recursesortArray(int[]  arr,int length)
    {
        int i=0,j=0,k=0,temp1,mid;
        if(arr.length ==1)
        {
            return arr;
        }
        if(arr.length==2)
        {
            int temp;
            if(arr[0]>arr[1]) {
                temp = arr[0];
                arr[0] = arr[1];
                arr[1] = temp;

            }
            return arr;
        }
        if((length %2) ==0)
        {
            mid=(length-1)/2;
        }
         else{
        mid=length/2;
        }
        int[] arr1=new int[mid+1];
        int[] arr2=new int[mid+1];
        int[] arr3=new int[length];
        arr1=recursesortArray(Arrays.copyOfRange(arr,0,mid+1),mid+1);
        arr2=recursesortArray(Arrays.copyOfRange(arr,mid+1,arr.length),mid+1);
        while((i<arr1.length) && (j<arr2.length))
        {
            if(arr1[i]<arr2[j])
            {
                arr3[k++]= arr1[i++];

            }
            else if(arr2[j]<arr1[i]){
                arr3[k++]=arr2[j++];
            }
            else{
                arr3[k++]=arr2[j++];
                arr3[k++]=arr1[i++];
            }


        }
        if(i>=arr1.length)
        {
            while(j<arr2.length)
            {
                arr3[k++] = arr2[j];
                j++;
            }

        }
        if(j>=arr2.length)
        {
            while(i<arr1.length)
            {
                arr3[k++] = arr1[i];
                i++;
            }
        }

//        return IntStream.concat(Arrays.stream(arr1),Arrays.stream(arr2)).toArray();
        return arr3;
    }
}
