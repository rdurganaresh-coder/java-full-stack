[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #443 — String Compression (Python)

## 📖 Problem Statement

Given an array of characters `chars`, compress it using the following algorithm:

Begin with an empty string `s`. For each group of **consecutive repeating characters** in `chars`:

  * If the group's length is `1`, append the character to `s`.
  * Otherwise, append the character followed by the group's length.



The compressed string `s` **should not be returned separately** , but instead, be stored **in the input character array`chars`**. Note that group lengths that are `10` or longer will be split into multiple characters in `chars`.

After you are done **modifying the input array,** return _the new length of the array_.

You must write an algorithm that uses only constant extra space.

**Note:** The characters in the array beyond the returned length do not matter and should be ignored.

**Example 1:**
    
    
    **Input:** chars = ["a","a","b","b","c","c","c"]
    **Output:** 6
    **Explanation:** The groups are "aa", "bb", and "ccc". This compresses to "a2b2c3".
    After modifying the input array in-place, the first 6 characters of chars should be ["a","2","b","2","c","3"].
    

**Example 2:**
    
    
    **Input:** chars = ["a"]
    **Output:** 1
    **Explanation:** The only group is "a", which remains uncompressed since it is a single character.
    After modifying the input array in-place, the first character of chars should be ["a"].
    

**Example 3:**
    
    
    **Input:** chars = ["a","b","b","b","b","b","b","b","b","b","b","b","b"]
    **Output:** 4
    **Explanation:** The groups are "a" and "bbbbbbbbbbbb". This compresses to "ab12".
    After modifying the input array in-place, the first 4 characters of chars should be ["a","b","1","2"].
    

**Constraints:**

  * `1 <= chars.length <= 2000`
  * `chars[i]` is a lowercase English letter, uppercase English letter, digit, or symbol.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0443_StringCompression_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0443_string_compression/Solution0443_StringCompression_Approach1_test.py) · [`Solution0443_StringCompression_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0443_string_compression/Solution0443_StringCompression_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0443_StringCompression_Approach1.py`](./Solution0443_StringCompression_Approach1.py)

```python
class Solution0443_StringCompression_Approach1:
    def compress(self, chars: List[str]) -> int:
        i = 0
        res = 0
        while i < len(chars):
            group_length = 1
            while (i + group_length < len(chars)
                   and chars[i + group_length] == chars[i]):
                group_length += 1
            chars[res] = chars[i]
            res += 1
            if group_length > 1:
                str_repr = str(group_length)
                chars[res:res+len(str_repr)] = list(str_repr)
                res += len(str_repr)
            i += group_length
        return res
```

### 🐍 Python 2: Simple Two Pointers Approach | 0ms Beats 100% ✔️ — [`Solution0443_StringCompression_Approach2.py`](./Solution0443_StringCompression_Approach2.py)

#### 📝 Explanation

**What's the problem asking?**

Imagine you have a bunch of characters in an array, and you want to make it smaller by counting consecutive repeating characters. Instead of storing "aaabbc", you'd store `"a3b2c1"` (or just `"a3b2c"` since we skip the count for single characters).

The tricky part? You gotta do this **in-place** - meaning you can't use extra space, just modify the original array!

Using two pointers is super space-efficient while still being easy to understand!

**Two Pointers Approach**

Let's trace through an example with `["a","a","b","b","c","c","c"]`:

The final compressed length is `6`, so we return `6`.

**Visual Flow Chart**

**Test Cases & Examples**

**Test Case 1: Basic Compression**

**Input:** `["a","a","b","b","c","c","c"]`
**Expected Output:** `6` (array becomes `["a","2","b","2","c","3"]`)
**Explanation:** `"aa"` becomes `"a2"`, `"bb"` becomes `"b2"`, `"ccc"` becomes `"c3"`

**Test Case 2: No Compression Needed**

**Input:** `["a","b","c"]`
**Expected Output:** `3` (array stays `["a","b","c"]`)
**Explanation:** Each character appears only once, so no counts needed

**Test Case 3: Large Counts (10+)**

**Input:** `["a","a","a","a","a","a","a","a","a","a","a","a"]` (12 `a`'s)
**Expected Output:** `3` (array becomes `["a","1","2"]`)
**Explanation:** 12 a's become "a12", but "12" is stored as separate characters "1" and "2"

**Test Case 4: Mixed Pattern**

**Input:** `["a","b","b","b","b","b","b","b","b","b","b","b","b"]`
**Expected Output:** `4` (array becomes `["a","b","1","2"]`)
**Explanation:** Single `"a"` stays `"a"`, twelve `b`'s become `"b12"`

**Test Case 5: Single Character**

**Input:** `["a"]`
**Expected Output:** `1` (array stays `["a"]`)
**Explanation:** Only one character, no compression possible

**Key Insights & Tips**

**Why Two Pointers?**
- `i`: reads from the original array
- `index`: writes to the compressed position
- This lets us modify the array in-place without losing data

**Handling Multi-digit Counts:**
When count ≥ 10, we need to store each digit separately:
- Count 12 → store as '1', '2' (two separate characters)
- Count 123 → store as '1', '2', '3' (three characters)

**Edge Cases to Consider:**
- Single character arrays
- Arrays with no repeating characters
- Arrays with very long sequences (100+ same character)
- Empty arrays (though the problem guarantees non-empty input)

**Time & Space Complexity**

- **Time Complexity:** $$O(n)$$ - we visit each character once
- **Space Complexity:** $$O(1)$$ - we only use a few extra variables, modify array in-place

_Explanation source: [original post](https://leetcode.com/problems/string-compression/solutions/7162144/)_

```python
class Solution0443_StringCompression_Approach2:
    def compress(self, chars: list[str]) -> int:
        index = 0  # write position
        i = 0

        while i < len(chars):
            current = chars[i]
            count = 0

            # count duplicates
            while i < len(chars) and chars[i] == current:
                i += 1
                count += 1

            # write char
            chars[index] = current
            index += 1

            # write count if > 1
            if count > 1:
                for c in str(count):
                    chars[index] = c
                    index += 1

        return index
```
