[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #942 — DI String Match (Python)

## 📖 Problem Statement

A permutation `perm` of `n + 1` integers of all the integers in the range `[0, n]` can be represented as a string `s` of length `n` where:

  * `s[i] == 'I'` if `perm[i] < perm[i + 1]`, and
  * `s[i] == 'D'` if `perm[i] > perm[i + 1]`.



Given a string `s`, reconstruct the permutation `perm` and return it. If there are multiple valid permutations perm, return **any of them**.

**Example 1:**
    
    
    **Input:** s = "IDID"
    **Output:** [0,4,1,3,2]
    

**Example 2:**
    
    
    **Input:** s = "III"
    **Output:** [0,1,2,3]
    

**Example 3:**
    
    
    **Input:** s = "DDI"
    **Output:** [3,2,0,1]
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'I'` or `'D'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0942_DiStringMatch_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0942_di_string_match/Solution0942_DiStringMatch_Approach1_test.py) · [`Solution0942_DiStringMatch_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0942_di_string_match/Solution0942_DiStringMatch_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0942_DiStringMatch_Approach1.py`](./Solution0942_DiStringMatch_Approach1.py)

```python
class Solution0942_DiStringMatch_Approach1:
    def diStringMatch(self, s: str) -> List[int]:
        lo, hi = 0, len(s)
        ans = []
        for x in s:
            if x == "I":
                ans.append(lo)
                lo += 1
            else:
                ans.append(hi)
                hi -= 1

        return ans + [lo]
```

### 🐍 Python 2: Efficient Two Pointer solution to this Shitty Question.  — [`Solution0942_DiStringMatch_Approach2.py`](./Solution0942_DiStringMatch_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This question is poorly worded.

The problem asks us to reconstruct a permutation of numbers from 0 to n based on a string of instructions: 'I' (Increase) and 'D' (Decrease).

- 'I' (Increase): The current number must be smaller than the next one. The safest way to guarantee this is to pick the smallest available number. If we pick the absolute minimum (e.g., 0), whatever we pick next is guaranteed to be larger.

- 'D' (Decrease): The current number must be larger than the next one. The safest way to guarantee this is to pick the largest available number. If we pick the absolute maximum (e.g., n), whatever we pick next is guaranteed to be smaller.

By always picking the extreme values (smallest for 'I', largest for 'D'), we greedily satisfy the condition for the current step while leaving the remaining numbers in a valid range for future steps.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize Pointers:

    left = 0: Represents the smallest available number in our range.

    right = n (length of string): Represents the largest available number.

2. Iterate through String: Loop through every character in s.

    If 'I': Append the current left value to the result and increment left. (We used the smallest number, so the next available smallest is now left + 1).

    If 'D': Append the current right value to the result and decrement right. (We used the largest number, so the next available largest is now right - 1).

3. Final Step: After the loop, left and right will meet at the one remaining number. Append this last number to the result to complete the permutation.

4. Return: The constructed list.
**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/di-string-match/solutions/7409837/)_

```python
class Solution0942_DiStringMatch_Approach2:
    def diStringMatch(self, s: str) -> List[int]:
        left = 0
        right = len(s)

        res = []
        for char in s:
            if char == 'I':
                res.append(left)
                left+=1
            else:
                res.append(right)
                right-=1
        res.append(left)
        return res
```
