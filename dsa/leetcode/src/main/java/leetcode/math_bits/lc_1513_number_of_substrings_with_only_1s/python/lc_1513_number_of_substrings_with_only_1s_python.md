[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1513 — Number of Substrings With Only 1s (Python)

## 📖 Problem Statement

Given a binary string `s`, return _the number of substrings with all characters_ `1` _'s_. Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "0110111"
    **Output:** 9
    **Explanation:** There are 9 substring in total with only 1's characters.
    "1" -> 5 times.
    "11" -> 3 times.
    "111" -> 1 time.

**Example 2:**
    
    
    **Input:** s = "101"
    **Output:** 2
    **Explanation:** Substring "1" is shown 2 times in s.
    

**Example 3:**
    
    
    **Input:** s = "111111"
    **Output:** 21
    **Explanation:** Each substring contains only 1's characters.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1513_NumberOfSubstringsWithOnly1s_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1513_number_of_substrings_with_only_1s/Solution1513_NumberOfSubstringsWithOnly1s_Approach1_test.py) · [`Solution1513_NumberOfSubstringsWithOnly1s_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1513_number_of_substrings_with_only_1s/Solution1513_NumberOfSubstringsWithOnly1s_Approach2_test.py) · [`Solution1513_NumberOfSubstringsWithOnly1s_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1513_number_of_substrings_with_only_1s/Solution1513_NumberOfSubstringsWithOnly1s_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1513_NumberOfSubstringsWithOnly1s_Approach1.py`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach1.py)

```python
class Solution1513_NumberOfSubstringsWithOnly1s_Approach1:
    def numSub(self, s: str) -> int:
        total, consecutive = 0, 0
        length = len(s)
        for i in range(length):
            if s[i] == "0":
                total += consecutive * (consecutive + 1) // 2
                consecutive = 0
            else:
                consecutive += 1

        total += consecutive * (consecutive + 1) // 2
        total %= 10**9 + 7
        return total
```

### 🐍 Python 2: single loop-> branchless|beats 100% — [`Solution1513_NumberOfSubstringsWithOnly1s_Approach2.py`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When a segment of length k with all 1's it has
$$1+2+\cdots+k=\frac{k(k+1)}{2}$$
number of substrings  with all 1's.
[This video explains the 2nd approach, & uses -1 mask to achieve a branchless code. Please turn on the English subtitles if necessary]
Other approach  is just `ans+=++cnt if c=='1' else cnt=0`; this approach has Py3 1-liner.
Implementations: C, C++, Py3, Java
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Set `mod=1e9+7`
2. let `ans=0`
3. proceed the loop

4. don't forget the last one segment of all 1's if its tail is the tail of s: `ans=(ans+(long long)count*(count+1)/2%mod)`
5. return `ans`
6. Use -1 mask trick to achieve a branchless code.
7. Add Py3
8. Add C
9. Add Java
10. Add C++ 3rd code by using other approach: `ans+=++cnt if c=='1' else cnt=0`
11. Add Py3 1-liner
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Branchless Code|C/C++ 0ms**

**Other approach+ branchless|C++ 0ms**

**Py3 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/number-of-substrings-with-only-1s/solutions/7351052/)_

```python
class Solution1513_NumberOfSubstringsWithOnly1s_Approach2:
    def numSub(self, s: str) -> int:
        mod=10**9+7
        count=0
        ans=0
        for c in s:
            is0=c=='0'
            ans+=(-is0 & count*(count+1)//2)
            ans%=mod
            count=(-(not is0) & count+1)
        ans=ans+count*(count+1)//2%mod
        return ans
```

### 🐍 Python 3: ⚡️Solution of the Day || 🎯98.98% Beats || ✅ Step by Step Explanation — [`Solution1513_NumberOfSubstringsWithOnly1s_Approach3.py`](./Solution1513_NumberOfSubstringsWithOnly1s_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem is to count the number of substrings that consist only of `'1'` in a binary string.

**Example:**

If you have a run of `"111"`:

- Substrings of all 1’s are: `"1", "1", "1", "11", "11", "111"`

- That’s **6 substrings**, which equals:

So the key insight:

**Each consecutive group of k `'1'` characters contributes**
`k * (k + 1) / 2` substrings of all `1’`s.

This code scans the string, counts the length of each consecutive block of `'1'`, and each time it hits a `'0'` (or the string ends), it adds the number of substrings from that block.

**Approach**

1. Initialize counters:

    - `consecutive` → counts current run of `'1'`

    - `total` → total number of valid substrings

1. Iterate through each character in the string:

    - If the character is `'1'`, increment consecutive.

    - If the character is `'0'`:

        - We just ended a streak of ones
→ compute substrings: `consecutive * (consecutive + 1) / 2`

        - Add to `total`, apply modulo

        - Reset `consecutive = 0`

1. After the **loop**, handle any leftover streak of `'1'`.

1. Return `total` modulo **1e9+7**

**✔️ Summary**

| Aspect               | Explanation                                                                         |
| -------------------- | ----------------------------------------------------------------------------------- |
| **Intuition**        | Count consecutive runs of 1’s; each run of length k contributes k(k+1)/2 substrings |
| **Approach**         | Single pass, accumulate lengths of 1’s, reset on 0, compute substring totals        |
| **Time Complexity**  | O(n)                                                                                |
| **Space Complexity** | O(1)                                                                                |

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/number-of-substrings-with-only-1s/solutions/7351798/)_

```python
class Solution1513_NumberOfSubstringsWithOnly1s_Approach3(object):
    def numSub(self, s):
        lyst = s.split("0")
        cnt = 0
        for i in lyst:
            cnt += len(i)*(len(i)+1)//2
        return cnt %(10**9+7)
```
