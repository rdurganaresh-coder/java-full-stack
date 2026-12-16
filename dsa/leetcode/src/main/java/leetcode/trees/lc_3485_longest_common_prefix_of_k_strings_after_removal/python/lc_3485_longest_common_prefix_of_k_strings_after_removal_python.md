[← Back to Trees & Tries](../../README.md)

# 🧩 #3485 — Longest Common Prefix of K Strings After Removal (Python)

## 📖 Problem Statement

You are given an array of strings `words` and an integer `k`.

For each index `i` in the range `[0, words.length - 1]`, find the **length** of the **longest common prefix** among any `k` strings (selected at **distinct indices**) from the remaining array after removing the `i^th` element.

Return an array `answer`, where `answer[i]` is the answer for `i^th` element. If removing the `i^th` element leaves the array with fewer than `k` strings, `answer[i]` is 0.

**Example 1:**

**Input:** words = ["jump","run","run","jump","run"], k = 2

**Output:** [3,4,4,3,4]

**Explanation:**

  * Removing index 0 (`"jump"`): 
    * `words` becomes: `["run", "run", "jump", "run"]`. `"run"` occurs 3 times. Choosing any two gives the longest common prefix `"run"` (length 3).
  * Removing index 1 (`"run"`): 
    * `words` becomes: `["jump", "run", "jump", "run"]`. `"jump"` occurs twice. Choosing these two gives the longest common prefix `"jump"` (length 4).
  * Removing index 2 (`"run"`): 
    * `words` becomes: `["jump", "run", "jump", "run"]`. `"jump"` occurs twice. Choosing these two gives the longest common prefix `"jump"` (length 4).
  * Removing index 3 (`"jump"`): 
    * `words` becomes: `["jump", "run", "run", "run"]`. `"run"` occurs 3 times. Choosing any two gives the longest common prefix `"run"` (length 3).
  * Removing index 4 ("run"): 
    * `words` becomes: `["jump", "run", "run", "jump"]`. `"jump"` occurs twice. Choosing these two gives the longest common prefix `"jump"` (length 4).



**Example 2:**

**Input:** words = ["dog","racer","car"], k = 2

**Output:** [0,0,0]

**Explanation:**

  * Removing any index results in an answer of 0.



**Constraints:**

  * `1 <= k <= words.length <= 10^5`
  * `1 <= words[i].length <= 10^4`
  * `words[i]` consists of lowercase English letters.
  * The sum of `words[i].length` is smaller than or equal `10^5`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1_test.py`](../../../../../../test/python/trees/lc_3485_longest_common_prefix_of_k_strings_after_removal/Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1_test.py) · [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2_test.py`](../../../../../../test/python/trees/lc_3485_longest_common_prefix_of_k_strings_after_removal/Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2_test.py) · [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3_test.py`](../../../../../../test/python/trees/lc_3485_longest_common_prefix_of_k_strings_after_removal/Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3_test.py)

### 🐍 Python 1: Precomputations + BS — [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1.py`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1.py)

#### 📝 Explanation

> This problem is similar to **[leetcode 2458](https://leetcode.com/problems/height-of-binary-tree-after-subtree-removal-queries/description/).**

In the problem statement we are given an array of strings `words` and an integer `k`, for each index `i`, we have to remove the word at that index and determine the maximum length `L` such that there exists a prefix of length `L` common to some group of exactly `k` strings chosen from the remaining words. If there are fewer than `k` words left after the removal, the answer for that index is 0.

**Intution**

We need to determine, for each removal, the longest prefix that still appears in at least **k** strings. Two key observations led us to our solution:

1. **Precomputation of Prefix Frequencies:**
   Notice that if we count how often each prefix occurs across all words, we can immediately know, for each prefix length **L**, how many words share that prefix. This gives us a complete global picture in one pass, and it’s efficient because the total length of all words is bounded as stated in constraints (<= 1e5).

2. **Monotonicity and Binary Search:**
   The next observation was that the property of having a prefix common to at least **k** strings is monotonic. In other words, if a prefix of length **L** is common among **k** words, then every shorter prefix (length < **L**) is automatically common among those words. Conversely, if a longer prefix fails the condition, then any even longer prefix will also fail. This “yes/no” condition over prefix lengths indicates we can use binary search to quickly find the maximum **L** that still meets the requirement.

Additionally, when a word is removed, only its own prefixes see a change in frequency. By tracking both the maximum and the second maximum frequency for each prefix length, we can adjust the count efficiently. If the removed word affects the maximum frequency, we compare it with the second maximum to determine the new effective frequency.

Putting these ideas together:
- **Precomputation** gives us the global frequency for every prefix.
- **Binary search** to find the longest prefix length that meets the condition after a removal.

**Approach**

Our solution builds upon the intuition above and involves two main steps:

1. **Precomputation:**
   - For every word, compute all its prefixes and store their frequencies.
   - For each prefix length **L**, determine:
     - `maximum_frequency[L]` and its corresponding `maximum_prefix[L]`
     - `second_maximum[L]` (the second highest frequency)

2. **Processing Removals Using Binary Search:**
   - When removing a word `w`, only the prefixes in `w` are affected (their frequencies drop by one).
   - For each prefix length **L**, compute the **effective frequency** as follows:
     - **Case 1:** If `w`'s prefix of length **L** is **not** equal to `maximum_prefix[L]`, then:

           effective_frequency(L) = maximum_frequency[L]

     - **Case 2:** If `w`'s prefix of length **L** **is** equal to `maximum_prefix[L]`, then:

           effective_frequency(L) = max(maximum_frequency[L] - 1, second_maximum[L])

   - Since the condition `effective_frequency(L) ≥ k` is monotonic (if it holds for a given **L**, it holds for all shorter lengths), binary search can be used over **L** (from 1 to the maximum word length) to quickly find the longest prefix that satisfies the condition after each removal.

**Complexity**

- Time Complexity: $$O(w * log(w) + n * s * log(s))$$
- Space Complexity: $$O(w*s)$$
- where: `w --> ∑|word lengths|, n --> size of input array, s --> max length of all the words in the input`

**Note**

- You might wonder why I didn't use standard BS template --> `while(lo <= hi){...}`
- There is a catch in monotonicity here, which causes the standard BS template to give wrong answer. See the binary search implementation in this [submission](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/submissions/1574637837) for which I got a WA during contest.
- Given the input:

    - **Output:** `[0,0,0,0,0,0,0]`
    - **Expected:** `[0,1,1,1,0,1,0]`

-  Let's understand for `i = 1` (`"adc"`)
    1. Initially, `lo = 0` and `hi = 5` (`maxLen`).
    2. First, `mid = (0 + 5) / 2 = 2`.
        - The most frequent prefix of length `2` is `"cb"` with `freq = 2`, which is **less than** `k = 3`.
        - This causes the search space to **narrow incorrectly**: `hi = mid - 1 = 1`.
    3. Now, `mid = (0 + 1) / 2 = 0`.
        - For which ofc there are zero strings hence after this, our loop terminates ignoring `k = 1` which could have yield `1` as answer for three words: `"ccd"`, `"cbfae"`, and `"cbbc"`.

- Hence I Modified the binary search to ensure **no valid shorter prefix is skipped**. So after `mid = 2` fails we update `hi to 2` thus getting next `mid = 1`.
---
- For C++ language:
    - Replacing `map` with `unordered_map` nearly **doubled the efficiency**, reducing execution time from **2 seconds to 1 second**.
    - Using a [Trie](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6539764/trie-solution-in-java-c-python) gave an average runtime of **0.8 seconds**.
    - [Rolling hash](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/submissions/1575419556/) gave an average runtime of **0.2 seconds**.
    - The most efficient approach was [sorting combined with pairwise checking](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6539693/sort-pairwise-prefix-length-very-simple-solution-no-tries-or-bs-needed), which resulted in **fastest runtime of 0.1 seconds** and it also has the best complexity among all 3 approaches.
---
- This approach successfully passed in **low-level languages** like **C++, Rust, and Go**.
- It also passed in **Python3**, likely because Python’s underlying implementation is optimized in **C**.

- However, the **equivalent Java implementation of my AC C++ solution resulted in TLE**, so had to implement **rolling hash** to optimize it.
- Other languages, including **JavaScript, TypeScript, and C#**, also resulted in **TLE**. You can either implement **rolling hash** to align with my intuition or explore alternative approaches.

_Explanation source: [original post](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6539692/)_

```python
class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach1:
    def longestCommonPrefix(self, words: List[str], k: int) -> List[int]:
        n = len(words)
        ans = [0] * n
        mxLen = 0
        mp = {}
        for word in words:
            mxLen = max(mxLen, len(word))
            pref = ""
            for ch in word:
                pref += ch
                mp[pref] = mp.get(pref, 0) + 1
        mxFreqStr = ["" for _ in range(mxLen + 1)]
        mxFreq = [0] * (mxLen + 1)
        secMx = [0] * (mxLen + 1)
        for s, freq in mp.items():
            l = len(s)
            if freq > mxFreq[l]:
                secMx[l] = mxFreq[l]
                mxFreq[l] = freq
                mxFreqStr[l] = s
            elif freq > secMx[l]:
                secMx[l] = freq
        for i, word in enumerate(words):
            lo, hi = 0, mxLen + 1
            while lo + 1 < hi:
                mid = (lo + hi) // 2
                if mid <= len(word) and word[:mid] == mxFreqStr[mid]:
                    freq = max(mxFreq[mid] - 1, secMx[mid])
                else:
                    freq = mxFreq[mid]
                if freq < k:
                    hi = mid
                else:
                    lo = mid
            ans[i] = lo
        return ans
```

### 🐍 Python 2: Trie Solution in Java/C++/Python — [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2.py`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
prefix -> trie
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Trie Structure & Insertion
Each Trie node stores:
    - An array of 26 child nodes (one for each lowercase letter).
    - A count of words sharing the prefix at that node.
    - The longest prefix length appearing in at least k words in its subtree.

    Insert all words into the Trie while updating counts.

3. Processing Each Word Individually
For each word at index i:
    - delete the current word then find best prefix then reinsert the word

    This gives the longest common prefix after removing each word.

2. Computing the Best Prefix
After insertion, compute the best prefix length bottom-up:
    - If a node’s count is at least k, consider its depth as a candidate.
    - Compare with best prefix lengths of its children.
    - The maximum value becomes the node’s best prefix.

    The roots value gives the longest common prefix among k words.

4. Bottom-Up Update in the Trie
The updateTrie method:
    - Traverses the word, tracking the path and depths.
    - Updates counts along the path.
    - Propagates updates bottom-up, setting the best prefix as the max among candidates.

    This ensures prefix values stay correct dynamically.
**Complexity**

**n is size of arr of words and m is size of each word**
- Time complexity:O(n*m)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n*m)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6539764/)_

```python
class TrieNode:
    def __init__(self):
        self.children = [None] * 26
        self.count = 0
        self.bestPrefixLength = -1
        self.isEndOfWord = False

class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2:
    def longestCommonPrefix(self, words: List[str], k: int) -> List[int]:
        totalWords = len(words)
        result = [0] * totalWords
        if totalWords - 1 < k:
            return result
        self.root = TrieNode()
        for word in words:
            #insert the word with increasing the count by 1 (prefix count)
            self.updateTrie(word, 1, k)
        for i in range(totalWords):
            #temp deletion of the word with count decreased by 1
            self.updateTrie(words[i], -1, k)
            result[i] = self.root.bestPrefixLength
            #re-insertion of the word
            self.updateTrie(words[i], 1, k)
        return result

    def updateTrie(self, word: str, delta: int, k: int) -> None:
        wordLength = len(word)
        #used to store the path used during trie travesal to update the count and use the count
        nodePath = [None] * (wordLength + 1)
        depths = [0] * (wordLength + 1)
        nodePath[0] = self.root
        depths[0] = 0
        #trie insertion
        for i in range(wordLength):
            letterIndex = ord(word[i]) - ord('a')
            if nodePath[i].children[letterIndex] is None:
                nodePath[i].children[letterIndex] = TrieNode()
            nodePath[i + 1] = nodePath[i].children[letterIndex]
            depths[i + 1] = depths[i] + 1
        #increase the count of each prefix 
        for node in nodePath:
            node.count += delta
        #find the best prefix
        for i in range(wordLength, -1, -1):
            currentNode = nodePath[i]
            candidate = depths[i] if currentNode.count >= k else -1
            for childNode in currentNode.children:
                if childNode is not None:
                    candidate = max(candidate, childNode.bestPrefixLength)
            currentNode.bestPrefixLength = candidate
```

### 🐍 Python 3: Trie solution, with caching — [`Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3.py`](./Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Since this problem is related to finding common prefixes, the obvious intution is to use tries.

**First Approach**

My first approach(which is very similar to final approach) was to use a trie having couple of attributes:
    1. A child array having 26 elements for each character.
    2. Count of number of strings having the prefix upto that node on trie.).

Apart from the usual insert and remove functions, I also defined a countK function in the Trie class to calculate the largest common prefix out of any k strings inserted in the Trie.

In this initial approach the insert, remove and countK functions are pretty straight-forward. In the countK function we go to each child recursively as long as we get it's count >= k. and return the max depth reached in the process.

My longestCommonPrefix function looks like this,

    for word in words:
            trie.insert(word)

    ans = []

    for word in words:
        trie.remove(word)
        ans.append(trie.countK(k))
        trie.insert(word)

The countK function, having time complexity of O(sum(len(word))) is repeatedly called for each word, making total time complexity of O(len(words) * sum(len(word))) This makes the implementation slow enough to not pass all test cases.

**Optimization with a slight change**

Since we are calling the countK function in trie again and again, I thought of using another variable in trie class (k_ans) to store the k common prefix answer for the trie. This k_ans variable is used as cache in the final solution, in the final solution it looks like this:

In every insert/remove operation, the k_val of a Trie node will only be affected if that node is part of insert/remove path of the inserted/removed string. Hence in insert/remove functions we need to invalidate the k_val attribute as it might get outdated. As seen below we are setting, k_ans = None for every trie node we encounter in the insert path.

After this optimization, the time timecomplexity of countK function is still O(sum(lenght(word))) in the worst case. But once it runs for the first time then all the k_val values for all trie nodes will be populated.

In the subsequent insert/removal operations, only the trie nodes that are part of the inserted/removed string's path will get effected. hence all the further operations will take O(len(current word)) time. This means that all countK function calls, combined will now take O(2*sum(len(word))). which is good enough to pass all testcases.

_Explanation source: [original post](https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/solutions/6540105/)_

```python
class Trie:
    def __init__(self, count):
        self.child = [None]*26
        self.count = count
        self.k_ans = None
    def insert(self, input, start=0):
        self.k_ans = None
        if start == len(input):
            return
        index = ord(input[start]) - ord('a')
        if not self.child[index]:
            self.child[index] = Trie(0)
        self.child[index].count += 1
        self.child[index].insert(input, start+1)
    def remove(self, input, start=0):
        self.k_ans = None
        if start == len(input):
            return
        index = ord(input[start]) - ord('a')
        if not self.child[index]:
            return
        if self.child[index].count == 1:
            self.child[index] = None
            return
        self.child[index].count -= 1
        self.child[index].remove(input, start+1)
    def countK(self, k):
        if self.k_ans:
            return self.k_ans
        ans = 0
        for i in range(26):
            if not self.child[i]:
                continue
            if self.child[i].count >= k:
                ans = max(ans, 1+self.child[i].countK(k))
        self.k_ans = ans
        return ans

class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3:
    def longestCommonPrefix(self, words: List[str], k: int) -> List[int]:
        trie = Trie(0)

        for word in words:
            trie.insert(word)

        ans = []

        for word in words:
            trie.remove(word)
            ans.append(trie.countK(k))
            trie.insert(word)

        return ans
```
