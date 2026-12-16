[← Back to Strings](../../README.md)

# 🧩 #2788 — Split Strings by Separator (Python)

## 📖 Problem Statement

Given an array of strings `words` and a character `separator`, **split** each string in `words` by `separator`.

Return _an array of strings containing the new strings formed after the splits,**excluding empty strings**._

**Notes**

  * `separator` is used to determine where the split should occur, but it is not included as part of the resulting strings.
  * A split may result in more than two strings.
  * The resulting strings must maintain the same order as they were initially given.



**Example 1:**
    
    
    **Input:** words = ["one.two.three","four.five","six"], separator = "."
    **Output:** ["one","two","three","four","five","six"]
    **Explanation:** In this example we split as follows:
    
    "one.two.three" splits into "one", "two", "three"
    "four.five" splits into "four", "five"
    "six" splits into "six" 
    
    Hence, the resulting array is ["one","two","three","four","five","six"].

**Example 2:**
    
    
    **Input:** words = ["$easy$","$problem$"], separator = "$"
    **Output:** ["easy","problem"]
    **Explanation:** In this example we split as follows: 
    
    "$easy$" splits into "easy" (excluding empty strings)
    "$problem$" splits into "problem" (excluding empty strings)
    
    Hence, the resulting array is ["easy","problem"].
    

**Example 3:**
    
    
    **Input:** words = ["|||"], separator = "|"
    **Output:** []
    **Explanation:** In this example the resulting split of "|||" will contain only empty strings, so we return an empty array []. 

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 20`
  * characters in `words[i]` are either lowercase English letters or characters from the string `".,|$#@"` (excluding the quotes)
  * `separator` is a character from the string `".,|$#@"` (excluding the quotes)

---

## 🐍 Python Solutions

**Python tests:** [`Solution2788_SplitStringsBySeparator_test.py`](../../../../../../test/python/strings/lc_2788_split_strings_by_separator/Solution2788_SplitStringsBySeparator_test.py)

### 🐍 Python 1: 🚀 My Solution to the Problem: Split Words by Separator — [`Solution2788_SplitStringsBySeparator.py`](./Solution2788_SplitStringsBySeparator.py)

#### 📝 Explanation

**🧠 Intuition**

1. Leverage Python's Built-in Tools: Using split(separator) simplifies splitting and avoids manually scanning the string for separators.
2. Filter Empty Substrings: Removing empty strings ensures the output adheres to the problem's constraints.
3. Preserve Order: By processing each word sequentially and appending valid substrings, we maintain the input order in the output.

**🧩 Approach**

1. Iterate through the list of words: We process each word one by one.
2. Split using the separator: Use the split(separator) method to divide each word into substrings based on the separator.
3. Filter non-empty substrings: Skip any empty strings that may result from consecutive separators or leading/trailing separators.
4. Store results: Append each valid substring into the result list.

**⏱️ Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/split-strings-by-separator/solutions/6182324/)_

```python
class Solution2788_SplitStringsBySeparator:
    def splitWordsBySeparator(self, words: List[str], separator: str) -> List[str]:
        ans = []

        for word in words:
            for i in word.split(separator):
                if i:
                    ans.append(i)

        return ans
```
