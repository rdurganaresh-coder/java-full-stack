<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #762 — Prime Number of Set Bits in Binary Representation

### *Bit Manipulation & Math · Math, Bit Manipulation, Primality Test*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#762** | 🟢 Easy | Math, Bit Manipulation, Primality Test | [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1.java`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1.java) · [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2.java`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2.java) · [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3.java`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3.java) | [Open Problem](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `left` and `right`, return _the**count** of numbers in the **inclusive** range _`[left, right]`_having a**prime number of set bits** in their binary representation_.

Recall that the **number of set bits** an integer has is the number of `1`'s present when written in binary.

  * For example, `21` written in binary is `10101`, which has `3` set bits.



**Example 1:**
    
    
    **Input:** left = 6, right = 10
    **Output:** 4
    **Explanation:**
    6  -> 110 (2 set bits, 2 is prime)
    7  -> 111 (3 set bits, 3 is prime)
    8  -> 1000 (1 set bit, 1 is not prime)
    9  -> 1001 (2 set bits, 2 is prime)
    10 -> 1010 (2 set bits, 2 is prime)
    4 numbers have a prime number of set bits.
    

**Example 2:**
    
    
    **Input:** left = 10, right = 15
    **Output:** 5
    **Explanation:**
    10 -> 1010 (2 set bits, 2 is prime)
    11 -> 1011 (3 set bits, 3 is prime)
    12 -> 1100 (2 set bits, 2 is prime)
    13 -> 1101 (3 set bits, 3 is prime)
    14 -> 1110 (3 set bits, 3 is prime)
    15 -> 1111 (4 set bits, 4 is not prime)
    5 numbers have a prime number of set bits.
    

**Constraints:**

  * `1 <= left <= right <= 10^6`
  * `0 <= right - left <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1.java`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We're given two integers, `left` and `right`, and we need to count how many numbers in that range have a prime number of `1`s in their binary form. For example, the number 6 in binary is `110` — that's two `1`s, and 2 is prime, so it counts. The number 8 is `1000` — that's one `1`, and 1 isn't prime, so it doesn't count.

**Key Insight:** The range can be up to 10,000 numbers, and each number can be as large as 1,000,000. The largest possible number of `1`s in a 20-bit number is 20, so we only need to know which numbers from 0 to 20 are prime.

---

The magic number `665772` is actually a bitmask. In binary, it's `10100010100010101100` — and if you look closely, the `1`s are exactly at the prime positions: 2, 3, 5, 7, 11, 13, 17, 19. So checking if a number is prime becomes as simple as shifting this mask and looking at the last bit.

---

**EXAMPLES OF WORK**

**💠 **Example 1:** `left = 6, right = 10`**

**Analysis:**
- 6 → `110` (2 bits, 2 is prime) ✓
- 7 → `111` (3 bits, 3 is prime) ✓
- 8 → `1000` (1 bit, 1 not prime) ✗
- 9 → `1001` (2 bits, 2 is prime) ✓
- 10 → `1010` (2 bits, 2 is prime) ✓

**Result:** 4 numbers

**💠 **Example 2:** `left = 10, right = 15`**

**Analysis:**
- 10 → `1010` (2 bits) ✓
- 11 → `1011` (3 bits) ✓
- 12 → `1100` (2 bits) ✓
- 13 → `1101` (3 bits) ✓
- 14 → `1110` (3 bits) ✓
- 15 → `1111` (4 bits, 4 not prime) ✗

**Result:** 5 numbers

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SETTING UP THE COUNTER</span>**

**What's happening here:**
- We initialize a counter to keep track of how many numbers pass our prime-bit test
- Simple and straightforward — we'll add 1 for each number that qualifies

---

**<span style="color:#1E90FF">STEP 2: THE CLEVER LOOP</span>**

**What's happening here:**
- `Integer.bitCount(L)` — this built-in method counts how many `1`s are in the binary representation of `L`. For 6 (`110`), it returns 2. For 7 (`111`), it returns 3. For 8 (`1000`), it returns 1.
- `665772 >> ...` — we take our special bitmask and shift it right by that number of bits. So if we have 2 set bits, we shift right by 2 positions.
- `& 1` — after shifting, we look at the last bit (the one that's now in position 0). If it's 1, the number of set bits is prime; if it's 0, it's not.
- `count += ...` — we add either 1 (if prime) or 0 (if not) to our total
- `L++` — move to the next number

**Why 665772?** Let me break it down:
- Prime numbers up to 20: 2, 3, 5, 7, 11, 13, 17, 19
- In binary, if we mark these positions with 1 and others with 0, we get:
  Position 19 down to 0: `10100010100010101100`
- Convert that binary to decimal: 2¹⁹ + 2¹⁷ + 2¹³ + 2¹¹ + 2⁷ + 2⁵ + 2³ + 2² = 524288 + 131072 + 8192 + 2048 + 128 + 32 + 8 + 4 = 665772

**The trick:** Instead of checking "is this number prime?" for every possible bit count, we just look it up in this precomputed bitmask. It's like having a tiny lookup table packed into a single integer.

---

**<span style="color:#1E90FF">STEP 3: RETURNING THE ANSWER</span>**

**What's happening here:**
- After checking every number from `L` to `R`, we return the accumulated count
- This is our answer — how many numbers in the range have a prime number of set bits

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **in-memory db**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/solutions/7595985/)_

```java
import java.util.*;

public class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1 {
    public int countPrimeSetBits(int L, int R) {
        int count = 0;  // → This will store our final answer
}
```

### 💡 Approach 2: 🌟 3ms | Beats 72.17% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2.java`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

Here is how I solved it step by step:

1. I created a set of small prime numbers (only up to 20).
2. I initialized a counter `ans = 0`.
3. I looped from `left` to `right`.
4. For each number:

   * I counted its set bits.
   * If the count is present in my prime set, I incremented `ans`.
5. Finally, I returned `ans`.

To count set bits efficiently:

* In C++ I used `__builtin_popcount()`
* In Java I used `Integer.bitCount()`
* In Python I used `bin(x).count('1')`
* In JavaScript I converted to binary string
* In Go I used `bits.OnesCount()`

Since the range difference is at most `10^4`, this is very efficient.

---

_Explanation source: [original post](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/solutions/7595630/)_

```java
import java.util.*;

public class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2 {
    public int countPrimeSetBits(int left, int right) {
        int[] primes = {2,3,5,7,11,13,17,19};
        java.util.Set<Integer> primeSet = new java.util.HashSet<>();
        
        for(int p : primes) {
            primeSet.add(p);
        }
        
        int ans = 0;
        
        for(int num = left; num <= right; num++) {
            int setBits = Integer.bitCount(num);
            
            if(primeSet.contains(setBits)) {
                ans++;
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Iterative Solution | Beginner Friendly | 100% beat — [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3.java`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- We are given a range [left, right].

- For every number in this range:

    - Convert it to binary.

    - Count how many 1s are present (set bits).

    - Check if that count is a prime number.

    - If yes → increase answer.
**Approach**

<!-- Describe your approach to solving the problem. -->
Step 1:  Loop from left to right.

Step 2:  Count number of set bits in each number.

Step 3: If set bits ∈ {2,3,5,7,11,13,17,19}
→ increment answer.

Step 4: Return answer.
**Complexity**

- Time complexity : **O(n<sup>2</sup>)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/solutions/7595411/)_

```java
import java.util.*;

public class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3 {
    public int countSetBits(int n){
        int count = 0;
        while(n>0){
            int rem = n%2;
            count += rem;
            n /= 2;
        }
        return count;
    }
    public boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n%i == 0) return false;
        }
        return true;
    }
    public int countPrimeSetBits(int left, int right) {
        int count = 0;
        for(int i=left; i<=right; i++){
            int num = countSetBits(i);
            if(isPrime(num)) count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0762_prime_number_of_set_bits_in_binary_representation/java/Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1Test.java)
- [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0762_prime_number_of_set_bits_in_binary_representation/java/Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2Test.java)
- [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0762_prime_number_of_set_bits_in_binary_representation/java/Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
