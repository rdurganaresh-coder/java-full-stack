[← Back to Stacks & Queues](../../README.md)

# 🧩 #1081 — Smallest Subsequence of Distinct Characters (Python)

## 📖 Problem Statement

Given a string `s`, return _the_ _lexicographically smallest_ _subsequence_ _of_ `s` _that contains all the distinct characters of_ `s` _exactly once_.

**Example 1:**
    
    
    **Input:** s = "bcabc"
    **Output:** "abc"
    

**Example 2:**
    
    
    **Input:** s = "cbacdcbc"
    **Output:** "acdb"
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase English letters.



**Note:** This question is the same as 316: <https://leetcode.com/problems/remove-duplicate-letters/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1081_smallest_subsequence_of_distinct_characters/Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1_test.py) · [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1081_smallest_subsequence_of_distinct_characters/Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2_test.py) · [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1081_smallest_subsequence_of_distinct_characters/Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1.py`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1.py)

```python
class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1:
    def smallestSubsequence(self, s: str) -> str:
        vis = [0] * 26
        num = [0] * 26

        for ch in s:
            num[ord(ch) - ord("a")] += 1
        stk = []

        for ch in s:
            idx = ord(ch) - ord("a")
            if not vis[idx]:
                while stk and stk[-1] > ch:
                    top_idx = ord(stk[-1]) - ord("a")
                    if num[top_idx] > 0:
                        vis[top_idx] = 0
                        stk.pop()
                    else:
                        break
                vis[idx] = 1
                stk.append(ch)
            num[idx] -= 1

        return "".join(stk)
```

### 🐍 Python 2: Smallest Subsequence of Distinct Characters | Greedy | Monotonic Stack | Beats 100% — [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2.py`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2.py)

#### 📝 Explanation

**Intuition**

To construct the $lexicographically~smallest~subsequence$, we prefer smaller characters to appear as early as possible.

A $monotonic~stack$ provides an efficient way to discard previously selected characters whenever a better choice becomes available.

---

Consider the string:

$$
\begin{aligned}
s=\texttt{“bcaacdcbc”}.
\end{aligned}
$$

We $test$ the every characters as we build the $stack$.

---
**For every character we encounter, there are only a few possible cases**

**Case 1**

The stack is $empty$:

<div align=center>

</div>

There is nothing to compare against, so we simply $push$ the $current~character$.

---

**Case 2**

The current character is $lexicographically~larger$ than the $top$  element of the stack.

<div align=center>

</div>

Keeping it keeps the lexicographical order $unchanged$, so we simply $push$ it onto the stack.

> We have to mark the character $presence$ in the stack using the $seen$ hashset every time we push.

---
**Case 3**

The current character is $lexicographically~smaller$ than the $top$ element of the stack.

<div align=center>

</div>

---
**Greedy Selection**

Since we want build the $smallest~subsequence$, we have to $greedily$  ensure that the smallest character appear as early as possible.

Thus, if the larger character $(top~element)$ will $appear$ later in the string:

- We can safely $pop$ this without losing this character from the $final~subsequence$.
<div align=center>

</div>

- Then, continue $comparing$ with the $new$ top element.

---
We must $repeat$ this until either:

- the stack becomes $empty$ $\textbf{(Case 1)},$
- the $top~element$ is lexicographically smaller,  $\textbf{(Case 2)}$
- or the $top~element$ does not appear again later.

Finally, we $push$ the current character.

<div align=center>

</div>

> Everytime we check a new character, we decrement its frequency.
If the character still has $freq > 0$, then there must be the same character that will appear later.

> If case $3$ is valid, we have to delete the character in the $seen$ hashset, and $pop()$ it from the main $stack$.

---
**Case 4**

The $current~character$ is already $seen$ in the stack.

<div align=center>

**...**

</div>

Since every distinct character must appear $exactly~once$:
- We conceptually $“ignore”$ this character.

> Simply check the $seen$ hashset to determine the existence of the current character.

---

The final state of the $stack$ becomes the resulting $final~subsequence$.

<div align=center>

</div>

---

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/solutions/8406157/)_

```python
class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2:
    def smallestSubsequence(self, s: str) -> str:
        freq = Counter(s)
        seen = set()
        stack = []

        for c in s:
            freq[c] -= 1
            if c in seen: continue

            while stack and stack[-1] > c and freq[stack[-1]]:
                seen.remove(stack.pop())

            stack.append(c)
            seen.add(c)

        return "".join(stack)
```

### 🐍 Python 3: greedy + monotonic stack | video solution available — [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3.py`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1.

2.

3. so basically whenever we get a new char, we check that can we remove the top char from the stack / answer
- so conditions for that are:
- top char > new char
- top char should exist later in string
- new char should not already exist in answer
4. if the new element is already in answer, we skip that char
5. else we remove the possible top char and then push the new char in stack
5. at the end whatever left to us in the stack is our answer. we have simulated stack using string.

_Explanation source: [original post](https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/solutions/8406329/)_

```python
class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3:
    def smallestSubsequence(self, s: str) -> str:
        last = {}

        for i, ch in enumerate(s):
            last[ch] = i

        stack = []
        in_stack = set()

        for i, ch in enumerate(s):
            if ch in in_stack:
                continue

            while (stack and stack[-1] > ch and last[stack[-1]] > i):
                in_stack.remove(stack.pop())

            stack.append(ch)
            in_stack.add(ch)

        return "".join(stack)
```
