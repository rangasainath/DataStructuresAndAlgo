package org.saijava;
import java.util.*;
import java.math.*;
//done by me 22 out of 32 test cases.
public class  MinStack{
    MinStack minstack;
    Stack<Integer> stack;
    ArrayList<Integer> al = new ArrayList<Integer>();

    public MinStack() {
        stack = new Stack<>();
    }

    public void push(int val)
    {
        stack.push(val);

    }

    public void pop()
    {
        System.out.println("before pop"+stack);
        stack.pop();
        System.out.println("After Pop"+stack);

    }

    public int top()
    {
        return stack.peek();

    }

    public int getMin(){
        int min=(int)Math.pow(2,31);
        for(int i: stack)
        {
            if(stack.size()>1)
            {
                if(i<min)
                {
                    min=i;
                }
            }
            else
            {
                min=stack.peek();
            }
        }


        return min;
    }
}

//done by leetcode memeber


/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */