[← Back to Stacks & Queues](../../README.md)

# 🧩 #936 — Stamping The Sequence (Python)

## 📖 Problem Statement

You are given two strings `stamp` and `target`. Initially, there is a string `s` of length `target.length` with all `s[i] == '?'`.

In one turn, you can place `stamp` over `s` and replace every letter in the `s` with the corresponding letter from `stamp`.

  * For example, if `stamp = "abc"` and `target = "abcba"`, then `s` is `"?????"` initially. In one turn you can: 
    * place `stamp` at index `0` of `s` to obtain `"abc??"`,
    * place `stamp` at index `1` of `s` to obtain `"?abc?"`, or
    * place `stamp` at index `2` of `s` to obtain `"??abc"`.
Note that `stamp` must be fully contained in the boundaries of `s` in order to stamp (i.e., you cannot place `stamp` at index `3` of `s`).



We want to convert `s` to `target` using **at most** `10 * target.length` turns.

Return _an array of the index of the left-most letter being stamped at each turn_. If we cannot obtain `target` from `s` within `10 * target.length` turns, return an empty array.

**Example 1:**
    
    
    **Input:** stamp = "abc", target = "ababc"
    **Output:** [0,2]
    **Explanation:** Initially s = "?????".
    - Place stamp at index 0 to get "abc??".
    - Place stamp at index 2 to get "ababc".
    [1,0,2] would also be accepted as an answer, as well as some other answers.
    

**Example 2:**
    
    
    **Input:** stamp = "abca", target = "aabcaca"
    **Output:** [3,0,1]
    **Explanation:** Initially s = "???????".
    - Place stamp at index 3 to get "???abca".
    - Place stamp at index 0 to get "abcabca".
    - Place stamp at index 1 to get "aabcaca".
    

**Constraints:**

  * `1 <= stamp.length <= target.length <= 1000`
  * `stamp` and `target` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0936_StampingTheSequence_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0936_stamping_the_sequence/Solution0936_StampingTheSequence_Approach1_test.py) · [`Solution0936_StampingTheSequence_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0936_stamping_the_sequence/Solution0936_StampingTheSequence_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0936_StampingTheSequence_Approach1.py`](./Solution0936_StampingTheSequence_Approach1.py)

```python
class Solution0936_StampingTheSequence_Approach1(object):
    def movesToStamp(self, stamp, target):
        M, N = len(stamp), len(target)

        queue = collections.deque()
        done = [False] * N
        ans = []
        A = []
        for i in xrange(N - M + 1):
            # For each window [i, i+M),
            # A[i] will contain info on what needs to change
            # before we can reverse stamp at i.

            made, todo = set(), set()
            for j, c in enumerate(stamp):
                a = target[i+j]
                if a == c:
                    made.add(i+j)
                else:
                    todo.add(i+j)
            A.append((made, todo))

            # If we can reverse stamp at i immediately,
            # enqueue letters from this window.
            if not todo:
                ans.append(i)
                for j in xrange(i, i + len(stamp)):
                    if not done[j]:
                        queue.append(j)
                        done[j] = True

        # For each enqueued letter,
        while queue:
            i = queue.popleft()

            # For each window that is potentially affected,
            # j: start of window
            for j in xrange(max(0, i-M+1), min(N-M, i)+1):
                if i in A[j][1]:  # This window is affected
                    A[j][1].discard(i) # Remove it from todo list of this window
                    if not A[j][1]:  # Todo list of this window is empty
                        ans.append(j)
                        for m in A[j][0]: # For each letter to potentially enqueue,
                            if not done[m]:
                                queue.append(m)
                                done[m] = True

        return ans[::-1] if all(done) else []
```

### 🐍 Python 2: Stamping The Sequence — Greedy Reverse Simulation & String Transformation Optimization. — [`Solution0936_StampingTheSequence_Approach2.py`](./Solution0936_StampingTheSequence_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/stamping-the-sequence/solutions/7760391/)_

```python
from typing import List
from collections import deque

class Solution0936_StampingTheSequence_Approach2:
    def movesToStamp(self, stamp: str, target: str) -> List[int]:
        m, n = len(stamp), len(target)
        stamp = list(stamp)
        target = list(target)

        # Helper function to check if we can stamp at position i
        def can_stamp(i):
            for j in range(m):
                if target[i + j] != '?' and target[i + j] != stamp[j]:
                    return False
            return True

        # Helper function to apply stamp at position i
        def apply_stamp(i):
            for j in range(m):
                target[i + j] = '?'

        # Track visited positions and the stamping process
        stamped = [False] * n
        result = []
        queue = deque()

        # Initial queue fill
        for i in range(n - m + 1):
            if can_stamp(i):
                queue.append(i)
                apply_stamp(i)
                result.append(i)
                stamped[i] = True

        # Process the queue
        while queue:
            pos = queue.popleft()
            for i in range(max(0, pos - m + 1), min(n - m + 1, pos + m)):
                if can_stamp(i):
                    if not stamped[i]:
                        queue.append(i)
                        apply_stamp(i)
                        result.append(i)
                        stamped[i] = True

        # Verify that all characters in target are stamped
        if all(c == '?' for c in target):
            return result[::-1]
        else:
            return []
```
