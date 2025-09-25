package org.saijava;

import java.util.*;

public class pairsumunsorted {
//    public ArrayList<Map<Integer,Integer>> pairsumunsorted(int arr[], int target)
    public int[] pairsumunsorted(int nums[], int target)
    {
//        int i=0;
//        Map<Integer,Integer> nummap =  new HashMap<Integer,Integer>();
//        Map<Integer,Integer> returnmap =  new HashMap<Integer,Integer>();
//
//        ArrayList<Map<Integer,Integer>> returnlist = new ArrayList<Map<Integer,Integer>>();
//        for(int i=0;i<nums.length;i++)
//        {
//            nummap.put(nums[i],i);
//        }
//
//        for(int i=0;i<nums.length;i++)
//        {
//            int compliment = target-nums[i];
//
//            if( nummap.get(compliment) != i && nummap.containsKey(compliment))
//            {
//                returnmap.put(i, nummap.get(compliment));
//                returnlist.add(returnmap);
//                return  returnlist;
//            }
//
//
//        }
//        return returnlist;


        Map<Integer, Integer> nummap = new HashMap<Integer, Integer>();
        // Map<Integer,Integer> returnmap =  new HashMap<Integer,Integer>();

        List<Integer> returnlist = new ArrayList<Integer>();
        for (int i = 0; i < nums.length; i++) {
            nummap.put(nums[i], i);
        }

//  Arrays.compareUnsigned(nums,i+1,nums.length-1);
//        Arrays.stream(Arrays.copyOfRange(nums,i+1,nums.length-1)).max();


        if (nums.length > 2) {
            for (int i = 0; i < nums.length; i++) {
                int compliment = target - nums[i];
                System.out.println("compliment value:" + compliment);
                if (nummap.containsKey(compliment) && nummap.get(compliment) != i) {
                    System.out.println("compliments index:" + nummap.get(compliment));
                    // returnmap.put(i, nummap.get(compliment));
                    if (nummap.get(compliment) != null) {
                        returnlist.add(nummap.get(compliment));
                    }
                } else {
                    continue;
                }
            }
        } else if (nums.length == 2 && nums[1] != nums[0]) {

            for (int i = 0; i < nums.length; i++)
            {

                int compliment = target - nums[i];
                System.out.println("compliment value:" + compliment);
                if (nummap.containsKey(compliment) && nummap.get(compliment) != i) {
                    System.out.println("compliments index:" + nummap.get(compliment));
                    // returnmap.put(i, nummap.get(compliment));
                    if (nummap.get(compliment) != null) {
                        returnlist.add(nummap.get(compliment));
                    }
                }
            }
        } else if (nums.length == 2 && nums[1] == nums[0]) {

            for (int i = 0; i < nums.length; i++) {
                int compliment = target - nums[i];
                System.out.println("compliment value:" + compliment);
                if (nummap.containsKey(compliment) && nummap.get(compliment) != i) {
                    System.out.println("compliments index:" + nummap.get(compliment));

                    if (nummap.get(compliment) != null) {
                        returnlist.add(nummap.get(compliment));
                    }

                } else if (nums[i - 1] == nums[i]) {

                    returnlist.add(i - 1);
                }

            }
        }
        System.out.println("returnlist:" + returnlist + "returnlistsize" + returnlist.size());
        int num[] = new int[returnlist.size()];
        for (int i = 0; i < returnlist.size(); i++) {
            num[i] = returnlist.get(i);
        }
        return num;
    }
}
