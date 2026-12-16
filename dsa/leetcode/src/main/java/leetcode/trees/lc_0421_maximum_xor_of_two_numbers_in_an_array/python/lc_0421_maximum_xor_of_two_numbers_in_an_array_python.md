[← Back to Trees & Tries](../../README.md)

# 🧩 #421 — Maximum XOR of Two Numbers in an Array (Python)

## 📖 Problem Statement

Given an integer array `nums`, return _the maximum result of_`nums[i] XOR nums[j]`, where `0 <= i <= j < n`.

**Example 1:**
    
    
    **Input:** nums = [3,10,5,25,2,8]
    **Output:** 28
    **Explanation:** The maximum result is 5 XOR 25 = 28.
    

**Example 2:**
    
    
    **Input:** nums = [14,70,53,83,49,91,36,80,92,51,66,70]
    **Output:** 127
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^5`
  * `0 <= nums[i] <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0421_MaximumXorOfTwoNumbersInAnArray_test.py`](../../../../../../test/python/trees/lc_0421_maximum_xor_of_two_numbers_in_an_array/Solution0421_MaximumXorOfTwoNumbersInAnArray_test.py)

### 🐍 Python 1: Understanding Bitwise Operators for Elegant Solution — [`Solution0421_MaximumXorOfTwoNumbersInAnArray.py`](./Solution0421_MaximumXorOfTwoNumbersInAnArray.py)

#### 📝 Explanation

**Intuition**

The intuition you need to solve this problem involves one important property of binary numbers and an important property of the xor operator.

1. The most significant bit is the only bit you need to check to determine wether a bit will be used in the maximum result. eg. If you have `A = 1000 0000`, `B = 0011 1111`, and `C = 0001 1111` then you want to find the maximum value of the `xor` of two of the binary numbers, regardless of what the result of B and C is, you are going to include A. This is because As 8th bit is turned on which is highest bit that is also turned on. This is important because it means we can use a greedy approach to finding the maximum sum. We only need to check if each bit,from most significant bit to least, has the possiblity of turning on. If it is possible to turn it on. We will turn it on.
---
> If you are interested this is really just because binary numbers are ordered so that there are only two values for each numbers place. So you can use a binary check in the most significant bit to determine if a number in binary is greater or equal to another. While checking a base 10 number would require 10 different checks. And by checking the place you can only determine if a number is greater than another number. So checking max numbers is a lot easier. This is one of the great properties of binary numbers and why they are used to represent data in a computer.

2. if `a ^ b = c` then `a ^ c = b` and `b ^ c = a` if you know this then you can check that a pair exsists for a chosen bit pattern. Since we know that we are going to be evaluating bits from most significant to least significant, we really only need to check if a certain bit pattern can possibly exist in our set of numbers.

**Approach**

In order to implement this solution we will first need a way to check each bit to determine weather it can be turned on by our list. So we can use a mask and set each bit one after the other to see if the pattern exsists. So what we want to achieve is mask that through each iteration will set the next most significant bit. eg. `mask = 0000 0000` -> `mask = 1000 0000` -> `mask = 1100 0000`. This is a representation of setting a mask if our numbers were 8 bits wide. However if you look at the problem paramaters the size of the numbers that can be represented apears to be an 4 byte number.

Constraints:

`1 <= nums.length <= 2 * 10^5`
`0 <= nums[i] <= 2^31 - 1`

So we would want to set the mask starting at bit 31 or the 32nd bit in the number. So we want to loop through the mask 32 times. that would look like:

This mask will help us process the bits from most significant to least significant. We are basically masking all the bits beneath the one we are trying to check by setting them all to zero. So to mask each numbers bits we go through them like this:

Then we save those numbers in dictionary named prefixes. That way we can use the `in` operator in constant time. Then we want to check and see if we can turn on a bit our current index. So first we create a candidate that will represent what our max_xor would look like if we turned bit i to on/high.

Now to see if this `max_xor` is possible we will check the result of xoring each of the `prefixes` with the `candidate` for our next `max_xor`. If candidate is possible it will show up in the xor of prefix and candidate because of the second property of xor. if `a ^ b = c` then `a ^ c = b` and `b ^ c = a`. in other words if `prefix_a ^ prefix_b = candidate` then `prefix_a ^ candidate = prefix_b` So then in our code we write.

So that way we know that if `prefix_a ^ candidate` exsists in prefixes. Our current candidate for max_xor is possible and we should set it and go to checking the next bit.

After we check all 32 bits we can return out `max_xor`

**Complexity**

- Time complexity:
`
O(N) # - looping through prefixes is dependent on the size of the nums array
`

- Space complexity:
`
O(N) # - Since you store a dictionary of size of nums in prefixes
`

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/solutions/7272355/)_

```python
class Solution0421_MaximumXorOfTwoNumbersInAnArray:
    def findMaximumXOR(self, nums: List[int]) -> int:
        mask = 0
        max_xor = 0
        for i in range(32, -1, -1):
            #set each bit and printing
            mask |= (1 << i)
            prefixes = {num & mask for num in nums}
            candidate = max_xor | (1 << i)
            for prefix in prefixes:
                if prefix ^ candidate in prefixes:
                    max_xor |= candidate
                    break

        return max_xor
```
