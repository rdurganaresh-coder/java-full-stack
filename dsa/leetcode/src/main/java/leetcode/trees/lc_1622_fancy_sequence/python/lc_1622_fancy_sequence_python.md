[← Back to Trees & Tries](../../README.md)

# 🧩 #1622 — Fancy Sequence (Python)

## 📖 Problem Statement

Write an API that generates fancy sequences using the `append`, `addAll`, and `multAll` operations.

Implement the `Fancy` class:

  * `Fancy()` Initializes the object with an empty sequence.
  * `void append(val)` Appends an integer `val` to the end of the sequence.
  * `void addAll(inc)` Increments all existing values in the sequence by an integer `inc`.
  * `void multAll(m)` Multiplies all existing values in the sequence by an integer `m`.
  * `int getIndex(idx)` Gets the current value at index `idx` (0-indexed) of the sequence **modulo** `10^9 + 7`. If the index is greater or equal than the length of the sequence, return `-1`.



**Example 1:**
    
    
    **Input**
    ["Fancy", "append", "addAll", "append", "multAll", "getIndex", "addAll", "append", "multAll", "getIndex", "getIndex", "getIndex"]
    [[], [2], [3], [7], [2], [0], [3], [10], [2], [0], [1], [2]]
    **Output**
    [null, null, null, null, null, 10, null, null, null, 26, 34, 20]
    
    **Explanation**
    Fancy fancy = new Fancy();
    fancy.append(2);   // fancy sequence: [2]
    fancy.addAll(3);   // fancy sequence: [2+3] -> [5]
    fancy.append(7);   // fancy sequence: [5, 7]
    fancy.multAll(2);  // fancy sequence: [5*2, 7*2] -> [10, 14]
    fancy.getIndex(0); // return 10
    fancy.addAll(3);   // fancy sequence: [10+3, 14+3] -> [13, 17]
    fancy.append(10);  // fancy sequence: [13, 17, 10]
    fancy.multAll(2);  // fancy sequence: [13*2, 17*2, 10*2] -> [26, 34, 20]
    fancy.getIndex(0); // return 26
    fancy.getIndex(1); // return 34
    fancy.getIndex(2); // return 20
    

**Constraints:**

  * `1 <= val, inc, m <= 100`
  * `0 <= idx <= 10^5`
  * At most `10^5` calls total will be made to `append`, `addAll`, `multAll`, and `getIndex`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1622_FancySequence_Approach1_test.py`](../../../../../../test/python/trees/lc_1622_fancy_sequence/Solution1622_FancySequence_Approach1_test.py) · [`Solution1622_FancySequence_Approach2_test.py`](../../../../../../test/python/trees/lc_1622_fancy_sequence/Solution1622_FancySequence_Approach2_test.py) · [`Solution1622_FancySequence_Approach3_test.py`](../../../../../../test/python/trees/lc_1622_fancy_sequence/Solution1622_FancySequence_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1622_FancySequence_Approach1.py`](./Solution1622_FancySequence_Approach1.py)

```python
class Fancy:

    def __init__(self):
        self.mod = 10**9 + 7
        self.v = list()
        self.a = [1]
        self.b = [0]

    # fast exponentiation
    def quickmul(self, x: int, y: int) -> int:
        return pow(x, y, self.mod)

    # multiplicative inverse
    def inv(self, x: int) -> int:
        return self.quickmul(x, self.mod - 2)

    def append(self, val: int) -> None:
        self.v.append(val)
        self.a.append(self.a[-1])
        self.b.append(self.b[-1])

    def addAll(self, inc: int) -> None:
        self.b[-1] = (self.b[-1] + inc) % self.mod

    def multAll(self, m: int) -> None:
        self.a[-1] = self.a[-1] * m % self.mod
        self.b[-1] = self.b[-1] * m % self.mod

    def getIndex(self, idx: int) -> int:
        if idx >= len(self.v):
            return -1
        ao = self.inv(self.a[idx]) * self.a[-1]
        bo = self.b[-1] - self.b[idx] * ao
        ans = (ao * self.v[idx] + bo) % self.mod
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1622_FancySequence_Approach2.py`](./Solution1622_FancySequence_Approach2.py)

```python
class Fancy:

    def __init__(self):
        self.mod = 10**9 + 7
        self.v = list()
        self.a = 1
        self.b = 0

    # fast exponentiation
    def quickmul(self, x: int, y: int) -> int:
        return pow(x, y, self.mod)

    # multiplicative inverse
    def inv(self, x: int) -> int:
        return self.quickmul(x, self.mod - 2)

    def append(self, val: int) -> None:
        self.v.append((val - self.b) * self.inv(self.a) % self.mod)

    def addAll(self, inc: int) -> None:
        self.b = (self.b + inc) % self.mod

    def multAll(self, m: int) -> None:
        self.a = self.a * m % self.mod
        self.b = self.b * m % self.mod

    def getIndex(self, idx: int) -> int:
        if idx >= len(self.v):
            return -1
        return (self.a * self.v[idx] + self.b) % self.mod
```

### 🐍 Python 3: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution1622_FancySequence_Approach3.py`](./Solution1622_FancySequence_Approach3.py)

#### 📝 Explanation

**Intuition**

The goal is to create a sequence that allows for efficient updates and queries. The sequence supports the following operations:
1. **Append**: Appends a value to the sequence.
2. **Add All**: Adds an increment to all elements in the sequence.
3. **Multiply All**: Multiplies all elements by a given factor.
4. **Get Index**: Retrieves the value at a specific index, adjusted by previous operations.

We will use **modular arithmetic** to ensure that values do not overflow. The sequence is designed to handle large numbers efficiently using modular inverse and fast power calculation (modular exponentiation).

**Approach**

The operations are optimized by tracking a global multiplier (`a`) and a global increment (`b`). These variables represent the combined effects of all previous `addAll` and `multAll` operations.

- **`append(val)`**: When a new value is appended, it is adjusted using the global increment `b` and the modular inverse of the global multiplier `a`.
- **`addAll(inc)`**: This operation adds `inc` to the global increment `b`, which will affect all subsequent operations.
- **`multAll(m)`**: This operation multiplies all values by `m` by updating both the global multiplier `a` and the global increment `b`.
- **`getIndex(idx)`**: This operation retrieves the value at the specified index, adjusted by both the global multiplier and increment.

**Helper Methods**

- **Modular Exponentiation**: Efficiently computes `x^y % mod` using exponentiation by squaring.
- **Modular Inverse**: Computes the inverse of `a` modulo `MOD` using Fermat's Little Theorem, which states that `a^(MOD-2) % MOD` is the modular inverse of `a` when `MOD` is prime.

**Complexity**

- **Time Complexity**:
  - **`append(val)`**: \(O(1)\)
  - **`addAll(inc)` and `multAll(m)`**: \(O(1)\)
  - **`getIndex(idx)`**: \(O(1)\)
  - **`modPow(x, y, mod)`**: \(O(\log y)\), where `y` is the exponent in the modular exponentiation.

- **Space Complexity**: \(O(n)\), where `n` is the number of values appended.

_Explanation source: [original post](https://leetcode.com/problems/fancy-sequence/solutions/7648806/)_

```python
class Fancy:

    def __init__(self):
        self.mod = 10**9 + 7  
        self.val = []  
        self.a = 1  
        self.b = 0  

    def append(self, val: int) -> None:
        x = (val - self.b + self.mod) % self.mod
        self.val.append(x * pow(self.a, self.mod - 2, self.mod) % self.mod)

    def addAll(self, inc: int) -> None:
        self.b = (self.b + inc) % self.mod

    def multAll(self, m: int) -> None:
        self.a = (self.a * m) % self.mod
        self.b = (self.b * m) % self.mod

    def getIndex(self, idx: int) -> int:
        if idx >= len(self.val):
            return -1  
        return (self.a * self.val[idx] + self.b) % self.mod

# Your Fancy object will be instantiated and called as such:
# obj = Fancy()
# obj.append(val)
# obj.addAll(inc)
# obj.multAll(m)
# param_4 = obj.getIndex(idx)
```
