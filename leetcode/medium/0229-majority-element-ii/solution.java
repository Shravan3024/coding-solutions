class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int el1 = Integer.MIN_VALUE;
        int el2 = Integer.MIN_VALUE;
        int ct1 = 0,ct2 = 0;
        for(int i = 0; i < nums.length; i++){
            if(ct1 == 0 && el2 != nums[i]){
                ct1 = 1;
                el1 = nums[i];
            }else if(ct2 == 0 && el1 != nums[i]){
                ct2 = 1;
                el2 = nums[i]; 
            }else if(nums[i] == el1){
                ct1++;
            }else if(nums[i] == el2){
                ct2++;
            }else{
                ct1--;
                ct2--;
            }
        }
        // To retrieve original counts 
        int cnt1 = 0, cnt2 = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == el1){
                cnt1++;
            }if(nums[i] == el2){
                cnt2++;
            }
        }
            List<Integer> ans = new ArrayList<>();
            if(cnt1 > (nums.length)/3){
                ans.add(el1);
            }
            if(cnt2 > (nums.length)/3){
                ans.add (el2);
            }
        
        return ans;
    }
}
