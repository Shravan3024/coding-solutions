# Maximum Product Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums`, find a subarray that has the largest product, and return  *the product*.

The test cases are generated so that the answer will fit in a  **32-bit**  integer.

 **Note**  that the product of an array with a single element is the value of that element.

 

 **​​​​​​​Example 1:** 

```
Input:OriginalJava nums = [2,3,-2,4]
Output: 6
Explanation: [2,3] has the largest product 6.

```

 **Example 2:** 

```
Input: nums = [-2,0,-1]
Output: 0
Explanation: The result cannot be 2, because [-2,-1] is not a subarray.

```

 

 **Constraints:** 

- 1 <= nums.length <= 2 * 104
- -10 <= nums[i] <= 10
- The product of any subarray of nums is guaranteed to fit in a 32-bit integer.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 46.7 MB (beats 50.25%)  
**Submitted:** 2026-12-11T19:53:44.440Z  

```java
class Solution {
    public int maxProduct(int[] nums) {
        int prod = 1;
        int maxprod = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            prod *= nums[i];
            maxprod = Math.max(prod,maxprod); 

            if(prod == 0){
                prod = 1;
            }
        }
        prod = 1;
        for(int i = nums.length - 1; i >= 0; i--){
            prod *= nums[i];
            maxprod = Math.max(prod,maxprod); 

            if(prod == 0){
                prod = 1;
            }
        }
    return maxprod;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-product-subarray/)