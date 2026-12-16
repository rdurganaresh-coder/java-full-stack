[← Back to Dynamic Programming](../../README.md)

# 🧩 #2745 — Construct the Longest New String (Python)

## 📖 Problem Statement

You are given three integers `x`, `y`, and `z`.

You have `x` strings equal to `"AA"`, `y` strings equal to `"BB"`, and `z` strings equal to `"AB"`. You want to choose some (possibly all or none) of these strings and concatenate them in some order to form a new string. This new string must not contain `"AAA"` or `"BBB"` as a substring.

Return _the maximum possible length of the new string_.

A **substring** is a contiguous **non-empty** sequence of characters within a string.

**Example 1:**
    
    
    **Input:** x = 2, y = 5, z = 1
    **Output:** 12
    **Explanation:** We can concatenate the strings "BB", "AA", "BB", "AA", "BB", and "AB" in that order. Then, our new string is "BBAABBAABBAB". 
    That string has length 12, and we can show that it is impossible to construct a string of longer length.
    

**Example 2:**
    
    
    **Input:** x = 3, y = 2, z = 2
    **Output:** 14
    **Explanation:** We can concatenate the strings "AB", "AB", "AA", "BB", "AA", "BB", and "AA" in that order. Then, our new string is "ABABAABBAABBAA". 
    That string has length 14, and we can show that it is impossible to construct a string of longer length.
    

**Constraints:**

  * `1 <= x, y, z <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2745_ConstructTheLongestNewString_test.py`](../../../../../../test/python/dp/lc_2745_construct_the_longest_new_string/Solution2745_ConstructTheLongestNewString_test.py)

### 🐍 Python 1: Best Simple Solution|| Full Explanation|| O(1) time complexity|| O(1) Space Complexity||  — [`Solution2745_ConstructTheLongestNewString.py`](./Solution2745_ConstructTheLongestNewString.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
I tried to create a pair where no "AAA" or "BBB" substrings are present.

**Approach**

- I realized that a string formed by alternating "ABABAB..." will never contain "AAA" or "BBB" as substrings.
- Next, I considered the pattern "AABB", which can be represented as xy
    - If x != y, it means we can form a pattern like "AABBAA..." and the maximum length will be 2 * min(x, y) + 1. For example, if x = 2 and y = 6, the string could be "yxyxy", keeping the lesser one in the middle which us x in this case .
    - If x == y, however, we can't add the extra one, and the best we can do is form an alternating "xyxy..." pattern.
- Finally, we can combine both parts to get the longest string possible.

Example:
For x = 5, y = 2, and z = 4, the process is as follows:

1. Start with the alternating "ABABAB..." pattern, which gives us 2 * z = 8.
2. Since x != y, we form an additional "AABBAABB..." pattern, yielding (2 * min(x, y) + 1) * 2 = 10.
3. Adding these together results in the final string: "ABABABABAABBAABBAA", which has a length of 18.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/construct-the-longest-new-string/solutions/6639418/)_

```python
class Solution2745_ConstructTheLongestNewString:
    def longestString(self, x: int, y: int, z: int) -> int:
        return 2*z + (min(x,y)*2 + 1)*2 if x != y else 2*z + (min(x,y)*2 )*2
```
