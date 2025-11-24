package easy;

public class removeElement {
	
	 public int removeElements(int[] nums, int val) {
	        int increment = 0;
	        int temp = 0;
	        for(int i=0; i<nums.length;i++){
	            if(nums[i] == val && nums[i] != nums.length-1){
	               temp = nums[i+1];
	               nums[i] = temp;
	                increment++;
	            }

	            if(nums[i] == val && nums[i] == nums.length-1){
	             nums[i] = 0;   
	            }
	        }

//	        for(int i=0;i<increment;i++){
//	            nums[]
//	        }
	        
	    }
	 
	  public static void main(String[] args) {
		  removeElement sol = new removeElement();
	        int nums1[] = {3,2,2,3}; int m = 2;
	        sol.removeElements(nums1, m);
	    }

}
