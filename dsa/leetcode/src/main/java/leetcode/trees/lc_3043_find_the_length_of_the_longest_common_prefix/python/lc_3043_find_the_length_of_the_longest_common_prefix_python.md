[← Back to Trees & Tries](../../README.md)

# 🧩 #3043 — Find the Length of the Longest Common Prefix (Python)

## 📖 Problem Statement

You are given two arrays with **positive** integers `arr1` and `arr2`.

A **prefix** of a positive integer is an integer formed by one or more of its digits, starting from its **leftmost** digit. For example, `123` is a prefix of the integer `12345`, while `234` is **not**.

A **common prefix** of two integers `a` and `b` is an integer `c`, such that `c` is a prefix of both `a` and `b`. For example, `5655359` and `56554` have common prefixes `565` and `5655` while `1223` and `43456` **do not** have a common prefix.

You need to find the length of the **longest common prefix** between all pairs of integers `(x, y)` such that `x` belongs to `arr1` and `y` belongs to `arr2`.

Return _the length of the**longest** common prefix among all pairs_._If no common prefix exists among them_ , _return_ `0`.

**Example 1:**
    
    
    **Input:** arr1 = [1,10,100], arr2 = [1000]
    **Output:** 3
    **Explanation:** There are 3 pairs (arr1[i], arr2[j]):
    - The longest common prefix of (1, 1000) is 1.
    - The longest common prefix of (10, 1000) is 10.
    - The longest common prefix of (100, 1000) is 100.
    The longest common prefix is 100 with a length of 3.
    

**Example 2:**
    
    
    **Input:** arr1 = [1,2,3], arr2 = [4,4,4]
    **Output:** 0
    **Explanation:** There exists no common prefix for any pair (arr1[i], arr2[j]), hence we return 0.
    Note that common prefixes between elements of the same array do not count.
    

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 5 * 10^4`
  * `1 <= arr1[i], arr2[i] <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1_test.py`](../../../../../../test/python/trees/lc_3043_find_the_length_of_the_longest_common_prefix/Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1_test.py) · [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2_test.py`](../../../../../../test/python/trees/lc_3043_find_the_length_of_the_longest_common_prefix/Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2_test.py) · [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3_test.py`](../../../../../../test/python/trees/lc_3043_find_the_length_of_the_longest_common_prefix/Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1.py`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1.py)

```python
class Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach1:
    def longestCommonPrefix(self, arr1, arr2):
        arr1_prefixes = set()  # Set to store all prefixes from arr1

        # Step 1: Build all possible prefixes from arr1
        for val in arr1:
            while val not in arr1_prefixes and val > 0:
                # Insert current value as a prefix
                arr1_prefixes.add(val)
                # Generate the next shorter prefix by removing the last digit
                val //= 10

        longest_prefix = 0

        # Step 2: Check each number in arr2 for the longest matching prefix
        for val in arr2:
            while val not in arr1_prefixes and val > 0:
                # Reduce val by removing the last digit if not found in the prefix set
                val //= 10
            if val > 0:
                # Length of the matched prefix using log10 to determine the number of digits
                longest_prefix = max(longest_prefix, len(str(val)))

        return longest_prefix
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2.py`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2.py)

```python
class TrieNode:
    def __init__(self):
        # Each node has up to 10 possible children (digits 0-9)
        self.children = [None] * 10


class Trie:
    def __init__(self):
        self.root = TrieNode()

    # Insert a number into the Trie by treating it as a string of digits
    def insert(self, num):
        node = self.root
        num_str = str(num)
        for digit in num_str:
            idx = int(digit)
            if not node.children[idx]:
                node.children[idx] = TrieNode()
            node = node.children[idx]

    # Find the longest common prefix for a number in arr2 with the Trie
    def find_longest_prefix(self, num):
        node = self.root
        num_str = str(num)
        len = 0

        for digit in num_str:
            idx = int(digit)
            if node.children[idx]:
                # Increase length if the current digit matches
                len += 1
                node = node.children[idx]
            else:
                # Stop if no match for the current digit
                break
        return len


class Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach2:
    def longestCommonPrefix(self, arr1, arr2):
        trie = Trie()

        # Step 1: Insert all numbers from arr1 into the Trie
        for num in arr1:
            trie.insert(num)

        longest_prefix = 0

        # Step 2: Find the longest prefix match for each number in arr2
        for num in arr2:
            len = trie.find_longest_prefix(num)
            longest_prefix = max(longest_prefix, len)

        return longest_prefix
```

### 🐍 Python 3: Hash Set + Prefix Generation | without converting to strings | video solution available — [`Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3.py`](./Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1.Store all prefixes of numbers from arr1.
Example:
12345
Stored prefixes:
12345
1234
123
12
1

2. For every number in arr2:
- start from full number (let say x)
- keep removing last digit (x/10)
- check whether current prefix exists
The first match gives the longest common prefix for that number.

_Explanation source: [original post](https://leetcode.com/problems/find-the-length-of-the-longest-common-prefix/solutions/8282411/)_

```python
class Solution3043_FindTheLengthOfTheLongestCommonPrefix_Approach3:
    def digits(self, x):
        cnt = 0
        while x > 0:
            cnt += 1
            x //= 10
        return cnt

    def longestCommonPrefix(self, arr1: List[int], arr2: List[int]) -> int:
        prefixes = set()

        # storing all prefixes of arr1
        for num in arr1:
            x = num
            while x > 0:
                prefixes.add(x)
                x //= 10

        ans = 0

        # check prefixes of arr2 numbers
        for num in arr2:
            x = num
            len_ = self.digits(num)

            # checking from larger => smaller
            while x > 0:
                if x in prefixes:
                    ans = max(ans, len_)
                    # first match is the longest
                    # so we stop
                    break

                x //= 10
                len_ -= 1

        return ans
```
