[← Back to Dynamic Programming](../../README.md)

# 🧩 #2430 — Maximum Deletions on a String (Python)

## 📖 Problem Statement

You are given a string `s` consisting of only lowercase English letters. In one operation, you can:

  * Delete **the entire string** `s`, or
  * Delete the **first** `i` letters of `s` if the first `i` letters of `s` are **equal** to the following `i` letters in `s`, for any `i` in the range `1 <= i <= s.length / 2`.



For example, if `s = "ababc"`, then in one operation, you could delete the first two letters of `s` to get `"abc"`, since the first two letters of `s` and the following two letters of `s` are both equal to `"ab"`.

Return _the**maximum** number of operations needed to delete all of _`s`.

**Example 1:**
    
    
    **Input:** s = "abcabcdabc"
    **Output:** 2
    **Explanation:**
    - Delete the first 3 letters ("abc") since the next 3 letters are equal. Now, s = "abcdabc".
    - Delete all the letters.
    We used 2 operations so return 2. It can be proven that 2 is the maximum number of operations needed.
    Note that in the second operation we cannot delete "abc" again because the next occurrence of "abc" does not happen in the next 3 letters.
    

**Example 2:**
    
    
    **Input:** s = "aaabaab"
    **Output:** 4
    **Explanation:**
    - Delete the first letter ("a") since the next letter is equal. Now, s = "aabaab".
    - Delete the first 3 letters ("aab") since the next 3 letters are equal. Now, s = "aab".
    - Delete the first letter ("a") since the next letter is equal. Now, s = "ab".
    - Delete all the letters.
    We used 4 operations so return 4. It can be proven that 4 is the maximum number of operations needed.
    

**Example 3:**
    
    
    **Input:** s = "aaaaa"
    **Output:** 5
    **Explanation:** In each operation, we can delete the first letter of s.
    

**Constraints:**

  * `1 <= s.length <= 4000`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2430_MaximumDeletionsOnAString_Approach1_test.py`](../../../../../../test/python/dp/lc_2430_maximum_deletions_on_a_string/Solution2430_MaximumDeletionsOnAString_Approach1_test.py) · [`Solution2430_MaximumDeletionsOnAString_Approach2_test.py`](../../../../../../test/python/dp/lc_2430_maximum_deletions_on_a_string/Solution2430_MaximumDeletionsOnAString_Approach2_test.py)

### 🐍 Python 1: Runtime beats 97% [EXPLAINED] — [`Solution2430_MaximumDeletionsOnAString_Approach1.py`](./Solution2430_MaximumDeletionsOnAString_Approach1.py)

#### 📝 Explanation

**Intuition**

Find the maximum number of operations where in each operation, we delete a prefix of the string if it matches the subsequent part of the string.

**Approach**

Start with the first valid operation, then for each position in the string, check if we can match a substring starting from that position with a previous part of the string, update the number of operations if a match is found, and keep track of the best solution.

**Complexity**

- Time complexity:
O(n^2) where n is the length of the string, due to nested loops that check substrings.

- Space complexity:
O(n) for storing the list of valid operations.

_Explanation source: [original post](https://leetcode.com/problems/maximum-deletions-on-a-string/solutions/6179330/)_

```python
class Solution2430_MaximumDeletionsOnAString_Approach1:
    def deleteString(self, s: str) -> int:
        dp = [(1, 0)]  # Start with the first valid operation
        for i in range(1, len(s)):  # Iterate through the string
            if s[i] != s[0]: continue  # Skip if the current char doesn't match the first char
            for x, j in reversed(dp):  # Check previous valid operations
                k = 2 * i - j  # Check the length for possible match
                if k <= len(s) and s[j:i] == s[i:k]:  # Valid match
                    dp.append((x + 1, i))  # Store the new operation
                    break
        return dp[-1][0]  # Return the max number of operations
```

### 🐍 Python 2: Quadratic Time Solution — [`Solution2430_MaximumDeletionsOnAString_Approach2.py`](./Solution2430_MaximumDeletionsOnAString_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

Given a string $$s$$
Iterate over all substrings $$s[n-1], s[n-2 ...n-1], ... s[0 ... n-1]$$.
Let $$DP[i]$$ be the maximum number of operations for substring $$s[i ...n-1]$$
For each substring $$s[i ...n-1]$$
Iterate over all $$j's$$ in interval $$j \in [0,n-1-i]$$.
Check if $$s[i ... i+j] = s[i+j+1 ... i+2j+1]$$
If so, then we can remove the first $$j$$ letters from $$s[i ...n-1]$$.

So $$DP[i] = max(DP[i],  1 + DP[i+j+1])$$

**Complexity**

- Time complexity:$$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-deletions-on-a-string/solutions/7511126/)_

```python
class Solution2430_MaximumDeletionsOnAString_Approach2:
    def deleteString(self, s: str) -> int:
        n = len(s)

        DP = [1] * n


        for i in range(n-2,-1,-1):
            substr = s[i:]
            # print(substr)
            for j in range(len(substr)//2):
                first_j_letters = substr[0:j+1]

                second_j_letters = substr[j+1:2*(j+1)]

                if first_j_letters == second_j_letters:
                    DP[i] = max(DP[i],
                                DP[i+j+1] + 1
                    )
                # print("\t",first_j_letters, second_j_letters)

        # print(DP)
        return DP[0]
```
