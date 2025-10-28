package org.saijava;

public class MincoinChange {
     public static void main(String args[])
     {
         int val;
         int[] coins = new int[]{1,2,5};
         val=recurseformincoinChange(coins,11);
         System.out.print(val);
     }
    public static int  recurseformincoinChange(int[] coins, int n)
    {
        //  int min=Integer.MAX_VALUE;
        //  int subcountofcoins=0;
        //  int mincoin =Arrays.stream(coins).min().getAsInt();
        //  if(n==0)
        //  {
        //     return 0;
        //  }


        //  int coinscontiansn =  Arrays.stream(coins).reduce((e)->e==n ? n : 0);
        //    if(mincoin >n && coins.length == 1)
        //  {
        //     return -1;
        //  }
        //  if(n<1)
        //  {
        //     return 1;
        //  }

        //  for(int j=0;j<coins.length;j++)
        //  {
        //     if(coins[j]==n)
        //     {
        //         return 1;
        //     }

        //  }

//    if(coinscontainsn == n)
//    {
//     return 1;
//    }
//      int m=Integer.MAX_VALUE;

//     for(int i=0;i<coins.length;i++)
//     {
//         int current=0;
//         if(n>=coins[i])
//         {
//    subcountofcoins= recurseformincoinChange(coins,n-coins[i]);
//             if(subcountofcoins >=0)
//             {
//               current= 1+subcountofcoins;
//             }
//         }

//         if(current >0)
//         {
//           m=Math.min(m,current);
//         }
//     //    if(min>subcountofcoins)
//     //    {
//     //     min=subcountofcoins;
//     //    }
//     }
//     int ans= (m==Integer.MAX_VALUE) ? -1 : m;
//    return ans;

// bottom up approach method
        int[] dp = new int[n+1];

        if(n==0)
        {
            return 0;
        }
        else if(n > 0)
        {
            dp[0]=0;
            for(int i=0;i<coins.length;i++)
            {
                if(coins[i]<dp.length)
                {
                    dp[coins[i]]=1;
                }
            }
            int min=Integer.MAX_VALUE;
            int current=0;
            int flag=0;
            for(int i=1;i<n+1;i++)
            {
                flag=0;
                min=Integer.MAX_VALUE;
                if(dp[i] <1)
                {
                    for(int j=0;j<coins.length;j++)
                    {
                        if(i<coins[0])
                        {
                            dp[i]=0;
                        }
                        current=i-coins[j];
                        if(current >=0)
                        {
                            if(((current*dp[current])+(coins[j]*dp[coins[j]])) == i)
                            {
                                current = dp[current]+dp[coins[j]];
                                min= Math.min(min,current);
                            }
                            else{
                                dp[i]=0;
                            }
                        }
                        else{
                            flag++;
                            continue;
                        }
                    }
                    dp[i]=min;
                    if(flag==coins.length)
                    {
                        return -1;
                    }
                    // dp[i]=min+1;
                }
            }
        }

        return dp[n];
    }
}
