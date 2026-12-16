[← Back to Strings](../../README.md)

# 🧩 #2839 — Check if Strings Can be Made Equal With Operations I (Python)

## 📖 Problem Statement

You are given two strings `s1` and `s2`, both of length `4`, consisting of **lowercase** English letters.

You can apply the following operation on any of the two strings **any** number of times:

  * Choose any two indices `i` and `j` such that `j - i = 2`, then **swap** the two characters at those indices in the string.



Return `true` _if you can make the strings_`s1` _and_`s2` _equal, and_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s1 = "abcd", s2 = "cdab"
    **Output:** true
    **Explanation:** We can do the following operations on s1:
    - Choose the indices i = 0, j = 2. The resulting string is s1 = "cbad".
    - Choose the indices i = 1, j = 3. The resulting string is s1 = "cdab" = s2.
    

**Example 2:**
    
    
    **Input:** s1 = "abcd", s2 = "dacb"
    **Output:** false
    **Explanation:** It is not possible to make the two strings equal.
    

**Constraints:**

  * `s1.length == s2.length == 4`
  * `s1` and `s2` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1_test.py`](../../../../../../test/python/strings/lc_2839_check_if_strings_can_be_made_equal_with_operations_i/Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1_test.py) · [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2_test.py`](../../../../../../test/python/strings/lc_2839_check_if_strings_can_be_made_equal_with_operations_i/Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2_test.py) · [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3_test.py`](../../../../../../test/python/strings/lc_2839_check_if_strings_can_be_made_equal_with_operations_i/Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1.py`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1.py)

```python
class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1:
    def canBeEqual(self, s1: str, s2: str) -> bool:
        if s1 == s2:
            return True
        elif (
            s1[0] == s2[2]
            and s1[2] == s2[0]
            and s1[1] == s2[3]
            and s1[3] == s2[1]
        ):
            return True
        elif (
            s1[0] == s2[0]
            and s1[2] == s2[2]
            and s1[1] == s2[3]
            and s1[3] == s2[1]
        ):
            return True
        elif (
            s1[1] == s2[1]
            and s1[3] == s2[3]
            and s1[0] == s2[2]
            and s1[2] == s2[0]
        ):
            return True
        return False
```

### 🐍 Python 2: God Is Great 294 — [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2.py`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/solutions/7712252/)_

```python
class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2:
    def canBeEqual(self, s1: str, s2: str) -> bool:
        even1, odd1 = "", ""
        even2, odd2 = "", ""

        for i in range(len(s1)):
            if i % 2 == 0:
                even1 += s1[i]
                even2 += s2[i]
            else:
                odd1 += s1[i]
                odd2 += s2[i]

        even1 = sorted(even1)
        even2 = sorted(even2)
        odd1 = sorted(odd1)
        odd2 = sorted(odd2)

        return even1 == even2 and odd1 == odd2
```

### 🐍 Python 3: 【Video】Even group and Odd group — [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3.py`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3.py)

#### 📝 Explanation

**Intuition**

Creating an even group and an odd group.

---

**[⭐️ 2839. Check if Strings Can be Made Equal With Operations I video is available from here](https://youtu.be/jihhD6vmJyA)**

---

**Approach**

**Problem Overview**

We are given two strings, `s1` and `s2`, each of length 4. We are allowed to perform the following operation any number of times:

> Swap two characters that are exactly 2 indices apart.

This means:

* You can swap index **0 and 2**
* You can swap index **1 and 3**

Additionally, this operation can be applied independently to both `s1` and `s2`.

**Goal**

Determine whether it is possible to make `s1` equal to `s2` using these operations.

---

**Key Intuition**

To solve this problem efficiently, we need to understand how the allowed swaps behave.

Consider the indices:

The allowed swaps are:

* (0 ↔ 2)
* (1 ↔ 3)

Now, notice something important:

* You **cannot** swap 0 and 1
* You **cannot** swap 0 and 3
* You **cannot** swap 1 and 2

**Critical Insight**

The indices naturally form two independent groups:

* **Even indices:** (0, 2)
* **Odd indices:** (1, 3)

Characters in these groups can only move within their own group.

> A character at an even index can never move to an odd index, and vice versa.

This separation is the key to solving the problem.

---

**Deriving the Solution**

Now that we understand the grouping, let’s think about what is required for `s1` and `s2` to become equal.

**Step 1: Even Indices**

The characters at indices (0, 2) can be rearranged freely within that group.

So, for both strings:

* Extract characters at even indices
* Check if they contain the same characters

**Step 2: Odd Indices**

Do the same for indices (1, 3).

**Final Condition**

We can make the strings equal if and only if:

> The even-index characters match, AND the odd-index characters match.

---

**Example Walkthrough**

**Example 1**

* Even indices: `"ac"` vs `"ca"` → match ✅
* Odd indices: `"bd"` vs `"db"` → match ✅

**Result: True**

---

**Example 2**

* Even indices: `"ac"` vs `"ca"` → match ✅
* Odd indices: `"bd"` vs `"ba"` → mismatch ❌

**Result: False**

In this case, no amount of swapping can fix the mismatch in the odd group.

---

**Time and Space Complexity**

**Time Complexity**

The input size is fixed (length = 4), so all operations are constant.

> **Time Complexity: O(1)**

If the string length were `n`, it would become:

> **O(n log n)** due to sorting

---

**Space Complexity**

We create small slices and sorted lists of constant size.

> **Space Complexity: O(1)**

---

**Conclusion**

The key to this problem is recognizing that:

* Even indices and odd indices form independent groups
* Characters cannot move between these groups
* We only need to compare the characters within each group

Once you see this pattern, the solution becomes simple and elegant.

---

**Final Thoughts**

This “grouping” idea appears in many string and array problems. Learning to identify these patterns can significantly improve your problem-solving skills in coding interviews.

If you found this helpful, consider practicing similar problems to reinforce the concept.

**[⭐️ 242. Valid Anagram video is available from here](https://youtu.be/UR9geRGBvhk)**

_Explanation source: [original post](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/solutions/7714778/)_

```python
class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3:
    def canBeEqual(self, s1: str, s2: str) -> bool:
        return sorted(s1[::2]) == sorted(s2[::2]) and sorted(s1[1::2]) == sorted(s2[1::2])
```
