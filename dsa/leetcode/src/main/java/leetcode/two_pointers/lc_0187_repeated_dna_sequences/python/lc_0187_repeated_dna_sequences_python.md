[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #187 — Repeated DNA Sequences (Python)

## 📖 Problem Statement

The **DNA sequence** is composed of a series of nucleotides abbreviated as `'A'`, `'C'`, `'G'`, and `'T'`.

  * For example, `"ACGAATTCCG"` is a **DNA sequence**.



When studying **DNA** , it is useful to identify repeated sequences within the DNA.

Given a string `s` that represents a **DNA sequence** , return all the **`10`-letter-long** sequences (substrings) that occur more than once in a DNA molecule. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
    **Output:** ["AAAAACCCCC","CCCCCAAAAA"]
    

**Example 2:**
    
    
    **Input:** s = "AAAAAAAAAAAAA"
    **Output:** ["AAAAAAAAAA"]
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'A'`, `'C'`, `'G'`, or `'T'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0187_RepeatedDnaSequences_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0187_repeated_dna_sequences/Solution0187_RepeatedDnaSequences_Approach1_test.py) · [`Solution0187_RepeatedDnaSequences_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0187_repeated_dna_sequences/Solution0187_RepeatedDnaSequences_Approach2_test.py) · [`Solution0187_RepeatedDnaSequences_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0187_repeated_dna_sequences/Solution0187_RepeatedDnaSequences_Approach3_test.py)

### 🐍 Python 1: Python3 | beats 96.46%🔥| Sliding window — [`Solution0187_RepeatedDnaSequences_Approach1.py`](./Solution0187_RepeatedDnaSequences_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
Sliding window is used to solve this question.
We use a dictionary to count each substring's appearance. If an appearance of a substring is equal to 1, we add that to our result list, otherwise we just keep moving. Because we starts at 9, and we're always moving forward, left can always increase as right increase because there will always be 10 elements in the current window.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/repeated-dna-sequences/solutions/7186416/)_

```python
class Solution0187_RepeatedDnaSequences_Approach1:
    def findRepeatedDnaSequences(self, s: str) -> List[str]:
        left = 0
        res = []
        n = len(s)
        count = {}

        for right in range(9, n):
            curr = s[left:right+1]
            if curr not in count:
                count[curr] = 1
            else:
                if count[curr] == 1:
                    res.append(curr[:])
                    count[curr] += 1
            left += 1
        return res
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution0187_RepeatedDnaSequences_Approach2.py`](./Solution0187_RepeatedDnaSequences_Approach2.py)

```python
class Solution0187_RepeatedDnaSequences_Approach2:
    def findRepeatedDnaSequences(self, s: str) -> list[str]:
        seen = set()
        repeated = set()
        for i in range(len(s) - 9):
            seq = s[i:i + 10]
            if seq in seen:
                repeated.add(seq)
            else:
                seen.add(seq)
        return list(repeated)
```

### 🐍 Python 3: ✅Finding Repeated DNA Sequences Using Hashing — [`Solution0187_RepeatedDnaSequences_Approach3.py`](./Solution0187_RepeatedDnaSequences_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires us to find all 10-letter-long substrings in the given DNA sequence that appear more than once. Since the string consists of only four characters ('A', 'C', 'G', 'T'), we can efficiently track occurrences of each 10-letter substring using a hash set.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sliding Window Technique: We iterate through the string, extracting each 10-letter substring.
2. Hashing for Tracking:
    - Use a set seen to store substrings we encounter.
    - Use another set ans to store substrings that appear more than once.
3. Iterate Over the String:
For each 10-letter substring, check if it is in seen:
If yes, add it to ans.
If no, add it to seen.
4. Convert ans (which stores repeated sequences) to a list and return it.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
𝑂(𝑁) - where N is the length of the string. We traverse the string once, and set operations (insertion and lookup) take 𝑂(1)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(N), as we store unique 10-letter sequences in seen and ans.
**Testcases**

1. s = "CCCCCAAAAAACCCCCAAAAAGGGGGGGGGG"
        Output:["CCCCCAAAAA"]
2. s = "TTTTTGGGGGTTTTTGGGGGCCCCCACGTAC"
    Output:["TTTTTGGGGG"]
3. s = "AAAAACCCCCAAAAACCCCCGGGGTTTTGGGGTTTT"
    Output:["AAAAACCCCC"]
4. s = "ACGTACGTACACGTACGTACACGTACGTAC"
    Output:["GTACGTACAC","CACGTACGTA","ACGTACGTAC","CGTACACGTA","ACGTACACGT","TACGTACACG","TACACGTACG","GTACACGTAC","CGTACGTACA","ACACGTACGT"]
5. s = "ACGTGCTAGCTAGCTAGCTACGTAGCTAGCTA"
    Output:["CTAGCTAGCT","TAGCTAGCTA","GCTAGCTAGC"]

_Explanation source: [original post](https://leetcode.com/problems/repeated-dna-sequences/solutions/6452438/)_

```python
class Solution0187_RepeatedDnaSequences_Approach3:
    def findRepeatedDnaSequences(self, s: str) -> List[str]:
        ans, seen = set(), set()
        for i in range(len(s)-9):
            dna = s[i:i+10]
            if dna in seen:
                ans.add(dna)
            else:
                seen.add(dna)
        return list(ans)
```
