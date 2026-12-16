[← Back to Binary Search](../../README.md)

# 🧩 #1044 — Longest Duplicate Substring (Python)

## 📖 Problem Statement

Given a string `s`, consider all _duplicated substrings_ : (contiguous) substrings of s that occur 2 or more times. The occurrences may overlap.

Return **any** duplicated substring that has the longest possible length. If `s` does not have a duplicated substring, the answer is `""`.

**Example 1:**
    
    
    **Input:** s = "banana"
    **Output:** "ana"
    

**Example 2:**
    
    
    **Input:** s = "abcd"
    **Output:** ""
    

**Constraints:**

  * `2 <= s.length <= 3 * 10^4`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1044_LongestDuplicateSubstring_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1044_longest_duplicate_substring/Solution1044_LongestDuplicateSubstring_Approach1_test.py) · [`Solution1044_LongestDuplicateSubstring_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1044_longest_duplicate_substring/Solution1044_LongestDuplicateSubstring_Approach2_test.py)

### 🐍 Python 1: Rabin-Karp algorithm with double hashing and binary search. Not too fast but very beautiful!! — [`Solution1044_LongestDuplicateSubstring_Approach1.py`](./Solution1044_LongestDuplicateSubstring_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-duplicate-substring/solutions/7038977/)_

```python
class Solution1044_LongestDuplicateSubstring_Approach1:
    def longestDupSubstring(self, s: str) -> str:

        def get_ls(s, base, mod):

            ln = len(s)
            hash_ls = [0] * (ln+1)
            pow_ls = [1]*(ln+1)

            for i in range(1, ln+1):

                hash_ls[i] = (hash_ls[i-1]*base + ord(s[i-1]))%mod

                pow_ls[i] = (pow_ls[i-1]*base)%mod

            return hash_ls, pow_ls

        def get_hash(l, r, hash_ls, pow_ls, mod):

            l, r = min(l,r), max(l,r)

            return (hash_ls[r] - hash_ls[l] * pow_ls[r-l])%mod

        lns = len(s)
        base1 = 131
        base2 = 31
        mod1 = 10**9+5
        mod2 = 10**9+7

        hash_ls1, pow_ls1 = get_ls(s, base1, mod1)
        hash_ls2, pow_ls2 = get_ls(s, base2, mod2)


        def is_sub(ln):

            cur_st = set()

            cur_hash1 = hash_ls1[ln]
            cur_hash2 = hash_ls2[ln]

            l = 0

            r = ln

            cur_st.add((cur_hash1, cur_hash2))

            for i in range(1, lns-ln+1):

                l+=1

                r+=1

                cur_hash1 = get_hash(l, r, hash_ls1, pow_ls1, mod1)

                cur_hash2 = get_hash(l, r, hash_ls2, pow_ls2, mod2)

                if (cur_hash1, cur_hash2) in cur_st:

                    return s[l:r]

                else:

                    cur_st.add((cur_hash1, cur_hash2))


            return ""

        low = 1

        high = lns

        res = ""

        while low <= high:

            mid = (low+high)//2

            cur_res = is_sub(mid)

            if cur_res:

                res = cur_res

                low = mid+1

            else:

                high=mid-1

        return res
```

### 🐍 Python 2:  O(n) time and space - Suffix Automation - Beats 100% — [`Solution1044_LongestDuplicateSubstring_Approach2.py`](./Solution1044_LongestDuplicateSubstring_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
- O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
- O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-duplicate-substring/solutions/8453232/)_

```python
class Solution1044_LongestDuplicateSubstring_Approach2:
    def longestDupSubstring(self, s: str) -> str:
        nxt = [{}]
        link = [-1]
        length = [0]
        occ = [0]
        end = [-1]

        last = 0

        for i, ch in enumerate(s):
            cur = len(nxt)

            nxt.append({})
            length.append(length[last] + 1)
            link.append(0)
            occ.append(1)
            end.append(i)

            p = last

            while p != -1 and ch not in nxt[p]:
                nxt[p][ch] = cur
                p = link[p]

            if p == -1:
                link[cur] = 0
            else:
                q = nxt[p][ch]

                if length[p] + 1 == length[q]:
                    link[cur] = q
                else:
                    clone = len(nxt)

                    nxt.append(nxt[q].copy())
                    length.append(length[p] + 1)
                    link.append(link[q])
                    occ.append(0)
                    end.append(end[q])

                    while p != -1 and nxt[p].get(ch) == q:
                        nxt[p][ch] = clone
                        p = link[p]

                    link[q] = link[cur] = clone

            last = cur

        # states ordered by length
        order = sorted(range(len(nxt)), key=lambda x: length[x], reverse=True)

        # propagate occurrence counts
        for state in order:
            if link[state] != -1:
                occ[link[state]] += occ[state]

        best = 0

        for state in range(1, len(nxt)):
            if occ[state] >= 2 and length[state] > length[best]:
                best = state

        L = length[best]

        if L == 0:
            return ""

        r = end[best]
        return s[r - L + 1:r + 1]
```
