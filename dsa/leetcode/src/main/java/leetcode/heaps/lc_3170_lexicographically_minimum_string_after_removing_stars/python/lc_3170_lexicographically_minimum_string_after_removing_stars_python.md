[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3170 — Lexicographically Minimum String After Removing Stars (Python)

## 📖 Problem Statement

You are given a string `s`. It may contain any number of `'*'` characters. Your task is to remove all `'*'` characters.

While there is a `'*'`, do the following operation:

  * Delete the leftmost `'*'` and the **smallest** non-`'*'` character to its _left_. If there are several smallest characters, you can delete any of them.



Return the lexicographically smallest resulting string after removing all `'*'` characters.

**Example 1:**

**Input:** s = "aaba*"

**Output:** "aab"

**Explanation:**

We should delete one of the `'a'` characters with `'*'`. If we choose `s[3]`, `s` becomes the lexicographically smallest.

**Example 2:**

**Input:** s = "abc"

**Output:** "abc"

**Explanation:**

There is no `'*'` in the string.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters and `'*'`.
  * The input is generated such that it is possible to delete all `'*'` characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1_test.py`](../../../../../../test/python/heaps/lc_3170_lexicographically_minimum_string_after_removing_stars/Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1_test.py) · [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2_test.py`](../../../../../../test/python/heaps/lc_3170_lexicographically_minimum_string_after_removing_stars/Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2_test.py) · [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3_test.py`](../../../../../../test/python/heaps/lc_3170_lexicographically_minimum_string_after_removing_stars/Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1.py`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1.py)

```python
class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1:
    def clearStars(self, s: str) -> str:
        cnt = [[] for _ in range(26)]
        arr = list(s)
        for i, c in enumerate(arr):
            if c != "*":
                cnt[ord(c) - ord("a")].append(i)
            else:
                for j in range(26):
                    if cnt[j]:
                        arr[cnt[j].pop()] = "*"
                        break
        return "".join(c for c in arr if c != "*")
```

### 🐍 Python 2: CPP / JAVA / PYTHON ||🫅GREEDY ||👍100% beats ||😊easy to understand — [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2.py`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2.py)

#### 📝 Explanation

**🫅FOR CPP🫅**

**Intuition**

To handle the stars (`*`) in the string, we need to remove the **lexicographically smallest character** that appears **before** each star.
Our goal is to efficiently track the characters and their positions, and be able to find and remove the smallest character every time we encounter a `*`.

---
**Approach**

We use a **min-heap (priority queue)** to always access the lexicographically smallest character seen so far.
We also maintain a **hash map** from characters to a list of their positions in the original string to track the most recent indices of each character.

Additionally, we use a **boolean vector** to track whether a character should be included in the final result.

**Step-by-step**

1. Traverse the string from left to right.
2. If the current character is `*`:
   - Use the priority queue to get the **smallest character** added before.
   - Get the **last recorded index** of that character from the map.
   - Mark both the `*` and that character as **invalid** using the boolean vector.
3. If the character is not a `*`:
   - Push it into the priority queue.
   - Save its index in the map for future lookup.
4. After processing the entire string:
   - Construct the final result by **appending characters not marked invalid**.
---
**Complexity**

- **Time complexity**:
  $$O(n \log n)$$
  - Inserting and removing from the priority queue takes $$O(\log n)$$ per operation.
  - We traverse the string once — $$O(n)$$.

- **Space complexity**:
  $$O(n)$$
  - For the priority queue, map, and boolean array.
---
**🫅FOR JAVA🫅**

**Intuition**

To handle the stars (`*`) in the string, we need to remove the **lexicographically smallest character** that appears **before** each star.
We need a way to efficiently find and remove the smallest character at any point before a `*`.

---
**Approach**

We use a **min-heap (priority queue)** to always get the lexicographically smallest character seen so far.
We also use a **map** from characters to a list of their indices to track positions of characters.

A **boolean array** helps mark the characters that should be removed due to the `*` operations.

**Step-by-step**

1. Traverse the string from left to right.
2. If the current character is `*`:
   - Use the priority queue to get the **smallest character** inserted before.
   - Fetch the last recorded index of that character from the map.
   - Mark both the current star and that character as **removed** using the boolean array.
3. If it's a regular character:
   - Add it to the priority queue and map its index.
4. After processing the entire string, rebuild the result by appending only the characters not marked as removed.

---
**Complexity**

- **Time complexity**:
  $$O(n \log n)$$
  - Each priority queue operation is $$O(\log n)$$.
  - Linear pass over the string is $$O(n)$$.

- **Space complexity**:
  $$O(n)$$
  - For priority queue, map of character positions, and boolean array.

---
**🫅FOR PYTHON🫅**

**Intuition**

We need to remove the **lexicographically smallest character before each `*`** in the string.
To solve this efficiently:
- We need a way to **track and retrieve the smallest character** so far.
- We also need to **track its position** to remove it from the final result.

---
**Approach**

We use the following data structures:
- A **min-heap (`pq`)** to always access the smallest character.
- A **dictionary of deques (`m`)** to map each character to a list of its indices (to know where to remove it).
- A **boolean list (`keep`)** to track which characters to keep in the final string.

**Steps**

1. Iterate over the string:
   - If the current character is `*`:
     - Pop the smallest character from the heap.
     - Remove its last occurrence from the dictionary and mark both the current `*` and that character as removed in the `keep` list.
   - If it's not `*`:
     - Add the character to the min-heap.
     - Add its index to the corresponding deque in the map.
2. Build the final string using characters marked `True` in the `keep` list.

---
**Complexity**

- **Time complexity**:
  $$O(n \log n)$$
  - Each `heapq` operation is $$O(\log n)$$.
  - Looping over the string and building the result is $$O(n)$$.

- **Space complexity**:
  $$O(n)$$
  - For the heap, dictionary of indices, and the `keep` list.

---

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/solutions/6818352/)_

```python
import heapq
from collections import defaultdict, deque

class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2(object):
    def clearStars(self, s):
        n = len(s)
        pq = []  # Min-heap to store characters
        m = defaultdict(deque)  # Map character -> deque of indices
        keep = [True] * n  # Marks whether to keep character at index

        for i in range(n):
            if s[i] == '*':
                smallest = heapq.heappop(pq)  # Get smallest character
                idx = m[smallest].pop()      # Remove last occurrence index
                keep[i] = False              # Mark '*' for removal
                keep[idx] = False            # Mark smallest char for removal
            else:
                heapq.heappush(pq, s[i])
                m[s[i]].append(i)

        # Build result from characters not marked for removal
        return ''.join(s[i] for i in range(n) if keep[i])
```

### 🐍 Python 3: 🔥BEATS 💯%🎯 | WITHOUT HEAP  |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3.py`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3.py)

#### 📝 Explanation

----
---
---

**🌟 Problem Summary**

Given a string `s` containing lowercase letters and `'*'` characters, for each `'*'`, you must remove the **smallest character (lexicographically)** that was added before it.

---

**🧠 Intuition**

* Every `'*'` acts like a **delete operation**, targeting the **smallest character added so far**.
* To support fast operations:

  * We must **track each character’s positions**.
  * For efficient deletion of the smallest character, we can use 26 lists (one for each letter).

---

**🛠️ Approach**

1. **Track indices** of each character using a list of 26 lists, `freq`.

   * `freq[0]` stores indices of `'a'`, ..., `freq[25]` stores `'z'`.

2. **Iterate over the string `s`:**

   * If character is a letter, store its index in `freq[c - 'a']`.
   * If character is `'*'`, iterate from `'a'` to `'z'`:

     * Remove the **last inserted index** of the **smallest existing character**.

3. After processing:

   * Construct a `bool[]` list `all` of size `s.length` to track characters that remain.
   * Append all characters whose index is marked `true`.

---

**⏱️ Complexity**

* **Time Complexity:**

  $$
  O(n \cdot 26) = O(26n) = O(n)
  $$

  Because for every `'*'`, we check at most 26 characters.

* **Space Complexity:**

  $$
  O(n)
  $$

  For storing character indices and result.

---

---

**🔍 Example**

Input:

Processing steps:

* `c` → added to freq\[2]
* `b` → freq\[1]
* `*` → deletes `b`
* `a` → freq\[0]
* `*` → deletes `a`
* `a` → freq\[0]

Final result → `"ca"`

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/solutions/6820003/)_

```python
class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3:
    def clearStars(self, s: str) -> str:
        from collections import defaultdict

        freq = defaultdict(list)
        a_ord = ord('a')

        for i, ch in enumerate(s):
            if ch == '*':
                for j in range(26):
                    if freq[chr(a_ord + j)]:
                        freq[chr(a_ord + j)].pop()
                        break
            else:
                freq[ch].append(i)

        keep = [False] * len(s)
        for indices in freq.values():
            for idx in indices:
                keep[idx] = True

        return ''.join(s[i] for i in range(len(s)) if keep[i])
```
