[← Back to Stacks & Queues](../../README.md)

# 🧩 #2030 — Smallest K-Length Subsequence With Occurrences of a Letter (Python)

## 📖 Problem Statement

You are given a string `s`, an integer `k`, a letter `letter`, and an integer `repetition`.

Return _the**lexicographically smallest** subsequence of_ `s` _of length_ `k` _that has the letter_ `letter` _appear**at least**_ `repetition` _times_. The test cases are generated so that the `letter` appears in `s` **at least** `repetition` times.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

A string `a` is **lexicographically smaller** than a string `b` if in the first position where `a` and `b` differ, string `a` has a letter that appears earlier in the alphabet than the corresponding letter in `b`.

**Example 1:**
    
    
    **Input:** s = "leet", k = 3, letter = "e", repetition = 1
    **Output:** "eet"
    **Explanation:** There are four subsequences of length 3 that have the letter 'e' appear at least 1 time:
    - "lee" (from "**_lee_** t")
    - "let" (from "**_le_** e _**t**_ ")
    - "let" (from "_**l**_ e _**et**_ ")
    - "eet" (from "l _**eet**_ ")
    The lexicographically smallest subsequence among them is "eet".
    

**Example 2:**

![example-2](../java/images/lc_2030_smallest_k_length_subsequence_with_occurrences_of_a_letter_img1.png)
    
    
    **Input:** s = "leetcode", k = 4, letter = "e", repetition = 2
    **Output:** "ecde"
    **Explanation:** "ecde" is the lexicographically smallest subsequence of length 4 that has the letter "e" appear at least 2 times.
    

**Example 3:**
    
    
    **Input:** s = "bb", k = 2, letter = "b", repetition = 2
    **Output:** "bb"
    **Explanation:** "bb" is the only subsequence of length 2 that has the letter "b" appear at least 2 times.
    

**Constraints:**

  * `1 <= repetition <= k <= s.length <= 5 * 10^4`
  * `s` consists of lowercase English letters.
  * `letter` is a lowercase English letter, and appears in `s` at least `repetition` times.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2030_smallest_k_length_subsequence_with_occurrences_of_a_letter/Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach1_test.py) · [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2030_smallest_k_length_subsequence_with_occurrences_of_a_letter/Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach2_test.py) · [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2030_smallest_k_length_subsequence_with_occurrences_of_a_letter/Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3_test.py)

### 🐍 Python 1: Smallest K-Length Subsequence With Occurrences of a Letter- Greedy Subsequence Optimization. — [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach1.py`](./Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/solutions/8149707/)_

```python
class Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach1:
    def smallestSubsequence(self, s: str, k: int, letter: str, repetition: int) -> str:
        counts,total = 0, 0
        n = len(s)
        for ch in s:
            if ch==letter:
                total +=1
        stack = []
        occ = 0
        for idx,ch in enumerate(s):
            if ch==letter:
                counts +=1
            while stack and stack[-1]>ch and  len(stack)+ (n-1-idx)>=k and (occ+total-counts-(stack[-1]==letter)+(ch==letter)>=repetition ): 
                occ -= stack.pop()==letter
            if ch!=letter  and len(stack)< k-max(0,(repetition-occ)):
                stack.append(ch)
            elif ch==letter and len(stack)+(total-counts)<k:
                stack.append(ch)
                occ +=1
        return ''.join(stack)
```

### 🐍 Python 2: 14 lines easy stack — [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach2.py`](./Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach2.py)

#### 📝 Explanation

**Intuition**

**Approach**

monotonic stack

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/solutions/7508447/)_

```python
class Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach2:
    def smallestSubsequence(self, s: str, k: int, letter: str, repetition: int) -> str:
        stk = []
        cnt = Counter(s)
        instk = Counter()
        n = len(s)
        for i, c in enumerate(s):
            while stk and n - i >= k - len(stk) + 1 and \
            ((stk[-1] > c and (stk[-1] != letter or (stk[-1] == letter and instk[letter] + cnt[letter] > repetition))) or \
            (stk[-1] <= c and c == letter and k - len(stk) < repetition - instk[letter])): 
                instk[stk[-1]] -= 1
                stk.pop()
            cnt[c] -= 1
            instk[c] += 1
            stk.append(c)
        return "".join(stk)[:k]
```

### 🐍 Python 3: Lexicographic Subsequence Builder with Repetition Guarantee — [`Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3.py`](./Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3.py)

#### 📝 Explanation

**Intuition**

To build the lexicographically smallest subsequence of length `k` that contains at least `repetition` instances of a given `letter`, we use a greedy stack-based approach. The idea is to remove characters from the stack (i.e., **pop**) when doing so helps us achieve a smaller lexicographic result — but only if it doesn't violate the constraints on length or required letter count.

---

**Approach**

The **pop condition** is the heart of the greedy logic. Here's the full condition from your code:

Let’s break it down:

**✅ Part 1: Lexicographic Improvement**

We want to remove characters from the stack if the current character `ch` is smaller — this helps us build a lexicographically smaller result.

**✅ Part 2: Enough Characters Left to Reach Length `k`**

We can only pop if there are enough characters left in the string (`n - i`) plus what's already in the stack to still reach the required length `k`.

**✅ Part 3: Safe to Pop a `letter`**

If the top of the stack is the required `letter`, we can only pop it if we still have enough of that letter left in the remaining string (`freq`) to meet the `repetition` quota. Otherwise, popping would make it impossible to satisfy the constraint.

**✅ Part 4: Enforce Letter Quota**

This ensures we **never pop** if doing so would leave us without enough space to insert the remaining required `letter`s. It acts as a hard constraint to preserve room for `repetition` letters in the final result.

---

**Complexity**

- **Time complexity:**
  $$O(n)$$ — Each character is pushed and popped at most once.

- **Space complexity:**
  $$O(k)$$ — Stack holds at most `k` characters.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/solutions/7297758/)_

```python
from collections import Counter

class Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter_Approach3:
    def smallestSubsequence(self, s: str, k: int, letter: str, repetition: int) -> str:
        freq = s.count(letter)
        stack = []
        n = len(s)

        for i, ch in enumerate(s):
            while stack and (stack[-1] > ch and n - i + len(stack) > k and (stack[-1] != letter or repetition < freq)) or k - len(stack) < repetition:
                if stack[-1] == letter:
                    repetition += 1
                stack.pop()

            if ch == letter:
                freq -= 1
            if len(stack) < k:
                if ch == letter:
                    repetition -= 1
                stack.append(ch)

        return "".join(stack)
```
