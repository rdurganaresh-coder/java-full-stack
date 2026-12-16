[← Back to Strings](../../README.md)

# 🧩 #2138 — Divide a String Into Groups of Size k (Python)

## 📖 Problem Statement

A string `s` can be partitioned into groups of size `k` using the following procedure:

  * The first group consists of the first `k` characters of the string, the second group consists of the next `k` characters of the string, and so on. Each element can be a part of **exactly one** group.
  * For the last group, if the string **does not** have `k` characters remaining, a character `fill` is used to complete the group.



Note that the partition is done so that after removing the `fill` character from the last group (if it exists) and concatenating all the groups in order, the resultant string should be `s`.

Given the string `s`, the size of each group `k` and the character `fill`, return _a string array denoting the**composition of every group** _`s` _has been divided into, using the above procedure_.

**Example 1:**
    
    
    **Input:** s = "abcdefghi", k = 3, fill = "x"
    **Output:** ["abc","def","ghi"]
    **Explanation:**
    The first 3 characters "abc" form the first group.
    The next 3 characters "def" form the second group.
    The last 3 characters "ghi" form the third group.
    Since all groups can be completely filled by characters from the string, we do not need to use fill.
    Thus, the groups formed are "abc", "def", and "ghi".
    

**Example 2:**
    
    
    **Input:** s = "abcdefghij", k = 3, fill = "x"
    **Output:** ["abc","def","ghi","jxx"]
    **Explanation:**
    Similar to the previous example, we are forming the first three groups "abc", "def", and "ghi".
    For the last group, we can only use the character 'j' from the string. To complete this group, we add 'x' twice.
    Thus, the 4 groups formed are "abc", "def", "ghi", and "jxx".
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters only.
  * `1 <= k <= 100`
  * `fill` is a lowercase English letter.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1_test.py`](../../../../../../test/python/strings/lc_2138_divide_a_string_into_groups_of_size_k/Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1_test.py) · [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2_test.py`](../../../../../../test/python/strings/lc_2138_divide_a_string_into_groups_of_size_k/Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2_test.py) · [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3_test.py`](../../../../../../test/python/strings/lc_2138_divide_a_string_into_groups_of_size_k/Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1.py`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1.py)

```python
class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1:
    def divideString(self, s: str, k: int, fill: str) -> List[str]:
        res = []  # grouped string
        n = len(s)
        curr = 0  # starting index of each group
        # split string
        while curr < n:
            res.append(s[curr : curr + k])
            curr += k
        # try to fill in the last group
        res[-1] += fill * (k - len(res[-1]))
        return res
```

### 🐍 Python 2: division with mod, divide s & fill the last substring|C++ C Py3 beats 100% — [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2.py`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
division with remainder, divide s & fill the last substring
C++ C & Python codes are done
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `q,r =div(|s|, k)`
2. Set the returning vector `ans(q+(r>0))`
3. All the substrings but except the last one (if r>0) proceed `ans[i]=s.substr(i*k, k)`
4. if `r>0` the last one would be `ans.back()=s.substr(q*k);
            ans.back()+=string(k-r, fill)`
5. return `ans`
6. Python code is made in the similar way
7. Pure C code is rare which is made.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C++ 0ms|Py3 0ms**

**C code|0ms**

_Explanation source: [original post](https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/solutions/6870391/)_

```python
class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2:
    def divideString(self, s: str, k: int, fill: str) -> List[str]:
        q, r =divmod(len(s), k)
        ans=[""]*(q+(r>0))
        for i in range(q):
            ans[i]=s[i*k:(i+1)*k]
        if r>0:
            ans[-1]=s[q*k:]
            ans[-1]+=fill*(k-r)
        return ans
```

### 🐍 Python 3: simple and easy Python solution  — [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3.py`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3.py)

```python
class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3:
    def divideString(self, s: str, k: int, fill: str) -> List[str]:
        while len(s) % k:
            s += fill

        ans = []
        for i in range(0, len(s), k):
            ans.append(s[i:i+k])
        return ans
```
