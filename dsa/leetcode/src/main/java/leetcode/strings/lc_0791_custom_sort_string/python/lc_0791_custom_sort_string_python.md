[← Back to Strings](../../README.md)

# 🧩 #791 — Custom Sort String (Python)

## 📖 Problem Statement

You are given two strings `order` and `s`. All the characters of `order` are **unique** and were sorted in some custom order previously.

Permute the characters of `s` so that they match the order that `order` was sorted. More specifically, if a character `x` occurs before a character `y` in `order`, then `x` should occur before `y` in the permuted string.

Return _any permutation of_`s` _that satisfies this property_.

**Example 1:**

**Input:** order = "cba", s = "abcd" 

**Output:** "cbad" 

**Explanation:** `"a"`, `"b"`, `"c"` appear in order, so the order of `"a"`, `"b"`, `"c"` should be `"c"`, `"b"`, and `"a"`.

Since `"d"` does not appear in `order`, it can be at any position in the returned string. `"dcba"`, `"cdba"`, `"cbda"` are also valid outputs.

**Example 2:**

**Input:** order = "bcafg", s = "abcd" 

**Output:** "bcad" 

**Explanation:** The characters `"b"`, `"c"`, and `"a"` from `order` dictate the order for the characters in `s`. The character `"d"` in `s` does not appear in `order`, so its position is flexible.

Following the order of appearance in `order`, `"b"`, `"c"`, and `"a"` from `s` should be arranged as `"b"`, `"c"`, `"a"`. `"d"` can be placed at any position since it's not in order. The output `"bcad"` correctly follows this rule. Other arrangements like `"dbca"` or `"bcda"` would also be valid, as long as `"b"`, `"c"`, `"a"` maintain their order.

**Constraints:**

  * `1 <= order.length <= 26`
  * `1 <= s.length <= 200`
  * `order` and `s` consist of lowercase English letters.
  * All the characters of `order` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0791_CustomSortString_Approach1_test.py`](../../../../../../test/python/strings/lc_0791_custom_sort_string/Solution0791_CustomSortString_Approach1_test.py) · [`Solution0791_CustomSortString_Approach2_test.py`](../../../../../../test/python/strings/lc_0791_custom_sort_string/Solution0791_CustomSortString_Approach2_test.py) · [`Solution0791_CustomSortString_Approach3_test.py`](../../../../../../test/python/strings/lc_0791_custom_sort_string/Solution0791_CustomSortString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0791_CustomSortString_Approach1.py`](./Solution0791_CustomSortString_Approach1.py)

```python
class Solution0791_CustomSortString_Approach1:
    def customSortString(self, order: str, s: str) -> str:
        # Create a list from s to allow modification (strings are immutable in Python)
        result = list(s)

        # Sort using the index in order as the key
        result.sort(key=lambda c: order.index(c) if c in order else len(order))

        # Concatenate the list into a string
        return ''.join(result)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0791_CustomSortString_Approach2.py`](./Solution0791_CustomSortString_Approach2.py)

```python
class Solution0791_CustomSortString_Approach2:
    def customSortString(self, order: str, s: str) -> str:
        s_elem_freq = Counter(s)
        s_permutation = []

        for char in order:
            # Elem to be Ordered
            if char in s_elem_freq:
                s_permutation.append(char * s_elem_freq[char])
                del s_elem_freq[char]

        for unordered_elem in s_elem_freq:
            s_permutation.append(unordered_elem * s_elem_freq[unordered_elem])

        return ''.join(s_permutation)
```

### 🐍 Python 3: NeetCode Python — [`Solution0791_CustomSortString_Approach3.py`](./Solution0791_CustomSortString_Approach3.py)

```python
class Solution0791_CustomSortString_Approach3:
    def customSortString(self, order: str, s: str) -> str:
        char_count_of_s = {}
        for i in s:
            char_count_of_s[i] = char_count_of_s.get(i, 0) + 1
        
        satisfied_string = ""
        for char in order:
            if char in char_count_of_s:
                satisfied_string += char * char_count_of_s[char]
                del char_count_of_s[char]
        
        for key,val in char_count_of_s.items():
            satisfied_string += key * val

        return satisfied_string
```
