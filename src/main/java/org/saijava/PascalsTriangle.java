package org.saijava;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PascalsTriangle {
    public static void main(String[] args)
    {
    int n=3;
    List<Integer> ls = new ArrayList<Integer>();
    ls=getRow(n);
    System.out.println(ls);
    }
    public static List<Integer> getRow(int rowIndex) {
            HashMap<Integer,Integer> ht = new HashMap<Integer,Integer>();
            List<Integer> arr = new ArrayList<Integer>();
            for(int i=0;i<rowIndex+1;i++)
            {
                arr.add(calculatepascalsTriangle(rowIndex,i,ht));
            }

            return arr;
        }
        public static int calculatepascalsTriangle(int index1,int index2, HashMap ht)
        {
             String key;
            key=index1+""+index2;
            int val;
//            if(index1<0 || index2 <0)
//            {
//                return 0;
//            }
//            if(index1== 0 || index2==0)
//            {
//                return 1;
//            }
//            if(index2 == index1+1)
//            {
//                return 1;
//            }
            if(index2 ==0 || index2 == index1)
            {
                return 1;
            }
            if(ht.containsKey(key))
            {
                val = (int)ht.get(key);
            }
            else {
                val = calculatepascalsTriangle(index1 - 1, index2 - 1, ht) + calculatepascalsTriangle(index1 - 1, index2, ht);
            }
            ht.put(key,val);
            return val;
        }
}
