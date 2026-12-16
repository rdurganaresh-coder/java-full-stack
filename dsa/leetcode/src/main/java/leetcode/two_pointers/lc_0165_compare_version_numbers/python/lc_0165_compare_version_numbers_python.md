[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #165 — Compare Version Numbers (Python)

## 📖 Problem Statement

Given two **version strings** , `version1` and `version2`, compare them. A version string consists of **revisions** separated by dots `'.'`. The **value of the revision** is its **integer conversion** ignoring leading zeros.

To compare version strings, compare their revision values in **left-to-right order**. If one of the version strings has fewer revisions, treat the missing revision values as `0`.

Return the following:

  * If `version1 < version2`, return -1.
  * If `version1 > version2`, return 1.
  * Otherwise, return 0.



**Example 1:**

**Input:** version1 = "1.2", version2 = "1.10"

**Output:** -1

**Explanation:**

version1's second revision is "2" and version2's second revision is "10": 2 < 10, so version1 < version2.

**Example 2:**

**Input:** version1 = "1.01", version2 = "1.001"

**Output:** 0

**Explanation:**

Ignoring leading zeroes, both "01" and "001" represent the same integer "1".

**Example 3:**

**Input:** version1 = "1.0", version2 = "1.0.0.0"

**Output:** 0

**Explanation:**

version1 has less revisions, which means every missing revision are treated as "0".

**Constraints:**

  * `1 <= version1.length, version2.length <= 500`
  * `version1` and `version2` only contain digits and `'.'`.
  * `version1` and `version2` **are valid version numbers**.
  * All the given revisions in `version1` and `version2` can be stored in a **32-bit integer**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0165_CompareVersionNumbers_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0165_compare_version_numbers/Solution0165_CompareVersionNumbers_Approach1_test.py) · [`Solution0165_CompareVersionNumbers_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0165_compare_version_numbers/Solution0165_CompareVersionNumbers_Approach2_test.py) · [`Solution0165_CompareVersionNumbers_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0165_compare_version_numbers/Solution0165_CompareVersionNumbers_Approach3_test.py)

### 🐍 Python 1: C strsep vs Py3 split vs 2-pointer||beats 100% — [`Solution0165_CompareVersionNumbers_Approach1.py`](./Solution0165_CompareVersionNumbers_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done before. Add a C solution with `strsep`

Convert the chars to int & compare the numbers x1 & x2
Use a nested loop to solve.

Other C approach uses `strtok_r` which is fast, runs 0ms & beats 100%. The method is old but works well!

Python code uses string split.
**Approach**

<!-- Describe your approach to solving the problem. -->
I think 2-pointer method is always the best, not using other modules & very easy to understand:
1. Use a nested loop with condition `i<n1 || j<n2`
2. The conversion of chars to int is using

the conversion to x2 is similar.
3.  At the end of this iteration in the loop

4. C string has `strtok`, `strtok_r` & `strsep`; the last 2 are implemented. `strtok` is old & treated by some as unsafe; `strtok_r` is similar to `strtok` & thread-safe, `strsep` is not for MSVC.
5. For the usual usage for C++, I prefer `boot::split` which is not put into the C++ standard, what a sadness. Some stuffs from C++20, C++23 are too new for me.
6. The implementation for Python is using string split; this method can be applied also for other languages.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(\max(|v1|, |v2|))$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Code|using strsep|0ms**

**Python using string split|0ms**

**Good Old Codes using 2 pointers||C C++ 0ms Beats 100%**

**C using strtok_r||0ms Beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/compare-version-numbers/solutions/7215418/)_

```python
class Solution0165_CompareVersionNumbers_Approach1:
    def compareVersion(self, v1: str, v2: str) -> int:
        V1=v1.split('.')
        V2=v2.split('.')
        n1, n2=len(V1), len(V2)
        for x1, x2 in zip(V1, V2):
            if int(x1)<int(x2): return -1
            if int(x1)>int(x2): return 1
        n3=min(n1, n2)
        if n1<n2: 
            return -1 if any(int(V2[i])>0 for i in range(n3, n2)) else 0
        elif n1>n2:
            return 1 if any(int(V1[i])>0 for i in range(n3, n1)) else 0
        return 0
```

### 🐍 Python 2: 🔥Super Easy Beats 100% | ✅Beginner clean code | JAVA,C++,PYTHON — [`Solution0165_CompareVersionNumbers_Approach2.py`](./Solution0165_CompareVersionNumbers_Approach2.py)

#### 📝 Explanation

**Intuition**

Version numbers are strings separated by dots. Each section represents an integer.
We compare them section by section (ignoring leading zeros).
If one version has fewer parts, missing parts are considered as `0`.

**Approach**

1. Split both version strings by `"."`.
2. Iterate up to the longer length of the two arrays.
3. Convert each part to integer (`0` if index is out of range).
4. Compare numbers:
   - If `num1 < num2` → return `-1`.
   - If `num1 > num2` → return `1`.
5. If loop finishes → return `0` (both are equal).

**Complexity**

- **Time Complexity:** `O(n + m)` where `n` and `m` are number of parts in `version1` and `version2`.
- **Space Complexity:** `O(n + m)` for split arrays.

_Explanation source: [original post](https://leetcode.com/problems/compare-version-numbers/solutions/7215566/)_

```python
class Solution0165_CompareVersionNumbers_Approach2:
    def compareVersion(self, version1: str, version2: str) -> int:
        v1 = list(map(int, version1.split('.')))
        v2 = list(map(int, version2.split('.')))
        n = max(len(v1), len(v2))

        for i in range(n):
            num1 = v1[i] if i < len(v1) else 0
            num2 = v2[i] if i < len(v2) else 0
            if num1 < num2:
                return -1
            if num1 > num2:
                return 1
        return 0
```

### 🐍 Python 3: Simple Solution BEat 100% — [`Solution0165_CompareVersionNumbers_Approach3.py`](./Solution0165_CompareVersionNumbers_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/compare-version-numbers/solutions/7215477/)_

```python
class Solution0165_CompareVersionNumbers_Approach3:
    def compareVersion(self, version1: str, version2: str) -> int:
        vs1, vs2 = version1.split("."), version2.split(".")
        m, n = len(vs1), len(vs2)

        for i in range(max(m, n)):
            v1 = int(vs1[i]) if i < m else 0
            v2 = int(vs2[i]) if i < n else 0

            if v1 < v2:
                return -1

            if v1 > v2:
                return 1

        return 0
```
