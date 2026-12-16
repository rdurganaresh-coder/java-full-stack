[← Back to Strings](../../README.md)

# 🧩 #1374 — Generate a String With Characters That Have Odd Counts (Python)

## 📖 Problem Statement

Given an integer `n`, _return a string with`n` characters such that each character in such string occurs **an odd number of times**_.

The returned string must contain only lowercase English letters. If there are multiples valid strings, return **any** of them. 

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** "pppz"
    **Explanation:** "pppz" is a valid string since the character 'p' occurs three times and the character 'z' occurs once. Note that there are many other valid strings such as "ohhh" and "love".
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** "xy"
    **Explanation:** "xy" is a valid string since the characters 'x' and 'y' occur once. Note that there are many other valid strings such as "ag" and "ur".
    

**Example 3:**
    
    
    **Input:** n = 7
    **Output:** "holasss"
    

**Constraints:**

  * `1 <= n <= 500`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach1_test.py`](../../../../../../test/python/strings/lc_1374_generate_a_string_with_characters_that_have_odd_counts/Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach1_test.py) · [`Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2_test.py`](../../../../../../test/python/strings/lc_1374_generate_a_string_with_characters_that_have_odd_counts/Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach1.py`](./Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to generate a string of length n where the frequency of every character is odd. The simplest approach is to use mostly one character and adjust for parity. If n is odd, we can use a single character repeated n times (frequency n, which is odd). If n is even, we need to use n-1 of one character and 1 of another to ensure both frequencies are odd.

**Approach**

We'll use a parity-based character allocation strategy:
1. **Parity check**: Determine if n is even or odd
2. **Odd case**: Use single character 'a' repeated n times (frequency = n, which is odd)
3. **Even case**: Use 'a' repeated n-1 times and add one 'b' (both frequencies are odd)
4. **Frequency guarantee**: This ensures all character frequencies are odd numbers
5. **String construction**: Build the result using repetition and concatenation

This approach guarantees the odd frequency requirement with minimal character variety.

**Complexity**

- Time complexity: $$O(n)$$
  String concatenation and repetition operations are proportional to the string length.

- Space complexity: $$O(n)$$
  We create a string of length n to store the result.

**Code (My Initial Approach)**

_Explanation source: [original post](https://leetcode.com/problems/generate-a-string-with-characters-that-have-odd-counts/solutions/7250150/)_

```python
class Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach1:
    def generateTheString(self, n: int) -> str:
        s = ""
        if n % 2 == 0:
            s = "a" * (n-1) 
            s += "b"
        else:
            s = "a" * n

        return s
```

### 🐍 Python 2: Beats 100% users in Time complexity | Understandable Python Approach  — [`Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2.py`](./Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/generate-a-string-with-characters-that-have-odd-counts/solutions/6197553/)_

```python
class Solution1374_GenerateAStringWithCharactersThatHaveOddCounts_Approach2:
    def generateTheString(self, n: int) -> str:
        s=""
        if n%2==0:
            s='a'*(n-1)
            s+='b'
        else:
            s='a'*n
        return s
```
