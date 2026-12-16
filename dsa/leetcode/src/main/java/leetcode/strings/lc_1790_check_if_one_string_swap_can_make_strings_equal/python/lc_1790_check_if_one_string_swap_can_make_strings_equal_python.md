[← Back to Strings](../../README.md)

# 🧩 #1790 — Check if One String Swap Can Make Strings Equal (Python)

## 📖 Problem Statement

You are given two strings `s1` and `s2` of equal length. A **string swap** is an operation where you choose two indices in a string (not necessarily different) and swap the characters at these indices.

Return `true` _if it is possible to make both strings equal by performing**at most one string swap** on **exactly one** of the strings. _Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s1 = "bank", s2 = "kanb"
    **Output:** true
    **Explanation:** For example, swap the first character with the last character of s2 to make "bank".
    

**Example 2:**
    
    
    **Input:** s1 = "attack", s2 = "defend"
    **Output:** false
    **Explanation:** It is impossible to make them equal with one string swap.
    

**Example 3:**
    
    
    **Input:** s1 = "kelb", s2 = "kelb"
    **Output:** true
    **Explanation:** The two strings are already equal, so no string swap operation is required.
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 100`
  * `s1.length == s2.length`
  * `s1` and `s2` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1_test.py`](../../../../../../test/python/strings/lc_1790_check_if_one_string_swap_can_make_strings_equal/Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1_test.py) · [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2_test.py`](../../../../../../test/python/strings/lc_1790_check_if_one_string_swap_can_make_strings_equal/Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2_test.py) · [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3_test.py`](../../../../../../test/python/strings/lc_1790_check_if_one_string_swap_can_make_strings_equal/Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1.py`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1.py)

```python
class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1:
    def areAlmostEqual(self, s1: str, s2: str) -> bool:
        if s1 == s2:
            return True
        s1_frequency_map = [0] * 26
        s2_frequency_map = [0] * 26
        num_diffs = 0

        for i in range(len(s1)):
            s1_char = s1[i]
            s2_char = s2[i]

            if s1_char != s2_char:
                num_diffs += 1
                # num_diffs is more than 2, one string swap will not make two strings equal
                if num_diffs > 2:
                    return False

            # increment frequencies
            s1_frequency_map[ord(s1_char) - ord("a")] += 1
            s2_frequency_map[ord(s2_char) - ord("a")] += 1

        # check if frequencies are equal
        return s1_frequency_map == s2_frequency_map
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2.py`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2.py)

```python
class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2:
    def areAlmostEqual(self, s1: str, s2: str) -> bool:
        first_index_diff = 0
        second_index_diff = 0
        num_diffs = 0
        for i in range(len(s1)):
            if s1[i] != s2[i]:
                num_diffs += 1
                # num_diffs is more than 2, one string swap will not make two strings equal
                if num_diffs > 2:
                    return False
                elif num_diffs == 1:
                    # store the index of first difference
                    first_index_diff = i
                else:
                    # store the index of second difference
                    second_index_diff = i
        # check if swap is possible
        return (
            s1[first_index_diff] == s2[second_index_diff]
            and s1[second_index_diff] == s2[first_index_diff]
        )
```

### 🐍 Python 3: Beats 100% | Solution for LeetCode#1790 — [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3.py`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When comparing two strings, we need to determine if we can make them equal by swapping at most one pair of characters. If the strings are already identical, we can return true immediately. Otherwise, we need to check if exactly two characters can be swapped to make the strings equal.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize Variables:
	- Use variables i and j to store the indices of characters that differ between the two strings. Initialize them to -1.
	- Use a counter cnt to count the number of differing positions.
2. Iterate Through the Strings:
	- Traverse each character of the strings using a loop.
	- If characters at the current position differ, increment the counter cnt.
	- Store the index of the differing characters in i and j when cnt is 1 and 2 respectively.
3. Check Conditions:
	- If cnt is 0, the strings are already equal, so return true.
	- If cnt is 2, check if swapping the characters at positions i and j in one string makes it equal to the other string.
	- If both conditions are met, return true; otherwise, return false.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-one-string-swap-can-make-strings-equal/solutions/6376377/)_

```python
class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3(object):
    def areAlmostEqual(self, s1, s2):
        """
        :type s1: str
        :type s2: str
        :rtype: bool
        """
        i=-1
        j=-1
        cnt=0
        for k in range(0, len(s1)):
            if s1[k]!=s2[k]:
                cnt+=1
                if i==-1: i=k
                elif j==-1: j=k

        if cnt==0: return True
        elif cnt==2 and s1[i]==s2[j] and s1[j]==s2[i]: return True

        return False
```
