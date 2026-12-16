[← Back to Strings](../../README.md)

# 🧩 #3085 — Minimum Deletions to Make String K-Special (Python)

## 📖 Problem Statement

You are given a string `word` and an integer `k`.

We consider `word` to be **k-special** if `|freq(word[i]) - freq(word[j])| <= k` for all indices `i` and `j` in the string.

Here, `freq(x)` denotes the frequency of the character `x` in `word`, and `|y|` denotes the absolute value of `y`.

Return _the**minimum** number of characters you need to delete to make_ `word` **_k-special_**.

**Example 1:**

**Input:** word = "aabcaba", k = 0

**Output:** 3

**Explanation:** We can make `word` `0`-special by deleting `2` occurrences of `"a"` and `1` occurrence of `"c"`. Therefore, `word` becomes equal to `"baba"` where `freq('a') == freq('b') == 2`.

**Example 2:**

**Input:** word = "dabdcbdcdcd", k = 2

**Output:** 2

**Explanation:** We can make `word` `2`-special by deleting `1` occurrence of `"a"` and `1` occurrence of `"d"`. Therefore, `word` becomes equal to "bdcbdcdcd" where `freq('b') == 2`, `freq('c') == 3`, and `freq('d') == 4`.

**Example 3:**

**Input:** word = "aaabaaa", k = 2

**Output:** 1

**Explanation:** We can make `word` `2`-special by deleting `1` occurrence of `"b"`. Therefore, `word` becomes equal to `"aaaaaa"` where each letter's frequency is now uniformly `6`.

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `0 <= k <= 10^5`
  * `word` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1_test.py`](../../../../../../test/python/strings/lc_3085_minimum_deletions_to_make_string_k_special/Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1_test.py) · [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2_test.py`](../../../../../../test/python/strings/lc_3085_minimum_deletions_to_make_string_k_special/Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2_test.py) · [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3_test.py`](../../../../../../test/python/strings/lc_3085_minimum_deletions_to_make_string_k_special/Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1.py`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1.py)

```python
class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1:
    def minimumDeletions(self, word: str, k: int) -> int:
        cnt = defaultdict(int)
        for c in word:
            cnt[c] += 1
        res = len(word)
        for a in cnt.values():
            deleted = 0
            for b in cnt.values():
                if a > b:
                    deleted += b
                elif b > a + k:
                    deleted += b - (a + k)
            res = min(res, deleted)
        return res
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 100% 🔥 | 🌟 O(N) 🌟 | 🔥 Greedy + BS 🔥 — [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2.py`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

We are given a `string` and need to **delete as few characters as possible** so that the **number of times each character appears** is not too far **apart**. Specifically, the **difference between the most frequent** and **least frequent characters should be at most** `k`. To do this, we **want to choose a** `target` frequency, then **delete characters from the string to make all character frequencies fall within** `target, target + k`. The goal is to **try different targets efficiently and choose the one that results in the least deletions**.

**📜🔢 Approach**

`Step 1` **Count character frequencies**

- `count` how many times **each letter appears in** the `string`

`Step 2` **Sort the frequencies**

- **Sorting helps us quickly understand which** `characters` are used **more** or **less**.

`Step 3` **Compute prefix sums**

- **Prefix sums allow fast calculation of how many** `characters` to delete from the `start` or `end` of the **list of frequencies**.

`Step 4` **Try each frequency as the target**

- For each frequency `f`, treat **it as the minimum frequency we keep**.
- The **maximum allowed frequency will be** `target + k`.

`Step 5` **Delete characters outside the range [target, target + k]**

- Delete all `characters` with `frequency < target`.
- Delete `characters` with `frequency > [target + k]` by reducing `count`.

`Step 6` **Track the minimum deletions**

- Out of all possible `target` **frequencies**, return the **minimum number of deletions**.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

Humein ek `string` di gayi hai, **jismein hum kuch** `characters` **delete kar sakte hain taaki** har `character` ka `frequency` ek dusre ke bahut close ho, **specifically unka difference** `k` se zyada na ho. **Iska matlab yeh hai ki hum aisi string banana chahte hain jahan sabhi** `characters` ka `frequency` `target, target + k` ke range mein ho. **Iske liye hum har** `frequency` ko `target` `frequency` maan kar **check karenge ki usse kam aur usse zyada frequencies ko hatane mein kitne deletions lagenge**. Fir sabse kam **deletions wale target ko choose karenge**.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Count character frequencies**

- Har `character` kitni baar aaya hai `string` mein, yeh `count` kar lo.
- e.g. `'a' -> 3`, `'b' -> 2`

`Step 2` **Sort the frequencies**

- Jo `frequency` list mili hai, usse `sort` karo **ascending order mein**, **taaki comparison easy ho jaaye.**

`Step 3` **Compute prefix sums**

- Ek **prefix sum** `array` banao jisse hum **quickly kisi bhi part ka total** `frequency` nikal sakein.

`Step 4` **Try each frequency as the target**

- Har `frequency` ko `target` maan kar socho ki **hum sab characters ko** us `target` ke range mein `target, target + k` laana chahte hain.

`Step 5` **Delete characters outside the range [target, target + k]**

- Jo **characters** `target` se kam `frequency` wale hain, unhe **pura delete karo**.
- Jo `target + k` se zyada `frequency` wale hain, unka kuch **part delete karo taaki** wo `target + k` ke andar aa jaayein.

`Step 6` **Track the minimum deletions**

- Har possible `target` ke liye jo **total deletions aayein**, unmein se **minimum ko track karo**.

**⏳📊 Complexity**

- **Time Complexity** : $$O(N)$$
- **Space Complexity** : $$O(1)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/solutions/6867174/)_

```python
from collections import Counter
import bisect

class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach2:
    def minimumDeletions(self, word: str, k: int) -> int:
        # Step 1: Count character frequencies
        freq = sorted(Counter(word).values())

        # Step 2: Sort frequencies (already done above)
        n = len(freq)

        # Step 3: Compute prefix sum
        prefix = [0] * (n + 1)
        for i in range(n):
            prefix[i + 1] = prefix[i] + freq[i]

        total = prefix[-1]
        min_del = float('inf')

        # Step 4: Try every frequency as target
        for i in range(n):
            target = freq[i]
            max_allowed = target + k

            # Step 5: Use binary search to find upper bound
            j = bisect.bisect_right(freq, max_allowed)

            # Step 6: Compute deletions
            delete_below = prefix[i]
            delete_above = total - prefix[j] - (max_allowed * (n - j))
            deletions = delete_below + delete_above

            min_del = min(min_del, deletions)

        return min_del
```

### 🐍 Python 3: 🚀 Easy Explanation | Python | Java | C++ | Javascript  — [`Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3.py`](./Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

To make the string "k-beautiful", the difference between the frequency of any two characters must be **at most `k`**.
We must find the **minimum number of deletions** needed to achieve this.

Key idea:
Rather than trying all combinations, we **sort the frequencies** and consider every possible frequency as a **base**, then calculate how many deletions are needed to make all others within `base ± k`.

---

**💡 Approach**

1. Count frequency of each character.
2. Sort all frequencies.
3. Try every frequency as the **base** frequency.
   - For characters with lower frequency: **delete all** their occurrences.
   - For characters with higher frequency:
     - If `freq > base + k`, delete the **extra** characters to bring them down to `base + k`.
4. Track the minimum deletions needed over all choices.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n + 26^2)$$
  Counting and iterating twice over at maximum of 26 characters.
- **Space complexity:** $$O(26)$$

---

**🧩 Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-string-k-special/solutions/6867098/)_

```python
class Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach3:
    def minimumDeletions(self, word: str, k: int) -> int:
        # Count frequency
        char_freq = Counter(word)

        # Sort the frequencies
        freq_list = sorted(char_freq.values())
        total_chars = len(freq_list)
        min_deletions = float('inf')

        # Try each frequency as the base
        for i in range(total_chars):
            base_freq = freq_list[i]
            deletions = 0

            # Delete all characters with frequency < base
            for j in range(i):
                deletions += freq_list[j]

            # Delete excess characters where freq > base + k
            for j in range(i+1, total_chars):
                if freq_list[j] > base_freq + k:
                    deletions += freq_list[j] - (base_freq + k)

            min_deletions = min(min_deletions, deletions)

        return min_deletions
```
