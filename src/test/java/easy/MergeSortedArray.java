package easy;

import java.util.Arrays;

public class MergeSortedArray {


    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int totalIndex = m + n;
        int temp = 0;

        for (int j = 0; j < n; j++) {
            nums1[j + m] = nums2[j];
        }


        for (int k = 0; k < totalIndex; k++) {
            for (int j = k + 1; j < totalIndex; j++) {
                if (nums1[k] > nums1[j]) {
                    temp = nums1[k];
                    nums1[k] = nums1[j];
                    nums1[j] = temp;
                }
            }
        }
        
        for (int k = 0; k < nums1.length; k++) {
        	System.out.print(nums1[k]+" ");
        }
    }


	    public static void main(String[] args) {
	    	MergeSortedArray sol = new MergeSortedArray();
	        int nums1[] = {4,5,6,0,0,0}; int m = 3; int nums2[] = {1,2,3}; int n = 3;
	        sol.merge(nums1, m, nums2, n);
	    }
}
