[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2177 — Find Three Consecutive Integers That Sum to a Given Number (Python)

## 📖 Problem Statement

Given an integer `num`, return _three consecutive integers (as a sorted array)__that**sum** to _`num`. If `num` cannot be expressed as the sum of three consecutive integers, return _an**empty** array._

**Example 1:**
    
    
    **Input:** num = 33
    **Output:** [10,11,12]
    **Explanation:** 33 can be expressed as 10 + 11 + 12 = 33.
    10, 11, 12 are 3 consecutive integers, so we return [10, 11, 12].
    

**Example 2:**
    
    
    **Input:** num = 4
    **Output:** []
    **Explanation:** There is no way to express 4 as the sum of 3 consecutive integers.
    

**Constraints:**

  * `0 <= num <= 10^15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber_test.py`](../../../../../../test/python/math_bits/lc_2177_find_three_consecutive_integers_that_sum_to_a_given_number/Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber_test.py)

### 🐍 Python 1: optimal approach — [`Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber.py`](./Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
algebra

**Approach**

<!-- Describe your approach to solving the problem. -->
mathimatical approach

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
o(1)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
o(n)

_Explanation source: [original post](https://leetcode.com/problems/find-three-consecutive-integers-that-sum-to-a-given-number/solutions/7076045/)_

```python
class Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber:
    def sumOfThree(self, num: int) -> List[int]:
        s = []
        if (num-3)%3==0: #to find the first number
            x=(num-3)//3 # here x and x+1 and x+2 are the required numbers so mathimatically x(x+1)(x+2)=nums by changings we can write x=(nums-3)//3
            s.append(x)
            s.append(x+1)
            s.append(x+2)
        return s
```
