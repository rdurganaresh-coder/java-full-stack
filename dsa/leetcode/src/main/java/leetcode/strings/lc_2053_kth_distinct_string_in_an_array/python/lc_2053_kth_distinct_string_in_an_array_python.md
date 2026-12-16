[← Back to Strings](../../README.md)

# 🧩 #2053 — Kth Distinct String in an Array (Python)

## 📖 Problem Statement

A **distinct string** is a string that is present only **once** in an array.

Given an array of strings `arr`, and an integer `k`, return _the_`k^th` _**distinct string** present in _`arr`. If there are **fewer** than `k` distinct strings, return _an**empty string**_`""`.

Note that the strings are considered in the **order in which they appear** in the array.

**Example 1:**
    
    
    **Input:** arr = ["d","b","c","b","c","a"], k = 2
    **Output:** "a"
    **Explanation:**
    The only distinct strings in arr are "d" and "a".
    "d" appears 1^st, so it is the 1^st distinct string.
    "a" appears 2^nd, so it is the 2^nd distinct string.
    Since k == 2, "a" is returned. 
    

**Example 2:**
    
    
    **Input:** arr = ["aaa","aa","a"], k = 1
    **Output:** "aaa"
    **Explanation:**
    All strings in arr are distinct, so the 1^st string "aaa" is returned.
    

**Example 3:**
    
    
    **Input:** arr = ["a","b","a"], k = 3
    **Output:** ""
    **Explanation:**
    The only distinct string is "b". Since there are fewer than 3 distinct strings, we return an empty string "".
    

**Constraints:**

  * `1 <= k <= arr.length <= 1000`
  * `1 <= arr[i].length <= 5`
  * `arr[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2053_KthDistinctStringInAnArray_Approach1_test.py`](../../../../../../test/python/strings/lc_2053_kth_distinct_string_in_an_array/Solution2053_KthDistinctStringInAnArray_Approach1_test.py) · [`Solution2053_KthDistinctStringInAnArray_Approach2_test.py`](../../../../../../test/python/strings/lc_2053_kth_distinct_string_in_an_array/Solution2053_KthDistinctStringInAnArray_Approach2_test.py) · [`Solution2053_KthDistinctStringInAnArray_Approach3_test.py`](../../../../../../test/python/strings/lc_2053_kth_distinct_string_in_an_array/Solution2053_KthDistinctStringInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2053_KthDistinctStringInAnArray_Approach1.py`](./Solution2053_KthDistinctStringInAnArray_Approach1.py)

```python
class Solution2053_KthDistinctStringInAnArray_Approach1:
    def kthDistinct(self, arr: List[str], k: int) -> str:
        n = len(arr)
        distinct_strings = []

        # Iterate through each string in the array
        for i in range(n):
            current_string = arr[i]
            is_distinct = True

            # Check if the current string is distinct
            for j in range(n):
                if j == i:
                    continue  # Skip comparing with itself
                if arr[j] == current_string:
                    is_distinct = False
                    break

            # If the string is distinct, add it to the list
            if is_distinct:
                distinct_strings.append(current_string)

        # Check if there are enough distinct strings
        if len(distinct_strings) < k:
            return ""

        return distinct_strings[k - 1]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2053_KthDistinctStringInAnArray_Approach2.py`](./Solution2053_KthDistinctStringInAnArray_Approach2.py)

```python
class Solution2053_KthDistinctStringInAnArray_Approach2:
    def kthDistinct(self, arr, k):
        distinct_strings = set()
        duplicate_strings = set()

        # First pass: Identify distinct and duplicate strings
        for s in arr:
            # If the string is already in duplicate_strings, skip further processing
            if s in duplicate_strings:
                continue
            # If the string is in distinct_strings, it means we have seen it before,
            # so move it to duplicate_strings
            if s in distinct_strings:
                distinct_strings.remove(s)
                duplicate_strings.add(s)
            else:
                distinct_strings.add(s)

        # Second pass: Find the k-th distinct string
        for s in arr:
            if s not in duplicate_strings:
                # Decrement k for each distinct string encountered
                k -= 1
            # When k reaches 0, we have found the k-th distinct string
            if k == 0:
                return s

        return ""
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2053_KthDistinctStringInAnArray_Approach3.py`](./Solution2053_KthDistinctStringInAnArray_Approach3.py)

```python
class Solution2053_KthDistinctStringInAnArray_Approach3:
    def kthDistinct(self, arr: List[str], k: int) -> str:
        frequency_map = {}

        # First pass: Populate the frequency map
        for s in arr:
            frequency_map[s] = frequency_map.get(s, 0) + 1

        # Second pass: Find the k-th distinct string
        for s in arr:
            # Check if the current string is distinct
            if frequency_map[s] == 1:
                k -= 1
            # When k reaches 0, we have found the k-th distinct string
            if k == 0:
                return s

        return ""
```
