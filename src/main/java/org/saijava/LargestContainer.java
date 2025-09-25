package org.saijava;
import java.math.*;
public class LargestContainer {

    public static void main(String args[])
    {
        int[] arr = {2,7,8,3,7,6};
        LargestContainer lc = new LargestContainer();
        int maxresult = lc.largestContainer(arr);
        System.out.println(lc.largestContainer(arr));
//        assert 23 == maxresult;

    }

    public int  largestContainer(int[] height)
    {
        int i= 0;
        int j= height.length-1;
        int maxresult= 0;
        while(((i!=j) && (i < height.length-1) && (j>=0)))
        {
            if (height[i] > height[j]) {
                int currmaxresult = calculateCapacity(height[i], height[j],i,j);
                maxresult=Math.max(maxresult, currmaxresult);
                j--;
            }

            else if (height[i] < height[j])
            {
                int currmaxresult = calculateCapacity(height[i], height[j],i,j);
                maxresult=Math.max(maxresult, currmaxresult);
                i++;

            }
            else
            {
                int currmaxresult = calculateCapacity(height[i], height[j],i,j);
                maxresult=Math.max(maxresult, currmaxresult);
                i++;
                j--;

            }
        }
        return  maxresult;
    }

//    public int min(int maxresult, int currentheightssum)
//    {
//        if (maxresult > currentheightssum)
//        {
//            return maxresult;
//
//        }
//
//        if (maxresult < currentheightssum)
//        {
//            return currentheightssum;
//        }
//        return 0;
//    }

    public int calculateCapacity(int heighti, int heightj, int iindex, int jindex){

        int minheight = Math.min(heighti,heightj);
        int maxresult=0;
        if(minheight !=0) {
             maxresult = (jindex - iindex) * minheight;
        }
        else{
            maxresult =0;
        }
        return maxresult;

    }
//    public int max(int maxresult, int currentheightssum)
//    {
//        if (maxresult > currentheightssum)
//        {
//            return maxresult;
//
//        }
//
//        if (maxresult < currentheightssum)
//        {
//            return currentheightssum;
//        }
//        if(maxresult == currentheightssum)
//        {
//            return maxresult;
//        }
//         return 0;
//    }

//    public int minimum(int iheight, int jheight)
//    {
//        if(iheight < jheight)
//        {
//
//                return iheight;
//
//        }
//        else if(iheight > jheight)
//        {
//
//                return jheight;
//
//        }
//        else {
//            return iheight;
//        }
//
//    }

}
