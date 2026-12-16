[← Back to Strings](../../README.md)

# 🧩 #2273 — Find Resultant Array After Removing Anagrams (Python)

## 📖 Problem Statement

You are given a **0-indexed** string array `words`, where `words[i]` consists of lowercase English letters.

In one operation, select any index `i` such that `0 < i < words.length` and `words[i - 1]` and `words[i]` are **anagrams** , and **delete** `words[i]` from `words`. Keep performing this operation as long as you can select an index that satisfies the conditions.

Return `words` _after performing all operations_. It can be shown that selecting the indices for each operation in **any** arbitrary order will lead to the same result.

An **Anagram** is a word or phrase formed by rearranging the letters of a different word or phrase using all the original letters exactly once. For example, `"dacb"` is an anagram of `"abdc"`.

**Example 1:**
    
    
    **Input:** words = ["abba","baba","bbaa","cd","cd"]
    **Output:** ["abba","cd"]
    **Explanation:**
    One of the ways we can obtain the resultant array is by using the following operations:
    - Since words[2] = "bbaa" and words[1] = "baba" are anagrams, we choose index 2 and delete words[2].
      Now words = ["abba","baba","cd","cd"].
    - Since words[1] = "baba" and words[0] = "abba" are anagrams, we choose index 1 and delete words[1].
      Now words = ["abba","cd","cd"].
    - Since words[2] = "cd" and words[1] = "cd" are anagrams, we choose index 2 and delete words[2].
      Now words = ["abba","cd"].
    We can no longer perform any operations, so ["abba","cd"] is the final answer.

**Example 2:**
    
    
    **Input:** words = ["a","b","c","d","e"]
    **Output:** ["a","b","c","d","e"]
    **Explanation:**
    No two adjacent strings in words are anagrams of each other, so no operations are performed.

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 10`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1_test.py`](../../../../../../test/python/strings/lc_2273_find_resultant_array_after_removing_anagrams/Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1_test.py) · [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2_test.py`](../../../../../../test/python/strings/lc_2273_find_resultant_array_after_removing_anagrams/Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2_test.py) · [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3_test.py`](../../../../../../test/python/strings/lc_2273_find_resultant_array_after_removing_anagrams/Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1.py`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1.py)

```python
class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1:
    def removeAnagrams(self, words: List[str]) -> List[str]:
        res = [words[0]]  # result array
        n = len(words)

        # determine if two words are anagrams
        def compare(word1: str, word2: str) -> bool:
            freq = [0] * 26
            for ch in word1:
                freq[ord(ch) - ord("a")] += 1
            for ch in word2:
                freq[ord(ch) - ord("a")] -= 1
            return all(x == 0 for x in freq)

        for i in range(1, n):
            if compare(words[i], words[i - 1]):
                continue
            res.append(words[i])
        return res
```

### 🐍 Python 2: Count freq+2 pointers|beats 100% — [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2.py`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done before, modify the code & submit.
Use the following fact to solve.
`s` is an  Anagram of `t` $\iff$ `freq(s)=freq(t)`
[The following film shows how to use bitmask + 2-pointer to implement a Python code; please turn on the English subtiles if necessary]

**Approach**

<!-- Describe your approach to solving the problem. -->
1. define the function `array<int, 26> freq(string& s)` to count the alphabet frequencies.
2. In `vector<string> removeAnagrams(vector<string>& words)` let `n=|words|`,  let `l=0, r=1` be the 2 pointers.
3. Initialize `vector<string> ans={words[0]}`
4. let `array<int, 26> f0=freq(words[0]))`
5. Use 1-loop as follows

6. return `ans`
7. Since Sergei & Kostiantyn Lazukin have mentioned their solutions, considering the constraints `1 <= words[i].length <= 10
words[i] consists of lowercase English letters.` each alphabet needs only 4-bits a variant using `uint128` bitmask is implemented. A variant reusing words is also presented.
8. Add an implementation using `std::is_permutation`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\sum_{s \in words}|s|)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(26)$
**Code|C++ 0ms**

**C++ using uint128 & reuse words|0ms**

**Python code**

**Code using is_permutation|0ms**

**242. Valid Anagram** is a typical one of such questions; there are a plenty many LC's question about Anagram; it is also solved in many different ways  [ref](https://leetcode.com/problems/valid-anagram/solutions/4410182/frequency-count-vs-1-line-0ms-beats-100/). The following explains how to use this fact to solve, please turn on the English subtitles

_Explanation source: [original post](https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/solutions/7270425/)_

```python
class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2:
    def removeAnagrams(self, words: List[str]) -> List[str]:
        def freq(s):
            ans=0
            for c in s:
                i=ord(c)-97
                ans+=(1<<4*i)
            return ans
        n, l=len(words), 0
        ans=[words[0]]
        f0=freq(words[0])
        for r in range(1, n):
            s=words[r]
            x=freq(s)
            if f0!=x:
                ans.append(s)
                l=r
                f0=x
        return ans
```

### 🐍 Python 3: Simple Explnation || Beats 100% || JAVA,C++,PYTHON — [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3.py`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3.py)

#### 📝 Explanation

**Intuition**

Anagrams are words that contain the same characters in different orders.
If two consecutive words are anagrams, we should remove the later one.

To efficiently compare words, we can **sort the characters** in each word — two words are anagrams if their sorted strings are identical.

---

**Approach**

1. Create an array `ana[]` where `ana[i]` is the sorted version of `words[i]`.
2. Add the first word to the result list since there’s no previous word to compare.
3. For each subsequent word:
   - Compare its sorted form `ana[i]` with the previous one `ana[i-1]`.
   - If they’re **different**, it means the words are **not anagrams**, so add the current word to the answer.
4. Return the resulting list.

---

**Complexity**

- **Time Complexity:** \(O(n \cdot m \log m)\)
  where `n` is the number of words and `m` is the average word length (sorting each word).
- **Space Complexity:** \(O(n \cdot m)\)
  for storing the sorted versions of all words.

---

**Java Code**

_Explanation source: [original post](https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/solutions/7270706/)_

```python
class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3:
    def removeAnagrams(self, words: List[str]) -> List[str]:
        ana = [''.join(sorted(w)) for w in words]
        ans = [words[0]]

        for i in range(1, len(words)):
            if ana[i] != ana[i - 1]:
                ans.append(words[i])

        return ans
```
