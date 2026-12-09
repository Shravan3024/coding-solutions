# Majority Element

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums` of size `n`, return  *the majority element*.

The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: 3

```

 **Example 2:** 

```
Input: nums = [2,2,1,1,1,2,2]
Output: 2

```

 

 **Constraints:** 

- n == nums.length
- 1 <= n <= 5 * 104
- -109 <= nums[i] <= 109
- The input is generated such that a majority element will exist in the array.

 

 **Follow-up:**  Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 94.83%)  
**Memory:** 62.9 MB (beats 28.42%)  
**Submitted:** 2026-12-09T19:38:03.842Z  

```java
class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int el = 0;

        for(int i = 0; i < nums.length; i++){
            if(count == 0){
                count = 1;
                el = nums[i];
            }else if(nums[i] == el){
                count++;
            }else{
                count--;
            }
        }
        int ct1 = 0; int n = nums.length;
        for(int i = 0; i<nums.length; i++){
            if(nums[i] == el){
                ct1++;
            }
            if(ct1 > n/2){
                return el;
            }

        }
        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element/)