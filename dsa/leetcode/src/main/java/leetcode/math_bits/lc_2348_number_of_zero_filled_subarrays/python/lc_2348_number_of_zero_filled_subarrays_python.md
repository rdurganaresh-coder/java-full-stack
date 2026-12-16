[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2348 — Number of Zero-Filled Subarrays (Python)

## 📖 Problem Statement

Given an integer array `nums`, return _the number of**subarrays** filled with _`0`.

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,0,0,2,0,0,4]
    **Output:** 6
    **Explanation:** 
    There are 4 occurrences of [0] as a subarray.
    There are 2 occurrences of [0,0] as a subarray.
    There is no occurrence of a subarray with a size more than 2 filled with 0. Therefore, we return 6.

**Example 2:**
    
    
    **Input:** nums = [0,0,0,2,0,0]
    **Output:** 9
    **Explanation:** There are 5 occurrences of [0] as a subarray.
    There are 3 occurrences of [0,0] as a subarray.
    There is 1 occurrence of [0,0,0] as a subarray.
    There is no occurrence of a subarray with a size more than 3 filled with 0. Therefore, we return 9.
    

**Example 3:**
    
    
    **Input:** nums = [2,10,2019]
    **Output:** 0
    **Explanation:** There is no subarray filled with 0. Therefore, we return 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2348_NumberOfZeroFilledSubarrays_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2348_number_of_zero_filled_subarrays/Solution2348_NumberOfZeroFilledSubarrays_Approach1_test.py) · [`Solution2348_NumberOfZeroFilledSubarrays_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2348_number_of_zero_filled_subarrays/Solution2348_NumberOfZeroFilledSubarrays_Approach2_test.py) · [`Solution2348_NumberOfZeroFilledSubarrays_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2348_number_of_zero_filled_subarrays/Solution2348_NumberOfZeroFilledSubarrays_Approach3_test.py)

### 🐍 Python 1: Zero-Filled Subarrays | 100 % Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution2348_NumberOfZeroFilledSubarrays_Approach1.py`](./Solution2348_NumberOfZeroFilledSubarrays_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- At first glance, the problem asks us to count all subarrays filled only with zeros. A brute force approach would be to generate all subarrays and check them one by one, but that would be too slow.
- Instead, we can notice a pattern: if we know how many consecutive zeros we have so far, then we can directly calculate how many new zero-filled subarrays end at the current position.
**Approach**

<!-- Describe your approach to solving the problem. -->
We traverse the array once while maintaining a counter (streak) for consecutive zeros.
1. If the current element is 0, we extend the streak by +1.
- Every new zero extends all previous zero-subarrays and also forms a new single-element subarray.
- So we add streak to our answer.

2. If the current element is non-zero, we reset streak = 0 because a zero-filled subarray cannot continue past it.

By accumulating in this way, we efficiently count all zero-filled subarrays in a single pass.
**Complexity**

- Time complexity: O (N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-zero-filled-subarrays/solutions/7097069/)_

```python
class Solution2348_NumberOfZeroFilledSubarrays_Approach1:
    def zeroFilledSubarray(self, nums: List[int]) -> int:
        cnt, streak = 0, 0
        for num in nums:
            if num == 0:
                streak += 1
                cnt += streak
            else:
                streak = 0
        return cnt
```

### 🐍 Python 2: N(N+1)/2 vs 1 line|beats 100% — [`Solution2348_NumberOfZeroFilledSubarrays_Approach2.py`](./Solution2348_NumberOfZeroFilledSubarrays_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago.

Let's begin with the very case for nums=[0,0,0,0].
There are 4 occurrences of [0] as a subarray.
There are 3 occurrences of [0,0] as a subarray.
There are 2 occurrence of [0,0,0] as a subarray.
There is 1 occurrence of [0,0,0,0] as a subarray.
4+3+2+1=4*(4+1)/2=10

In a similar way, when nums is filled with N times 0, it is not hard to conclude that there are exactly `N*(N+1)/2` subarrays filled with 0.
C++/ Py3 1-liners are added

[LC. 605/ LC 2348. Please turn on English subtitles if necessary]
I also used the similar idea to solve the problem "can-place-flowers"!
https://leetcode.com/problems/can-place-flowers/solutions/7097087/nn120ms-by-anwendeng-jglu/)

**Approach**

<!-- Describe your approach to solving the problem. -->
1. To reduce the checking after the loop, 1 is appended to the array nums.
2. Use the loop to find out the lengths N's of  maximal subarrays filling with 0. Then use the formula `N*(N+1)/2` to sum up.

3. Add a new C++ by using 2-pointer method also the formula
4. add a 1 liner C++
5. add a Python 1-line code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**2nd Approach||C++ 0ms**

**1-liner ||C++ & Python**

**1-liner without branch**

_Explanation source: [original post](https://leetcode.com/problems/number-of-zero-filled-subarrays/solutions/7097066/)_

```python
class Solution2348_NumberOfZeroFilledSubarrays_Approach2:
    def zeroFilledSubarray(self, nums: List[int]) -> int:
        return (Len:=0) or sum( Len:=Len+1 if x==0 else 0 for x in nums )
```

### 🐍 Python 3: Video SOlution Attached Solution Of the Day — [`Solution2348_NumberOfZeroFilledSubarrays_Approach3.py`](./Solution2348_NumberOfZeroFilledSubarrays_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-zero-filled-subarrays/solutions/7097198/)_

```python
class Solution2348_NumberOfZeroFilledSubarrays_Approach3:
    def zeroFilledSubarray(self, nums: List[int]) -> int:
        total =0
        count =0
        for n in nums:
            if n ==0:
                count=count+1
            else:
                total += count * (count + 1) // 2
                count=0
        total += count * (count + 1) // 2
        return total
```
