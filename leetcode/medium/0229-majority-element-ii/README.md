# Majority Element II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array of size `n`, find all elements that appear more than `⌊n / 3⌋` times.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: [3]

```

 **Example 2:** 

```
Input: nums = [1]
Output: [1]

```

 **Example 3:** 

```
Input: nums = [1,2]
Output: [1,2]

```

 

 **Constraints:** 

- 1 <= nums.length <= 5 * 104
- -109 <= nums[i] <= 109

 

 **Follow up:**  Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 77.57%)  
**Memory:** 52 MB (beats 65.51%)  
**Submitted:** 2026-12-09T20:38:54.658Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element-ii/)