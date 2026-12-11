class Solution {
    public void sortColors(int[] nums) {
        int pivot = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i]==0){
                //swap
                int temp = nums[pivot];
                nums[pivot] = nums[i];
                nums[i] = temp;

                pivot++;
            }
    
        }

        for(int i = pivot; i < nums.length; i++){
            // if(nums[pivot] > nums[i]){
            //     //swap
            //     int temp = nums[pivot];
            //     nums[pivot] = nums[i];
            //     nums[i] = temp;

            //     pivot++;
            if(nums[i]==1){
                //swap
                int temp = nums[pivot];
                nums[pivot] = nums[i];
                nums[i] = temp;

                pivot++;
            }
            }
        }
    }
