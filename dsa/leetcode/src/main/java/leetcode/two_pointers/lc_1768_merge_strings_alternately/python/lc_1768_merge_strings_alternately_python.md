[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1768 — Merge Strings Alternately (Python)

## 📖 Problem Statement

You are given two strings `word1` and `word2`. Merge the strings by adding letters in alternating order, starting with `word1`. If a string is longer than the other, append the additional letters onto the end of the merged string.

Return _the merged string._

**Example 1:**
    
    

    **Input:** word1 = "abc", word2 = "pqr"

    **Output:** "apbqcr"

    **Explanation:** The merged string will be merged as so:

    word1:  a   b   c

    word2:    p   q   r

    merged: a p b q c r

    

**Example 2:**
    
    

    **Input:** word1 = "ab", word2 = "pqrs"

    **Output:** "apbqrs"

    **Explanation:** Notice that as word2 is longer, "rs" is appended to the end.

    word1:  a   b 

    word2:    p   q   r   s

    merged: a p b q   r   s

    

**Example 3:**
    
    

    **Input:** word1 = "abcd", word2 = "pq"

    **Output:** "apbqcd"

    **Explanation:** Notice that as word1 is longer, "cd" is appended to the end.

    word1:  a   b   c   d

    word2:    p   q 

    merged: a p b q c   d

    

**Constraints:**

  * `1 <= word1.length, word2.length <= 100`
  * `word1` and `word2` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1768_MergeStringsAlternately_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1768_merge_strings_alternately/Solution1768_MergeStringsAlternately_Approach1_test.py) · [`Solution1768_MergeStringsAlternately_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1768_merge_strings_alternately/Solution1768_MergeStringsAlternately_Approach2_test.py) · [`Solution1768_MergeStringsAlternately_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1768_merge_strings_alternately/Solution1768_MergeStringsAlternately_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1768_MergeStringsAlternately_Approach1.py`](./Solution1768_MergeStringsAlternately_Approach1.py)

```python
class Solution1768_MergeStringsAlternately_Approach1(object):
    def mergeAlternately(self, word1, word2):
        m = len(word1)
        n = len(word2)
        i = 0
        j = 0
        result = []

        while i < m or j < n:
            if i < m:
                result += word1[i]
                i += 1
            if j < n:
                result += word2[j]
                j += 1

        return "".join(result)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1768_MergeStringsAlternately_Approach2.py`](./Solution1768_MergeStringsAlternately_Approach2.py)

```python
class Solution1768_MergeStringsAlternately_Approach2(object):
    def mergeAlternately(self, word1, word2):
        result = []
        n = max(len(word1), len(word2))
        for i in range(n):
            if i < len(word1):
                result += word1[i]
            if i < len(word2):
                result += word2[i]

        return "".join(result)
```

### 🐍 Python 3: 【Video】Simple Solution — [`Solution1768_MergeStringsAlternately_Approach3.py`](./Solution1768_MergeStringsAlternately_Approach3.py)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 1768. Merge Strings Alternately video is available from here](https://youtu.be/itdnQKDGWIQ)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

1. Inside the class, define a method called mergeAlternately which takes two string parameters word1 and word2, and returns a string.

2. Create an empty list called merged to store the merged characters from word1 and word2.

3. Start looping to iterate over corresponding characters of word1 and word2 simultaneously.

4. For each pair of characters, append their concatenation to the merged list.

5. (in Python code) After the loop, append the remaining characters of word1 and word2 that are not covered by the loop. This is done using string slicing to get the remaining characters after the end of the shorter word.

6. Finally, use the join() method with an empty string "" as the delimiter to concatenate all the characters in the merged list into a single string.

7. Return the concatenated string as the result of the mergeAlternately method.

**Complexity**

- Python Time complexity: O(m + n)
We iterate through all characters.

- Python Space complexity: O(m + n)
We put all characters into the list.

---

**Next Question**

**[⭐️ 203. Remove Linked List Elements video is available from here](https://youtu.be/Ra0XHDTM-ts)**

_Explanation source: [original post](https://leetcode.com/problems/merge-strings-alternately/solutions/6141609/)_

```python
class Solution1768_MergeStringsAlternately_Approach3:
    def mergeAlternately(self, word1: str, word2: str) -> str:
        merged = []

        for a, b in zip(word1, word2):
            merged.append(a + b)

        merged.append(word1[len(word2):])
        merged.append(word2[len(word1):])

        return "".join(merged)
```
