[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #717 — 1-bit and 2-bit Characters (Python)

## 📖 Problem Statement

We have two special characters:

  * The first character can be represented by one bit `0`.
  * The second character can be represented by two bits (`10` or `11`).



Given a binary array `bits` that ends with `0`, return `true` if the last character must be a one-bit character.

**Example 1:**
    
    
    **Input:** bits = [1,0,0]
    **Output:** true
    **Explanation:** The only way to decode it is two-bit character and one-bit character.
    So the last character is one-bit character.
    

**Example 2:**
    
    
    **Input:** bits = [1,1,1,0]
    **Output:** false
    **Explanation:** The only way to decode it is two-bit character and two-bit character.
    So the last character is not one-bit character.
    

**Constraints:**

  * `1 <= bits.length <= 1000`
  * `bits[i]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0717_Problem1BitAnd2BitCharacters_Approach1_test.py`](../../../../../../test/python/arrays/lc_0717_1_bit_and_2_bit_characters/Solution0717_Problem1BitAnd2BitCharacters_Approach1_test.py) · [`Solution0717_Problem1BitAnd2BitCharacters_Approach2_test.py`](../../../../../../test/python/arrays/lc_0717_1_bit_and_2_bit_characters/Solution0717_Problem1BitAnd2BitCharacters_Approach2_test.py) · [`Solution0717_Problem1BitAnd2BitCharacters_Approach3_test.py`](../../../../../../test/python/arrays/lc_0717_1_bit_and_2_bit_characters/Solution0717_Problem1BitAnd2BitCharacters_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0717_Problem1BitAnd2BitCharacters_Approach1.py`](./Solution0717_Problem1BitAnd2BitCharacters_Approach1.py)

```python
class Solution0717_Problem1BitAnd2BitCharacters_Approach1(object):
    def isOneBitCharacter(self, bits):
        i = 0
        while i < len(bits) - 1:
            i += bits[i] + 1
        return i == len(bits) - 1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0717_Problem1BitAnd2BitCharacters_Approach2.py`](./Solution0717_Problem1BitAnd2BitCharacters_Approach2.py)

```python
class Solution0717_Problem1BitAnd2BitCharacters_Approach2(object):
    def isOneBitCharacter(self, bits):
        parity = bits.pop()
        while bits and bits.pop(): parity ^= 1
        return parity == 0
```

### 🐍 Python 3: understanding then solved-> 1-liner|beats 100% — [`Solution0717_Problem1BitAnd2BitCharacters_Approach3.py`](./Solution0717_Problem1BitAnd2BitCharacters_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It took me more than 10 minutes to understand what the question wants.

In fact, there are only 3 valid segments, i.e. "0", "10", "11", in the input `bits`. The question wants to know whether the last valid segment is "0".

Implementation: C, C++, Python, Java, Rust
Add a C++ greedy 1-liner
**Approach**

<!-- Describe your approach to solving the problem. -->
The coding needs below 2 mins.
1. let `n=|bits|`
2. let `i=0`
3. Proceed the loop

4. Add Python code without branches.
5. Add C code
6. Add Java code
7. Add Rust code
8. Thanks to @nodeforce, add a Greedy C++ 1-liner in which `std::find` with reverse iterator is in use.
**Real RUN for testcase**

For better understanding what the question really wants, let's consider the following custome testcase `bits=[1,0,0,1,1,0,1,0, 0, 1, 1, 0, 0]`
The valid segments received are in following

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C C++ Python Java  Rust 0ms**

**C++ Greedy 1-liner|0ms**

_Explanation source: [original post](https://leetcode.com/problems/1-bit-and-2-bit-characters/solutions/7356289/)_

```python
class Solution0717_Problem1BitAnd2BitCharacters_Approach3:
    def isOneBitCharacter(self, bits: List[int]) -> bool:
        n, i=len(bits), 0
        while i<n-1:
            i+=1+(bits[i]==1)
        return i==n-1
```
