[← Back to Strings](../../README.md)

# 🧩 #3016 — Minimum Number of Pushes to Type Word II (Python)

## 📖 Problem Statement

You are given a string `word` containing lowercase English letters.

Telephone keypads have keys mapped with **distinct** collections of lowercase English letters, which can be used to form words by pushing them. For example, the key `2` is mapped with `["a","b","c"]`, we need to push the key one time to type `"a"`, two times to type `"b"`, and three times to type `"c"` _._

It is allowed to remap the keys numbered `2` to `9` to **distinct** collections of letters. The keys can be remapped to **any** amount of letters, but each letter **must** be mapped to **exactly** one key. You need to find the **minimum** number of times the keys will be pushed to type the string `word`.

Return _the**minimum** number of pushes needed to type _`word` _after remapping the keys_.

An example mapping of letters to keys on a telephone keypad is given below. Note that `1`, `*`, `#`, and `0` do **not** map to any letters.

![](../java/images/lc_3016_minimum_number_of_pushes_to_type_word_ii_img1.png)

**Example 1:**

![](../java/images/lc_3016_minimum_number_of_pushes_to_type_word_ii_img2.png)
    
    
    **Input:** word = "abcde"
    **Output:** 5
    **Explanation:** The remapped keypad given in the image provides the minimum cost.
    "a" -> one push on key 2
    "b" -> one push on key 3
    "c" -> one push on key 4
    "d" -> one push on key 5
    "e" -> one push on key 6
    Total cost is 1 + 1 + 1 + 1 + 1 = 5.
    It can be shown that no other mapping can provide a lower cost.
    

**Example 2:**

![](../java/images/lc_3016_minimum_number_of_pushes_to_type_word_ii_img3.png)
    
    
    **Input:** word = "xyzxyzxyzxyz"
    **Output:** 12
    **Explanation:** The remapped keypad given in the image provides the minimum cost.
    "x" -> one push on key 2
    "y" -> one push on key 3
    "z" -> one push on key 4
    Total cost is 1 * 4 + 1 * 4 + 1 * 4 = 12
    It can be shown that no other mapping can provide a lower cost.
    Note that the key 9 is not mapped to any letter: it is not necessary to map letters to every key, but to map all the letters.
    

**Example 3:**

![](../java/images/lc_3016_minimum_number_of_pushes_to_type_word_ii_img4.png)
    
    
    **Input:** word = "aabbccddeeffgghhiiiiii"
    **Output:** 24
    **Explanation:** The remapped keypad given in the image provides the minimum cost.
    "a" -> one push on key 2
    "b" -> one push on key 3
    "c" -> one push on key 4
    "d" -> one push on key 5
    "e" -> one push on key 6
    "f" -> one push on key 7
    "g" -> one push on key 8
    "h" -> two pushes on key 9
    "i" -> one push on key 9
    Total cost is 1 * 2 + 1 * 2 + 1 * 2 + 1 * 2 + 1 * 2 + 1 * 2 + 1 * 2 + 2 * 2 + 6 * 1 = 24.
    It can be shown that no other mapping can provide a lower cost.
    

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `word` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1_test.py`](../../../../../../test/python/strings/lc_3016_minimum_number_of_pushes_to_type_word_ii/Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1_test.py) · [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2_test.py`](../../../../../../test/python/strings/lc_3016_minimum_number_of_pushes_to_type_word_ii/Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2_test.py) · [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3_test.py`](../../../../../../test/python/strings/lc_3016_minimum_number_of_pushes_to_type_word_ii/Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1.py`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1.py)

```python
class Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach1:
    def minimumPushes(self, word: str) -> int:
        # Frequency list to store count of each letter
        frequency = [0] * 26

        # Count occurrences of each letter
        for c in word:
            frequency[ord(c) - ord("a")] += 1
        # Sort frequencies in descending order
        frequency.sort(reverse=True)

        total_pushes = 0

        # Calculate total number of presses
        for i in range(26):
            if frequency[i] == 0:
                break
            total_pushes += (i // 8 + 1) * frequency[i]

        return total_pushes
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2.py`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2.py)

```python
class Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach2:
    def minimumPushes(self, word: str) -> int:
        # Frequency map to store count of each letter
        frequency_map = Counter(word)

        # Priority queue to store frequencies in descending order
        frequency_queue = [-freq for freq in frequency_map.values()]
        heapq.heapify(frequency_queue)

        total_pushes = 0
        index = 0

        # Calculate total number of presses
        while frequency_queue:
            total_pushes += (1 + (index // 8)) * (
                -heapq.heappop(frequency_queue)
            )
            index += 1
        return total_pushes
```

### 🐍 Python 3: Simple | Interview Friendly |Greedy | Frequency Counting | Sort Frequencies | Java C++ C Python — [`Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3.py`](./Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3.py)

#### 📝 Explanation

**Intuition**

To minimize the total number of pushes, the characters that appear most frequently should be assigned to positions requiring fewer key presses.

Since a keypad can hold at most 8 characters for the same push count:

- First 8 characters require 1 push.
- Next 8 characters require 2 pushes.
- Next 8 characters require 3 pushes.
- Remaining characters require 4 pushes.

Therefore, sorting character frequencies in descending order and assigning smaller costs to higher frequencies gives the minimum answer.

<br><br>

**Approach**

1. Count the frequency of each character.
2. Sort all frequencies in descending order.
3. Traverse the sorted frequencies.
4. For every frequency at index `i`, calculate its contribution as:

because:

- Index 0-7 → 1 push
- Index 8-15 → 2 pushes
- Index 16-23 → 3 pushes
- Index 24-25 → 4 pushes

5. Add all contributions to get the minimum number of pushes.

This greedy assignment works because assigning lower push counts to higher frequencies always minimizes the total cost.

<br><br>

**Complexity**

- Time complexity:

$$O(n + 26\log26)$$

Since 26 is constant:

$$O(n)$$

<br><br>

- Space complexity:

$$O(26)$$

which is effectively:

$$O(1)$$

<br><br>

**Code (Java)**

<br><br>

**Code (C++)**

<br><br>

**Code (C)**

<br><br>

**Code (Python)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-ii/solutions/8431686/)_

```python
class Solution3016_MinimumNumberOfPushesToTypeWordIi_Approach3:
    def minimumPushes(self, word: str) -> int:
        char_count = [0] * 26

        for ch in word:
            char_count[ord(ch) - ord('a')] += 1

        char_count.sort(reverse=True)

        min_push_count = 0

        for i in range(26):
            min_push_count += char_count[i] * (i // 8 + 1)

        return min_push_count
```
