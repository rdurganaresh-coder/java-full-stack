<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1175 — Prime Arrangements

### *Bit Manipulation & Math · Math, Primality Test, Sieve Theory, Prime Number Sieve*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1175** | 🟢 Easy | Math, Primality Test, Sieve Theory, Prime Number Sieve | [`Solution1175_PrimeArrangements_Approach1.java`](./Solution1175_PrimeArrangements_Approach1.java) · [`Solution1175_PrimeArrangements_Approach2.java`](./Solution1175_PrimeArrangements_Approach2.java) | [Open Problem](https://leetcode.com/problems/prime-arrangements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Return the number of permutations of 1 to `n` so that prime numbers are at prime indices (1-indexed.)

_(Recall that an integer is prime if and only if it is greater than 1, and cannot be written as a product of two positive integers both smaller than it.)_

Since the answer may be large, return the answer **modulo`10^9 + 7`**.

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 12
    **Explanation:** For example [1,2,5,4,3] is a valid permutation, but [5,2,3,4,1] is not because the prime number 5 is at index 1.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** 682289015
    

**Constraints:**

  * `1 <= n <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1:  👑 Learn Sieve of Eratosthenes || Beats 100% 0ms — [`Solution1175_PrimeArrangements_Approach1.java`](./Solution1175_PrimeArrangements_Approach1.java)

#### 📝 Explanation

**✅ ✨ Intuition — What’s This Doing? 🤔**

- ### Here’s the big idea:
   - For this problem, **prime numbers must sit in prime positions** and non-primes must sit in non-prime positions.
   - So you gotta figure out:
    - **How many primes** from `1` to `n`?
    - How many non-primes?

- ### To do that fast:
    - We use the classic **Sieve of Eratosthenes** to mark all primes up to `n`.
    - Then, for each `i` from `1` to `n`:
    - Keep a prefix count `pp[i]` → how many primes up to `i`?

- ### Once you have:
  - `x = number of primes`
  - `y = number of non-primes`
  - The total number of valid arrangements is `x! * y!`.

- ### The final trick:
  - Modulo `1_000_000_007` to avoid huge numbers.

---
**✅ 🔬 What is the Sieve of Eratosthenes? 🧹**

- The **Sieve of Eratosthenes** is one of the oldest, fastest ways to find **all prime numbers up to `n`**.
- Instead of checking each number one by one, you eliminate (or “sieve out”) the multiples of each prime.

---

**✅ 🧑‍🏫 How Does It Work?**

1️⃣ **Make an array**
   - Make a boolean array `isPrime[]` of size `n+1`.
   - Mark every number ≥ 2 as `true` (means “we *think* it’s prime”).

2️⃣ **Start with the first prime: 2**
   - It’s prime → so all multiples of 2 (4, 6, 8, ...) can’t be prime.
   - Mark `isPrime[4]`, `isPrime[6]`, `isPrime[8]` ... as `false`.

3️⃣ **Move to the next number**
   - If it’s still marked `true`, it’s prime!
   - Now mark all multiples of it as `false`.

4️⃣ **Repeat until √n**
   - You only need to mark multiples starting from `i*i` up to `n`.
   - Why? Because smaller multiples were already marked by smaller primes.

5️⃣ **When done**
   - All indices where `isPrime[i]` is `true` → are your primes!

---

**✅ ⚡ Example: Sieve Up to 10**

| Number | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 |
|--------|---|---|---|---|---|---|---|---|-----|
| Prime? | T | T | F | T | F | T | F | F | F  |

- So primes ≤ 10 are **[2, 3, 5, 7]**.

---

**✅ 🔍 How The Code Works — Step by Step 🧑‍🏫**

1️⃣ **Sieve**
   - already Discussed above

2️⃣ **Build Prefix Prime Count**
   - `pp[i]` = number of primes ≤ `i`.
   - If `i` is prime → `pp[i] = pp[i-1] + 1`
   - Else → `pp[i] = pp[i-1]`

3️⃣ **How Many Primes & Non-Primes**
   - `x = pp[n]`
   - `y = n - x`

4️⃣ **Multiply Factorials**
   - For primes → `x!`
   - For non-primes → `y!`
   - Final result = `(x! * y!) % mod`

---

**✅ Example Walkthrough 🔎**

**Input:** `n = 5`
Primes ≤ 5: [2, 3, 5] → 3 primes → 2 non-primes (1 & 4)

- Ways to arrange primes in prime spots: `3! = 6`
- Ways to arrange non-primes in non-prime spots: `2! = 2`

**Total:** `6 * 2 = 12`

---

**✅ 📊 Complexity**

- **Time:**
  - `O(n log log n)` for the sieve — super fast.
  - `O(n)` to build the prefix array.
  - `O(n)` to compute factorials.

- **Space:**
  - `O(n)` for the sieve & prefix array.

---

_Explanation source: [original post](https://leetcode.com/problems/prime-arrangements/solutions/6993544/)_

```java
import java.util.*;

public class Solution1175_PrimeArrangements_Approach1 {
    static boolean[] isPrime = sieve();
    static int[] prefixPrime = set();

    public static int numPrimeArrangements(int n) {
        int mod = 1_000_000_007;
        long proX = 1;
        long proY = 1;
        int x = prefixPrime[n];
        int y = n - x;

        for (int i = x; i > 1; i--) {
            proX = (proX * i) % mod;
        }
        for (int i = y; i > 1; i--) {
            proY = (proY * i) % mod;
        }
        return (int) ((proX * proY) % mod);
    }

    static boolean[] sieve() {
        boolean[] prime = new boolean[101];
        for (int i = 2; i <= 100; i++) prime[i] = true;

        for (int i = 2; i * i <= 100; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= 100; j += i) {
                    prime[j] = false;
                }
            }
        }
        return prime;
    }

    static int[] set() {
        int[] pp = new int[101];
        for (int i = 2; i <= 100; i++) {
            pp[i] = isPrime[i] ? pp[i - 1] + 1 : pp[i - 1];
        }
        return pp;
    }
}
```

### 💡 Approach 2: Prime Arrangements | Beats- 100% | — [`Solution1175_PrimeArrangements_Approach2.java`](./Solution1175_PrimeArrangements_Approach2.java)

#### 📝 Explanation

**Intuition**

We are given an array consisting of numbers from 1 to n.
We need to return the number of permutations of these numbers such that:
>All prime numbers appear only at prime indices (1-indexed).

Note:
- A number is called prime if it is greater than 1 and has no positive divisors other than 1 and itself.
**Approach**

1. Count how many prime numbers exist between `1` and `n` (inclusive).

2. In a valid arrangement:
   - All prime numbers must be placed at prime indices.

   -  So, the number of prime indices must equal the number of prime values to fill them.

3. The total number of valid arrangements is:

    > factorial(primeCount) × factorial(n - primeCount)

    Because we can permute the primes among the prime indices and non-primes among the non-prime indices.

4. Return the result modulo `10^9 + 7`.

**Complexity**

- Time complexity:
O(n * (n)^(1/2))

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/prime-arrangements/solutions/6919363/)_

```java
import java.util.*;

public class Solution1175_PrimeArrangements_Approach2 {
    public int numPrimeArrangements(int n) {
        int count=0;
        for(int i=2;i<=n;i++){
            if(isPrime(i)) count++;
        }
        long result=(fact(count)*fact(n-count))%1000000007;
        return (int) result;

    }

    public static boolean isPrime(int n){
        if(n==2 || n==3) return true;
        if(n%2==0 || n%3==0) return false;
        for(int i=5;i*i<=n;i+=6){
            if(n%i==0 || n%(i+2)==0) return false;
        }
        return true;
    }

    public static long fact(int n){
        long res=1;
        for(int i=2;i<=n;i++){
            res=(res*i)%1000000007;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1175_PrimeArrangements_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1175_prime_arrangements/java/Solution1175_PrimeArrangements_Approach1Test.java)
- [`Solution1175_PrimeArrangements_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1175_prime_arrangements/java/Solution1175_PrimeArrangements_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
