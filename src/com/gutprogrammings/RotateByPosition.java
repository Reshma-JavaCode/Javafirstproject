package com.gutprogrammings;

import java.util.Arrays;

public class RotateByPosition {

	    public static void reverse(int[] a,int s,int e)
	    {
	        while(s<=e)
	        {
	            int temp=a[s];
	            a[s]=a[e];
	            a[e]=temp;
	            s++; e--;
	        }
	    }
	    public static void rotate(int[] nums, int k) {
	        
	    	reverse(nums,0,nums.length-1);
	    	reverse(nums,0,k-1);
	    	reverse(nums,k,nums.length-1);
	    }

	public static void main(String[] args) {

		int[] a= {1,2,3,4,5,6,7};
		int k=3;
		
			rotate(a,k);
			System.out.println(Arrays.toString(a));

	}

}
