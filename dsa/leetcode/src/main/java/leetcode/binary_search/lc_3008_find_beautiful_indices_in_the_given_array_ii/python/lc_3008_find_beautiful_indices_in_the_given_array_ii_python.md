[← Back to Binary Search](../../README.md)

# 🧩 #3008 — Find Beautiful Indices in the Given Array II (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `s`, a string `a`, a string `b`, and an integer `k`.

An index `i` is **beautiful** if:

  * `0 <= i <= s.length - a.length`
  * `s[i..(i + a.length - 1)] == a`
  * There exists an index `j` such that: 
    * `0 <= j <= s.length - b.length`
    * `s[j..(j + b.length - 1)] == b`
    * `|j - i| <= k`



Return _the array that contains beautiful indices in**sorted order from smallest to largest**_.

**Example 1:**
    
    
    **Input:** s = "isawsquirrelnearmysquirrelhouseohmy", a = "my", b = "squirrel", k = 15
    **Output:** [16,33]
    **Explanation:** There are 2 beautiful indices: [16,33].
    - The index 16 is beautiful as s[16..17] == "my" and there exists an index 4 with s[4..11] == "squirrel" and |16 - 4| <= 15.
    - The index 33 is beautiful as s[33..34] == "my" and there exists an index 18 with s[18..25] == "squirrel" and |33 - 18| <= 15.
    Thus we return [16,33] as the result.
    

**Example 2:**
    
    
    **Input:** s = "abcd", a = "a", b = "a", k = 4
    **Output:** [0]
    **Explanation:** There is 1 beautiful index: [0].
    - The index 0 is beautiful as s[0..0] == "a" and there exists an index 0 with s[0..0] == "a" and |0 - 0| <= 4.
    Thus we return [0] as the result.
    

**Constraints:**

  * `1 <= k <= s.length <= 5 * 10^5`
  * `1 <= a.length, b.length <= 5 * 10^5`
  * `s`, `a`, and `b` contain only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi_test.py`](../../../../../../test/python/binary_search/lc_3008_find_beautiful_indices_in_the_given_array_ii/Solution3008_FindBeautifulIndicesInTheGivenArrayIi_test.py)

### 🐍 Python 1: Rolling Hash | Mod — [`Solution3008_FindBeautifulIndicesInTheGivenArrayIi.py`](./Solution3008_FindBeautifulIndicesInTheGivenArrayIi.py)

```python
class Solution3008_FindBeautifulIndicesInTheGivenArrayIi:
    def beautifulIndices(self, s: str, a: str, b: str, k: int) -> List[int]:
        base = 27
        mod = (1 << 61) - 1
        hashes = [0] * (len(s) + 1)
        a_hash, b_hash = 0, 0
        powers = [1] * (len(s) + 1)

        for i, ch in enumerate(s):
            hashes[i+1] = (hashes[i] * base + (ord(ch) - 97)) % mod
            powers[i+1] = (powers[i] * base) % mod

        for i, ch in enumerate(a):
            a_hash = (a_hash * base + (ord(ch) - 97)) % mod

        for i, ch in enumerate(b):
            b_hash = (b_hash * base + (ord(ch) - 97)) % mod

        b_hash_indexes = []

        for i in range(len(s) - len(b) + 1):
            hsh = (hashes[i + len(b)] - hashes[i] * powers[len(b)]) % mod

            if hsh == b_hash:
                b_hash_indexes.append(i)

        indexes = []

        for i in range(len(s) - len(a) + 1):
            hsh = (hashes[i + len(a)] - hashes[i] * powers[len(a)] ) % mod

            if hsh == a_hash:
                ci = bisect_left(b_hash_indexes, i)
                li = bisect_left(b_hash_indexes, i - k)
                ri = bisect_right(b_hash_indexes, i + k)

                if (ri - ci) >= 1 or (ci - li) >= 1:
                    indexes.append(i)

        return indexes
```
