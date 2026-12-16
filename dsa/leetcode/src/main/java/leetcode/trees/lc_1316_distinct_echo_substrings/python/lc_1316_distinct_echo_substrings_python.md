[← Back to Trees & Tries](../../README.md)

# 🧩 #1316 — Distinct Echo Substrings (Python)

## 📖 Problem Statement

Return the number of **distinct** non-empty substrings of `text` that can be written as the concatenation of some string with itself (i.e. it can be written as `a + a` where `a` is some string).

**Example 1:**
    
    
    **Input:** text = "abcabcabc"
    **Output:** 3
    **Explanation:** The 3 substrings are "abcabc", "bcabca" and "cabcab".
    

**Example 2:**
    
    
    **Input:** text = "leetcodeleetcode"
    **Output:** 2
    **Explanation:** The 2 substrings are "ee" and "leetcodeleetcode".
    

**Constraints:**

  * `1 <= text.length <= 2000`
  * `text` has only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1316_DistinctEchoSubstrings_Approach1_test.py`](../../../../../../test/python/trees/lc_1316_distinct_echo_substrings/Solution1316_DistinctEchoSubstrings_Approach1_test.py) · [`Solution1316_DistinctEchoSubstrings_Approach2_test.py`](../../../../../../test/python/trees/lc_1316_distinct_echo_substrings/Solution1316_DistinctEchoSubstrings_Approach2_test.py) · [`Solution1316_DistinctEchoSubstrings_Approach3_test.py`](../../../../../../test/python/trees/lc_1316_distinct_echo_substrings/Solution1316_DistinctEchoSubstrings_Approach3_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution1316_DistinctEchoSubstrings_Approach1.py`](./Solution1316_DistinctEchoSubstrings_Approach1.py)

```python
class Solution1316_DistinctEchoSubstrings_Approach1:
    def distinctEchoSubstrings(self, text: str) -> int:
        def get(l, r):
            return (h1[r]-h1[l]*p1[r-l])%m1, (h2[r]-h2[l]*p2[r-l])%m2

        n = len(text)
        b1, b2 = 911382323, 972663749
        m1, m2 = 10**9+7, 10**9+9
        p1, p2 = [1]*(n+1), [1]*(n+1)
        h1, h2 = [0]*(n+1), [0]*(n+1)
        a = ord('a')
        for i, ch in enumerate(text,1):
            v = ord(ch)-a
            p1[i] = (p1[i-1]*b1)%m1
            p2[i] = (p2[i-1]*b2)%m2
            h1[i] = (h1[i-1]*b1+v)%m1
            h2[i] = (h2[i-1]*b2+v)%m2
        st = set()
        for i in range(n):
            m = (n-i)//2
            for L in range(1,m+1):
                if get(i, i+L) == get(i+L, i+2*L):
                    st.add((2*L, get(i, i+2*L)))
        return len(st)
```

### 🐍 Python 2: python3 — [`Solution1316_DistinctEchoSubstrings_Approach2.py`](./Solution1316_DistinctEchoSubstrings_Approach2.py)

```python
class Solution1316_DistinctEchoSubstrings_Approach2:
    def distinctEchoSubstrings(self, text: str) -> int:
        text_values = [ord(char) - 97 for char in text]
        hash_map = {}
        powers_of_26 = [1]


        for i in range(1, len(text) + 1):
            powers_of_26.append(powers_of_26[i - 1] * 26)


        for substring_length in range(1, len(text_values) // 2 + 1):
            current_hash = 0
            for k in range(0, substring_length):
                current_hash = current_hash * 26 + text_values[k]
            hash_map[(0, substring_length)] = current_hash

            for start_index in range(1, len(text_values) - substring_length + 1):

                current_hash -= text_values[start_index - 1] * powers_of_26[substring_length - 1]
                current_hash = current_hash * 26 + text_values[start_index + substring_length - 1]
                hash_map[(start_index, start_index + substring_length)] = current_hash

        distinct_substrings = set()


        for pair in hash_map:
            first_pair = pair
            second_pair = (pair[1], pair[1] + (first_pair[1] - first_pair[0]))
            if first_pair in hash_map and second_pair in hash_map and hash_map[first_pair] == hash_map[second_pair]:
                distinct_substrings.add((first_pair[1] - first_pair[0], hash_map[first_pair]))

        return len(distinct_substrings)
```

### 🐍 Python 3: rolling Hash Rabin Karp — [`Solution1316_DistinctEchoSubstrings_Approach3.py`](./Solution1316_DistinctEchoSubstrings_Approach3.py)

```python
class Solution1316_DistinctEchoSubstrings_Approach3:
    def distinctEchoSubstrings(self, text: str) -> int:
        n = len(text)
        base = 131
        mod = 10**9 + 7

        # prefix hash for rolling-hash
        h = [0] * (n + 1)
        power = [1] * (n + 1)

        for i in range(n):
            h[i+1] = (h[i] * base + ord(text[i])) % mod
            power[i+1] = (power[i] * base) % mod

        def get_hash(l, r):
            """hash of substring text[l:r]"""
            return (h[r] - h[l] * power[r-l]) % mod

        seen = set()

        for length in range(1, n // 2 + 1):
            for i in range(n - 2 * length + 1):
                if get_hash(i, i+length) == get_hash(i+length, i+2*length):
                    seen.add(get_hash(i, i+2*length))

        return len(seen)
```
