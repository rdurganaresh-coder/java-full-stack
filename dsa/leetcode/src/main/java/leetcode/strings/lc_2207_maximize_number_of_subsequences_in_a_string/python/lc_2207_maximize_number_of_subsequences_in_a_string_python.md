[← Back to Strings](../../README.md)

# 🧩 #2207 — Maximize Number of Subsequences in a String (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `text` and another **0-indexed** string `pattern` of length `2`, both of which consist of only lowercase English letters.

You can add **either** `pattern[0]` **or** `pattern[1]` anywhere in `text` **exactly once**. Note that the character can be added even at the beginning or at the end of `text`.

Return _the**maximum** number of times_ `pattern` _can occur as a**subsequence** of the modified _`text`.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

**Example 1:**
    
    
    **Input:** text = "abdcdbc", pattern = "ac"
    **Output:** 4
    **Explanation:**
    If we add pattern[0] = 'a' in between text[1] and text[2], we get "ab _**a**_ dcdbc". Now, the number of times "ac" occurs as a subsequence is 4.
    Some other strings which have 4 subsequences "ac" after adding a character to text are "_**a**_ abdcdbc" and "abd _**a**_ cdbc".
    However, strings such as "abdc _**a**_ dbc", "abd _**c**_ cdbc", and "abdcdbc _**c**_ ", although obtainable, have only 3 subsequences "ac" and are thus suboptimal.
    It can be shown that it is not possible to get more than 4 subsequences "ac" by adding only one character.
    

**Example 2:**
    
    
    **Input:** text = "aabb", pattern = "ab"
    **Output:** 6
    **Explanation:**
    Some of the strings which can be obtained from text and have 6 subsequences "ab" are "_**a**_ aabb", "aa _**a**_ bb", and "aab _**b**_ b".
    

**Constraints:**

  * `1 <= text.length <= 10^5`
  * `pattern.length == 2`
  * `text` and `pattern` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2207_MaximizeNumberOfSubsequencesInAString_Approach1_test.py`](../../../../../../test/python/strings/lc_2207_maximize_number_of_subsequences_in_a_string/Solution2207_MaximizeNumberOfSubsequencesInAString_Approach1_test.py) · [`Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2_test.py`](../../../../../../test/python/strings/lc_2207_maximize_number_of_subsequences_in_a_string/Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2_test.py) · [`Solution2207_MaximizeNumberOfSubsequencesInAString_Approach3_test.py`](../../../../../../test/python/strings/lc_2207_maximize_number_of_subsequences_in_a_string/Solution2207_MaximizeNumberOfSubsequencesInAString_Approach3_test.py)

### 🐍 Python 1: python3 | greedy — [`Solution2207_MaximizeNumberOfSubsequencesInAString_Approach1.py`](./Solution2207_MaximizeNumberOfSubsequencesInAString_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/solutions/7529065/)_

```python
class Solution2207_MaximizeNumberOfSubsequencesInAString_Approach1:
    def maximumSubsequenceCount(self, text: str, pattern: str) -> int:
        res=c1=c2=0
        for c in text:
            if c==pattern[1]:
                res+=c1
                c2+=1
            if c==pattern[0]:
                c1+=1
        return max(c1,c2)+res
```

### 🐍 Python 2: Easy Python Solution — [`Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2.py`](./Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2.py)

```python
class Solution2207_MaximizeNumberOfSubsequencesInAString_Approach2:
    def maximumSubsequenceCount(self, text: str, pattern: str) -> int:
        if pattern[0] == pattern[1]:
            n = text.count(pattern[0])
            return int((n + 1) * (n) / 2)
        n = len(text)
        temp = [0] * n
        for i in range(n - 1 , -1, -1):
            if i == n - 1:
                if text[n - 1] == pattern[1]:
                    temp[n - 1] = 1
                else:
                    temp[n - 1] = 0
            elif text[i] == pattern[1]:
                temp[i] = temp[i + 1] + 1
            else:
                temp[i] = temp[i + 1]
        res = 0
        for i in range(n):
            if text[i] == pattern[0]:
                res += temp[i]
        res += max(text.count(pattern[0]), text.count(pattern[1]))
        return res
```

### 🐍 Python 3: Greedy Approach — [`Solution2207_MaximizeNumberOfSubsequencesInAString_Approach3.py`](./Solution2207_MaximizeNumberOfSubsequencesInAString_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
count the number of possibilites whenever we find the second element in parameter.
**Approach**

<!-- Describe your approach to solving the problem. -->

1st we need to find which element we have more? pattern[0] or pattern[1]. if it's pattern[0] we need to add pattern[1] at the end of text. else pattern[1] at the begining. (We can get maximum number of patterns only if we place it at the corners.)
now keep count of pattern[0] at every stage while traversing through new text. whenever we find pattern[1], add the count of pattern[0] to total count. because that would the number of times we can form pattern at that point.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/solutions/7201791/)_

```python
class Solution2207_MaximizeNumberOfSubsequencesInAString_Approach3:
    def maximumSubsequenceCount(self, text: str, pattern: str) -> int:
        left_count = 0
        right_count = 0
        for s in text:
            if s == pattern[0]:
                left_count += 1
            elif s == pattern[1]:
                right_count += 1
        if left_count > right_count:
            new_text = text + pattern[1]
        else:
            new_text = pattern[0] + text
        left_count = 0
        count = 0
        print(new_text)
        for s in new_text:
            if s == pattern[1]:

                count += left_count
                print(left_count)
            if s == pattern[0]:
                left_count += 1

        return count
```
