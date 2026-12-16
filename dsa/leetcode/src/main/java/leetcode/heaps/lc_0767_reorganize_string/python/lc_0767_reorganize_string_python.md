[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #767 — Reorganize String (Python)

## 📖 Problem Statement

Given a string `s`, rearrange the characters of `s` so that any two adjacent characters are not the same.

Return _any possible rearrangement of_ `s` _or return_ `""` _if not possible_.

**Example 1:**
    
    
    **Input:** s = "aab"
    **Output:** "aba"
    

**Example 2:**
    
    
    **Input:** s = "aaab"
    **Output:** ""
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0767_ReorganizeString_Approach1_test.py`](../../../../../../test/python/heaps/lc_0767_reorganize_string/Solution0767_ReorganizeString_Approach1_test.py) · [`Solution0767_ReorganizeString_Approach2_test.py`](../../../../../../test/python/heaps/lc_0767_reorganize_string/Solution0767_ReorganizeString_Approach2_test.py)

### 🐍 Python 1: Video Solution — [`Solution0767_ReorganizeString_Approach1.py`](./Solution0767_ReorganizeString_Approach1.py)

#### 📝 Explanation

**Intuition**

Using max heap to reorganize String.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This is based on Python. Other might be differnt a bit.

1. Initialize `char_freq` dictionary to track character frequencies.
   - Create an empty dictionary `char_freq`.

2. Populate `char_freq` dictionary with character frequencies.
   - Loop through each character `c` in the input string `s`.
   - If `c` is not in `char_freq`, add it with a value of 1. If `c` is already in `char_freq`, increment its value by 1.

3. Create a max heap of character frequencies.
   - Create an empty list `max_heap`.
   - Iterate through the items in the `char_freq` dictionary.
   - For each character `char` and frequency `freq` pair, create a tuple `(-freq, char)` and append it to `max_heap`.
   - Convert the list `max_heap` into a valid max heap using the `heapify` function from the `heapq` module.

4. Initialize `res` list to store the reorganized string.
   - Create an empty list `res`.

5. Initialize `prev_freq` and `prev_char` to track the previous character's frequency and value.
   - Initialize `prev_freq` to 0.
   - Initialize `prev_char` to an empty string.

6. Reorganize the characters in the max heap.
   - Start a loop that continues while the `max_heap` is not empty.
   - Pop the character with the highest frequency (lowest negative frequency) from the `max_heap`. This character becomes the next character in the reorganized string, so append it to the `res` list.
   - Check if `prev_freq` is negative (indicating that the previous character needs to be re-added to the heap).
     - If it is negative, push a tuple `(prev_freq, prev_char)` back into the `max_heap`.
   - Increment `freq` by 1 to account for the character added to the result.
   - Update `prev_freq` and `prev_char` with the current values.

7. Check if the reorganized string length matches the original string length.
   - After the loop, compare the length of the `res` list with the length of the input string `s`.
   - If they are not equal, return an empty string to indicate that reorganization is not possible.

8. Return the reorganized string.
   - Join the characters in the `res` list into a single string using the `join` function with an empty string separator.
   - Return the reorganized string.

This algorithm constructs a dictionary to track character frequencies, creates a max heap of character frequencies, and then reorganizes characters by choosing the most frequent character while ensuring that no two consecutive characters are the same. The algorithm returns the reorganized string if possible, otherwise an empty string.

---

---

**Complexity**

- Time complexity: O(n log k)
n is total number of characters and k is unique number of characters

- Space complexity: O(n)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/reorganize-string/solutions/6279782/)_

```python
class Solution0767_ReorganizeString_Approach1:
    def reorganizeString(self, s: str) -> str:
        char_freq = {}
        for c in s:
            char_freq[c] = char_freq.get(c, 0) + 1

        max_heap = [(-freq, char) for char, freq in char_freq.items()]
        heapq.heapify(max_heap)

        res = []
        prev_freq, prev_char = 0, ""

        while max_heap:
            freq, char = heapq.heappop(max_heap)
            res.append(char)

            if prev_freq < 0:
                heapq.heappush(max_heap, (prev_freq, prev_char))

            freq += 1
            prev_freq, prev_char = freq, char

        if len(res) != len(s):
            return ""

        return "".join(res)
```

### 🐍 Python 2: NeetCode Python — [`Solution0767_ReorganizeString_Approach2.py`](./Solution0767_ReorganizeString_Approach2.py)

```python
class Solution0767_ReorganizeString_Approach2:
    def reorganizeString(self, s: str) -> str:
        count = Counter(s)  # Hashmap, count each char
        maxHeap = [[-cnt, char] for char, cnt in count.items()]
        heapq.heapify(maxHeap)  # O(n)

        prev = None
        res = ""
        while maxHeap or prev:
            if prev and not maxHeap:
                return ""
            # most frequent, except prev
            cnt, char = heapq.heappop(maxHeap)
            res += char
            cnt += 1

            if prev:
                heapq.heappush(maxHeap, prev)
                prev = None
            if cnt != 0:
                prev = [cnt, char]
        return res
```
