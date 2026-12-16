<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1622 — Fancy Sequence

### *Trees & Tries · Math, Design, Segment Tree, Number Theory, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1622** | 🔴 Hard | Math, Design, Segment Tree, Number Theory, Fermat's Little Theorem | [`Solution1622_FancySequence_Approach1.java`](./Solution1622_FancySequence_Approach1.java) · [`Solution1622_FancySequence_Approach2.java`](./Solution1622_FancySequence_Approach2.java) · [`Solution1622_FancySequence_Approach3.java`](./Solution1622_FancySequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/fancy-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1622_FancySequence_Approach1.java`](./Solution1622_FancySequence_Approach1.java)

```java
import java.util.*;

public class Solution1622_FancySequence_Approach1 {
    class Fancy {
    
        static final int MOD = 1000000007;
        List<Integer> v;
        List<Integer> a;
        List<Integer> b;
    
        public Fancy() {
            v = new ArrayList<Integer>();
            a = new ArrayList<Integer>();
            b = new ArrayList<Integer>();
            a.add(1);
            b.add(0);
        }
    
        public void append(int val) {
            v.add(val);
            a.add(a.get(a.size() - 1));
            b.add(b.get(b.size() - 1));
        }
    
        public void addAll(int inc) {
            int bLastIndex = b.size() - 1;
            int bLast = b.get(bLastIndex);
            bLast = (bLast + inc) % MOD;
            b.set(bLastIndex, bLast);
        }
    
        public void multAll(int m) {
            int aLastIndex = a.size() - 1, bLastIndex = b.size() - 1;
            int aLast = (int) (((long) a.get(aLastIndex) * m) % MOD);
            a.set(aLastIndex, aLast);
            int bLast = (int) (((long) b.get(bLastIndex) * m) % MOD);
            b.set(bLastIndex, bLast);
        }
    
        public int getIndex(int idx) {
            if (idx >= v.size()) {
                return -1;
            }
            int ao = (int) (((long) inv(a.get(idx)) * a.get(a.size() - 1)) % MOD);
            int bo = (int) (((long) b.get(b.size() - 1) -
                    ((long) b.get(idx) * ao) % MOD +
                    MOD) %
                MOD);
            int ans = (int) (((((long) ao * v.get(idx)) % MOD) + bo) % MOD);
            return ans;
        }
    
        // fast exponentiation
        private int quickmul(int x, int y) {
            long ret = 1;
            long cur = x;
            while (y != 0) {
                if ((y & 1) != 0) {
                    ret = (ret * cur) % MOD;
                }
                cur = (cur * cur) % MOD;
                y >>= 1;
            }
            return (int) ret;
        }
    
        // multiplicative inverse
        private int inv(int x) {
            return quickmul(x, MOD - 2);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1622_FancySequence_Approach2.java`](./Solution1622_FancySequence_Approach2.java)

```java
import java.util.*;

public class Solution1622_FancySequence_Approach2 {
    class Fancy {
    
        static final int MOD = 1000000007;
        List<Integer> v;
        int a;
        int b;
    
        public Fancy() {
            v = new ArrayList<Integer>();
            a = 1;
            b = 0;
        }
    
        public void append(int val) {
            v.add((int) (((long) ((val - b + MOD) % MOD) * inv(a)) % MOD));
        }
    
        public void addAll(int inc) {
            b = (b + inc) % MOD;
        }
    
        public void multAll(int m) {
            a = (int) ((((long) a * m) % MOD));
            b = (int) ((((long) b * m) % MOD));
        }
    
        public int getIndex(int idx) {
            if (idx >= v.size()) {
                return -1;
            }
            int ans = (int) (((((long) a * v.get(idx)) % MOD) + b) % MOD);
            return ans;
        }
    
        // fast exponentiation
        private int quickmul(int x, int y) {
            long ret = 1;
            long cur = x;
            while (y != 0) {
                if ((y & 1) != 0) {
                    ret = (ret * cur) % MOD;
                }
                cur = (cur * cur) % MOD;
                y >>= 1;
            }
            return (int) ret;
        }
    
        // multiplicative inverse
        private int inv(int x) {
            return quickmul(x, MOD - 2);
        }
    }
}
```

### 💡 Approach 3: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS  — [`Solution1622_FancySequence_Approach3.java`](./Solution1622_FancySequence_Approach3.java)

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

```java
import java.util.*;

public class Solution1622_FancySequence_Approach3 {
    class Fancy {
        private static final int MOD = 1000000007;
        private ArrayList<Long> val;  
        private long a, b;   
    
        public Fancy() {
            val = new ArrayList<>(); 
            a = 1;
            b = 0;
        }
    
        private long modPow(long x, long y, long mod) {
            long res = 1;
            x = x % mod;
            while (y > 0) {
                if (y % 2 == 1) {
                    res = (res * x) % mod;
                }
                y = y / 2;
                x = (x * x) % mod;
            }
            return res;
        }
    
        public void append(int val) {
            long x = (val - b + MOD) % MOD;
            this.val.add((x * modPow(a, MOD - 2, MOD)) % MOD);  
        }
    
        public void addAll(int inc) {
            b = (b + inc) % MOD;
        }
    
        public void multAll(int m) {
            a = (a * m) % MOD;
            b = (b * m) % MOD;
        }
    
        public int getIndex(int idx) {
            if (idx >= val.size()) return -1; 
            return (int)((a * val.get(idx) + b) % MOD);
        }
    }
    
    /**
     * Your Fancy object will be instantiated and called as such:
     * Fancy obj = new Fancy();
     * obj.append(val);
     * obj.addAll(inc);
     * obj.multAll(m);
     * int param_4 = obj.getIndex(idx);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1622_FancySequence_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1622_fancy_sequence/java/Solution1622_FancySequence_Approach1Test.java)
- [`Solution1622_FancySequence_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1622_fancy_sequence/java/Solution1622_FancySequence_Approach2Test.java)
- [`Solution1622_FancySequence_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1622_fancy_sequence/java/Solution1622_FancySequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
