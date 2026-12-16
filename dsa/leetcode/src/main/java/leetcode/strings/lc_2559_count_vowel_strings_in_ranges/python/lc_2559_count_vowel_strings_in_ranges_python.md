[← Back to Strings](../../README.md)

# 🧩 #2559 — Count Vowel Strings in Ranges (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of strings `words` and a 2D array of integers `queries`.

Each query `queries[i] = [l_i, r_i]` asks us to find the number of strings present at the indices ranging from `l_i` to `r_i` (both **inclusive**) of `words` that start and end with a vowel.

Return _an array_`ans` _of size_`queries.length` _, where_`ans[i]`_is the answer to the_`i`^th _query_.

**Note** that the vowel letters are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

**Example 1:**
    
    
    **Input:** words = ["aba","bcb","ece","aa","e"], queries = [[0,2],[1,4],[1,1]]
    **Output:** [2,3,0]
    **Explanation:** The strings starting and ending with a vowel are "aba", "ece", "aa" and "e".
    The answer to the query [0,2] is 2 (strings "aba" and "ece").
    to query [1,4] is 3 (strings "ece", "aa", "e").
    to query [1,1] is 0.
    We return [2,3,0].
    

**Example 2:**
    
    
    **Input:** words = ["a","e","i"], queries = [[0,2],[0,1],[2,2]]
    **Output:** [3,2,1]
    **Explanation:** Every string satisfies the conditions, so we return [3,2,1].

**Constraints:**

  * `1 <= words.length <= 10^5`
  * `1 <= words[i].length <= 40`
  * `words[i]` consists only of lowercase English letters.
  * `sum(words[i].length) <= 3 * 10^5`
  * `1 <= queries.length <= 10^5`
  * `0 <= l_i <= r_i < words.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2559_CountVowelStringsInRanges_Approach1_test.py`](../../../../../../test/python/strings/lc_2559_count_vowel_strings_in_ranges/Solution2559_CountVowelStringsInRanges_Approach1_test.py) · [`Solution2559_CountVowelStringsInRanges_Approach2_test.py`](../../../../../../test/python/strings/lc_2559_count_vowel_strings_in_ranges/Solution2559_CountVowelStringsInRanges_Approach2_test.py) · [`Solution2559_CountVowelStringsInRanges_Approach3_test.py`](../../../../../../test/python/strings/lc_2559_count_vowel_strings_in_ranges/Solution2559_CountVowelStringsInRanges_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2559_CountVowelStringsInRanges_Approach1.py`](./Solution2559_CountVowelStringsInRanges_Approach1.py)

```python
class Solution2559_CountVowelStringsInRanges_Approach1:
    def vowelStrings(
        self, words: List[str], queries: List[List[int]]
    ) -> List[int]:
        ans = [0] * len(queries)
        vowels = {"a", "e", "i", "o", "u"}
        prefix_sum = [0] * len(words)
        tot = 0
        for i in range(len(words)):
            current_word = words[i]
            if (
                current_word[0] in vowels
                and current_word[len(current_word) - 1] in vowels
            ):
                tot += 1
            prefix_sum[i] = tot

        for i in range(len(queries)):
            current_query = queries[i]
            ans[i] = prefix_sum[current_query[1]] - (
                0 if current_query[0] == 0 else prefix_sum[current_query[0] - 1]
            )

        return ans
```

### 🐍 Python 2: Detailed Explanation Prefix Sum Solution 100%Beats  — [`Solution2559_CountVowelStringsInRanges_Approach2.py`](./Solution2559_CountVowelStringsInRanges_Approach2.py)

#### 📝 Explanation

**🌟 **Intuition**

The task is to count the number of "vowel-strings" in a list of words efficiently for multiple queries. A **vowel-string** is defined as a word that:
- Starts and ends with a vowel (like "apple" 🍎 or "avocado" 🥑).
- For example, "apple" ✅ and "banana" ❌.

To solve this, we use the **prefix sum** technique. Think of it as a **library counter** 📚 that keeps track of how many qualifying books (words) have been encountered up to a given point. This allows us to quickly answer range-based queries in constant time ⏱️.

**Hey everyone! 😊**

**I'm thinking of creating a video solution for this. Would you beinterested in watching it?**
**Please let me know your thoughts in the comments! 🙏**
**FOllOW FOR TIPS AND TRICKS - https://www.instagram.com/reel/DEUf7LBAlzoKq8qnUkRMsLlxwBba1k9UTy2X8Y0/**

---

**🛠️ **Approach**

**1. Problem Breakdown** 🔍**

- **Vowel-checking**:
  A word qualifies as a vowel-string if:
  - It starts with a vowel (a, e, i, o, u) 🍏
  - It ends with a vowel 🍇

- **Task**: For each query, count how many vowel-strings exist in a given range of the list.

**2. Use Prefix Sum for Efficient Querying** 📊**

- **Prefix sum analogy**:
  Imagine a **running tally** 🧮 where you keep adding the count of vowel-strings as you go through the list. This allows you to **answer any query** in constant time.

- **Prefix sum structure**:
  Build a `Prefix` array where `Prefix[i]` stores the total number of vowel-strings from the start up to index `i-1`. For any range `[L, R]`, the result can be calculated as:
  **Result =Prefix[R + 1] - Prefix[L]**
  This way, we avoid recalculating the counts for each query.

---

**🧩 **Steps to Solve**

**Step 1: Identify Vowel-Strings** 🔠**

1. Traverse through the list of words.
2. Check each word:
   - Does it start with a vowel? 🍏
   - Does it end with a vowel? 🍇

| **Index** | **Word**   | **Starts with a Vowel?** | **Ends with a Vowel?** | **Qualifies?** |
|-----------|------------|--------------------------|------------------------|----------------|
| 0         | "apple"    | ✅ Yes                   | ✅ Yes                 | ✅ Yes         |
| 1         | "orange"   | ✅ Yes                   | ✅ Yes                 | ✅ Yes         |
| 2         | "grape"    | ❌ No                    | ✅ Yes                 | ❌ No          |
| 3         | "banana"   | ❌ No                    | ✅ Yes                 | ❌ No          |
| 4         | "avocado"  | ✅ Yes                   | ✅ Yes                 | ✅ Yes         |

---

**Step 2: Build the Prefix Sum Array** 📊**

- Maintain a prefix sum array `Prefix[]` where `Prefix[i]` tracks the count of vowel-strings from index `0` to `i-1`.

| **Index** | **Prefix (Cumulative Count)** |
|-----------|-------------------------------|
| 0         | 0                             |
| 1         | 1                             |
| 2         | 2                             |
| 3         | 2                             |
| 4         | 2                             |
| 5         | 3                             |

Here, each index in `Prefix[]` stores how many vowel-strings exist up to that point in the list of words.

---

**Step 3: Answer Queries Using Prefix Sum** 🎯**

For each query `[L, R]`, we can quickly compute the result using the prefix sum array:
**Result= Prefix[R + 1] - {Prefix}[L]**

**Example Queries**

- **Query [0, 2]**:
  **Result =Prefix}[3] - Prefix[0] = 2 - 0 = 2**
  (Words: "apple", "orange")

- **Query [1, 3]**:
  **Result = Prefix[4] - Prefix[1] = 2 - 1 = 1**
  (Words: "orange" only)

- **Query [2, 4]**:
  **Result = Prefix[5] - Prefix[2] = 3 - 2 = 1**
  (Word: "avocado" only)

**Guys SHow Some Support On My Fist SOlution Video It Will Help**

---

**💡 **Code Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-vowel-strings-in-ranges/solutions/6215452/)_

```python
class Solution2559_CountVowelStringsInRanges_Approach2:
    def vowelStrings(self, words: List[str], queries: List[List[int]]) -> List[int]:
        n = len(words)
        Prefix = [0] * (n + 1)
        vowels = {'a', 'e', 'i', 'o', 'u'}

        for i in range(n):
            Prefix[i + 1] = Prefix[i]
            if words[i][0] in vowels and words[i][-1] in vowels:
                Prefix[i + 1] += 1

        ANS = []
        for query in queries:
            ANS.append(Prefix[query[1] + 1] - Prefix[query[0]])

        return ANS
```

### 🐍 Python 3: Prefix Sum+ Bit Mask||Beats 100% — [`Solution2559_CountVowelStringsInRanges_Approach3.py`](./Solution2559_CountVowelStringsInRanges_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Vowel question. It's done by Prefix sum with Bit Mask.
Bit Manipulation? How?
Just consider `isVowel=1+(1<<('e'-'a'))+(1<<('i'-'a'))+(1<<('o'-'a'))+(1<<('u'-'a'))`

C++ Python & C codes are made.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Let `isVowel=1+(1<<('e'-'a'))+(1<<('i'-'a'))+(1<<('o'-'a'))+(1<<('u'-'a'))`. In fact `isVowel=0x104111`
2. Initialize the array ` cnt(n+1, 0)`, the prefix sum of 1-indexed array
3. Use a loop to proceed

4. Initialize the array `ans` with `0` of size `qz`
5. Use a loop to assign `ans[i]=cnt[q[1]+1]-cnt[q[0]]` for `q` in `queries`
6. Python solution is made
7. A slight variant for C++ 1st code is done by using bitset, to make the code cleaner.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+qz)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra: $O(n)$
**Code prefix sum + Bit mask||C++/C 0ms beat 100%**

**C++ a slight variant using bitset|| 0ms beats 100%**

**Other Vowel questions.**

[3227. Vowels Game in a String](https://leetcode.com/problems/vowels-game-in-a-string/solutions/5510275/c-1-liner-any-of-bitmask-32ms-beats-100/)<-- 1 line C++

[2785. Sort Vowels in a String](https://leetcode.com/problems/sort-vowels-in-a-string/solutions/4281015/c-o-n-count-freq-bitmask-check-vowels-15ms-beats-100/)<-- More diiferent approaches including bitmask, std::string::find etc

[1220. Count Vowels Permutation](https://leetcode.com/problems/count-vowels-permutation/solutions/4216172/c-c-2d-dp-recursion-iterative-dp-with-sc-o-1-vs-matrix-exp-beats-100/)<--- Hard question

[Please turn on English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/count-vowel-strings-in-ranges/solutions/6215474/)_

```python
class Solution2559_CountVowelStringsInRanges_Approach3:
    def vowelStrings(self, words: List[str], queries: List[List[int]]) -> List[int]:
        isVowel=1+(1<<(ord('e')-ord('a')))+(1<<(ord('i')-ord('a')))+(1<<(ord('o')-ord('a')))+(1<<(ord('u')-ord('a')))
        n, qz=len(words), len(queries)
        cnt=[0]*(n+1)
        for i, w in enumerate(words):
            cnt[i+1]=cnt[i]+(((1<<(ord(w[0])-ord('a')))& isVowel)!=0 and ((1<<(ord(w[-1])-ord('a')))& isVowel)!=0)
        ans=[0]*qz
        for i, (q0, q1) in enumerate(queries):
            ans[i]=cnt[q1+1]-cnt[q0]
        return ans
```
