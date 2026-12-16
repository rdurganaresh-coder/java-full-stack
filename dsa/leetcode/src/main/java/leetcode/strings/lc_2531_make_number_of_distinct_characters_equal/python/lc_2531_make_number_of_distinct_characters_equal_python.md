[← Back to Strings](../../README.md)

# 🧩 #2531 — Make Number of Distinct Characters Equal (Python)

## 📖 Problem Statement

You are given two **0-indexed** strings `word1` and `word2`.

A **move** consists of choosing two indices `i` and `j` such that `0 <= i < word1.length` and `0 <= j < word2.length` and swapping `word1[i]` with `word2[j]`.

Return `true` _if it is possible to get the number of distinct characters in_ `word1` _and_ `word2` _to be equal with**exactly one** move. _Return `false` _otherwise_.

**Example 1:**
    
    
    **Input:** word1 = "ac", word2 = "b"
    **Output:** false
    **Explanation:** Any pair of swaps would yield two distinct characters in the first string, and one in the second string.
    

**Example 2:**
    
    
    **Input:** word1 = "abcc", word2 = "aab"
    **Output:** true
    **Explanation:** We swap index 2 of the first string with index 0 of the second string. The resulting strings are word1 = "abac" and word2 = "cab", which both have 3 distinct characters.
    

**Example 3:**
    
    
    **Input:** word1 = "abcde", word2 = "fghij"
    **Output:** true
    **Explanation:** Both resulting strings will have 5 distinct characters, regardless of which indices we swap.
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 10^5`
  * `word1` and `word2` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2531_MakeNumberOfDistinctCharactersEqual_test.py`](../../../../../../test/python/strings/lc_2531_make_number_of_distinct_characters_equal/Solution2531_MakeNumberOfDistinctCharactersEqual_test.py)

### 🐍 Python 1: simple soln — [`Solution2531_MakeNumberOfDistinctCharactersEqual.py`](./Solution2531_MakeNumberOfDistinctCharactersEqual.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
 O(N + M) ≈ O(max(N, M))

- Space complexity:
o(1)

_Explanation source: [original post](https://leetcode.com/problems/make-number-of-distinct-characters-equal/solutions/6378464/)_

```python
class Solution2531_MakeNumberOfDistinctCharactersEqual:
    def isItPossible(self, word1: str, word2: str) -> bool:
        c1,c2=Counter(word1),Counter(word2)
        num1,num2=len(c1),len(c2)
        for k1,v1 in c1.items():
            for k2,v2 in c2.items():
                cur1,cur2 =num1,num2
                if v1==1 and k1!=k2:
                    cur1-=1
                if v2 == 1 and k1 !=k2:
                    cur2-=1
                if k1 not in c2:
                    cur2+=1
                if k2 not in c1:
                    cur1 +=1
                if cur1 ==cur2:
                    return True
        return False
```
