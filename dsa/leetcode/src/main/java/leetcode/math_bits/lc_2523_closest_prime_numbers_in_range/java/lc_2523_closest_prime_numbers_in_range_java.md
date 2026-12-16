<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2523 — Closest Prime Numbers in Range

### *Bit Manipulation & Math · Math, Number Theory, Primality Test, Sieve Theory, Prime Number Sieve*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2523** | 🟡 Medium | Math, Number Theory, Primality Test, Sieve Theory, Prime Number Sieve | [`Solution2523_ClosestPrimeNumbersInRange_Approach1.java`](./Solution2523_ClosestPrimeNumbersInRange_Approach1.java) · [`Solution2523_ClosestPrimeNumbersInRange_Approach2.java`](./Solution2523_ClosestPrimeNumbersInRange_Approach2.java) · [`Solution2523_ClosestPrimeNumbersInRange_Approach3.java`](./Solution2523_ClosestPrimeNumbersInRange_Approach3.java) | [Open Problem](https://leetcode.com/problems/closest-prime-numbers-in-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two positive integers `left` and `right`, find the two integers `num1` and `num2` such that:

  * `left <= num1 < num2 <= right `.
  * Both `num1` and `num2` are prime numbers.
  * `num2 - num1` is the **minimum** amongst all other pairs satisfying the above conditions.



Return the positive integer array `ans = [num1, num2]`. If there are multiple pairs satisfying these conditions, return the one with the **smallest** `num1` value. If no such numbers exist, return `[-1, -1]`_._

**Example 1:**
    
    
    **Input:** left = 10, right = 19
    **Output:** [11,13]
    **Explanation:** The prime numbers between 10 and 19 are 11, 13, 17, and 19.
    The closest gap between any pair is 2, which can be achieved by [11,13] or [17,19].
    Since 11 is smaller than 17, we return the first pair.
    

**Example 2:**
    
    
    **Input:** left = 4, right = 6
    **Output:** [-1,-1]
    **Explanation:** There exists only one prime number in the given range, so the conditions cannot be satisfied.
    

**Constraints:**

  * `1 <= left <= right <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2523_ClosestPrimeNumbersInRange_Approach1.java`](./Solution2523_ClosestPrimeNumbersInRange_Approach1.java)

```java
import java.util.*;

public class Solution2523_ClosestPrimeNumbersInRange_Approach1 {

    public int[] closestPrimes(int left, int right) {
        // Step 1: Get all prime numbers up to 'right' using sieve
        int[] sieveArray = sieve(right);

        List<Integer> primeNumbers = new ArrayList<>(); // Store all primes in the range [left, right]
        for (int num = left; num <= right; num++) {
            // If number is prime add to the primeNumbers list
            if (sieveArray[num] == 1) {
                primeNumbers.add(num);
            }
        }

        // Step 2: Find the closest prime pair
        if (primeNumbers.size() < 2) return new int[] { -1, -1 }; // Less than two primes available

        int minDifference = Integer.MAX_VALUE;
        int[] closestPair = new int[2];
        // setting initial values
        Arrays.fill(closestPair, -1);

        for (int index = 1; index < primeNumbers.size(); index++) {
            int difference =
                primeNumbers.get(index) - primeNumbers.get(index - 1);
            if (difference < minDifference) {
                minDifference = difference;
                closestPair[0] = primeNumbers.get(index - 1);
                closestPair[1] = primeNumbers.get(index);
            }
        }

        return closestPair;
    }

    private int[] sieve(int upperLimit) {
        // Initiate an int array to mark prime numbers (1 = prime, else it's not)
        int[] sieve = new int[upperLimit + 1];
        // Assuming all numbers as prime initially
        Arrays.fill(sieve, 1);

        // 0 and 1 are not prime
        sieve[0] = 0;
        sieve[1] = 0;

        for (int number = 2; number * number <= upperLimit; number++) {
            if (sieve[number] == 1) {
                // Mark all multiples of 'number' as non-prime
                for (
                    int multiple = number * number;
                    multiple <= upperLimit;
                    multiple += number
                ) {
                    sieve[multiple] = 0;
                }
            }
        }
        return sieve;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2523_ClosestPrimeNumbersInRange_Approach2.java`](./Solution2523_ClosestPrimeNumbersInRange_Approach2.java)

```java
import java.util.*;

public class Solution2523_ClosestPrimeNumbersInRange_Approach2 {

    public int[] closestPrimes(int left, int right) {
        // Step 1: Handle special (2, 3) case
        if (left <= 2 && right >= 3)
            return new int[] {2, 3};

        int prevPrime = -1, closestA = -1, closestB = -1;
        int minDifference = (int) 1e6;

        // Step 2: Iterate and find primes
        for (int candidate = left; candidate <= right; candidate++) {
            if (isPrime(candidate)) {
                if (prevPrime != -1) {
                    int difference = candidate - prevPrime;
                    if (difference < minDifference) {
                        minDifference = difference;
                        closestA = prevPrime;
                        closestB = candidate;
                    }
                    // Twin prime optimization
                    if (difference == 2)
                        return new int[] {prevPrime, candidate};
                }
                prevPrime = candidate;
            }
        }

        // Step 3: Return result
        return new int[] {closestA, closestB};
    }

    private boolean isPrime(int number) {
        if (number < 2) return false;
        if (number == 2 || number == 3) return true;
        if (number % 2 == 0) return false;
        for (int divisor = 3; divisor * divisor <= number; divisor += 2) {
            if (number % divisor == 0) return false;
        }
        return true;
    }
}
```

### 💡 Approach 3: ✔️ Sieve of Eratosthenes & Faster Brute-force | Python | C++ | Java | JS  | C# | Go — [`Solution2523_ClosestPrimeNumbersInRange_Approach3.java`](./Solution2523_ClosestPrimeNumbersInRange_Approach3.java)

#### 📝 Explanation

---

---

**📚 Solution 1**

**Explanation**

This solution uses the **Sieve of Eratosthenes**, which is much more efficient for finding prime numbers in a range:
1. **Sieve of Eratosthenes Implementation:**
    - Create a boolean array `sieve` of size `right+1`, initially all set to True
    - For each number i starting from 2 up to `sqrt(right)`: If `i` is prime (`sieve[i]` is True), mark all its multiples as non-prime
    - After the sieve operation, `sieve[i]` is True if and only if `i` is prime

2. **Collecting Primes:**
    - We collect all numbers in the range `[left, right]` that are marked as prime in our sieve
3. **Finding the Closest Pair:**
    - Iterate through **consecutive pairs** of primes to find the minimum gap
    - If we find a pair with a smaller gap, update our result

**Complexity**

- **Time complexity:** `O(right * log(log(right)))`

- **Space complexity:** `O(right)`

**📚 Solution 2 (Faster Brute-force)**

**Prime Checking Function:** implemented `is_prime` function that efficiently checks if a number is prime by:
  - Handling base cases (1 is not prime, 2 and 3 are prime)
  - Quickly checking divisibility by 2 and 3
  - Using the `6k±1` optimization to check other potential divisors

**Complexity**

  - **Time Complexity:** `O(right * sqrt(right))`
  - **Space Complexity:** `O(number of primes)`

---

_Explanation source: [original post](https://leetcode.com/problems/closest-prime-numbers-in-range/solutions/6507037/)_

```java
import java.util.*;

public class Solution2523_ClosestPrimeNumbersInRange_Approach3 {
    public int[] closestPrimes(int left, int right) {
        boolean[] sieve = new boolean[right + 1];
        Arrays.fill(sieve, true);
        sieve[0] = sieve[1] = false;
        
        for (int i = 2; i * i <= right; i++) {
            if (sieve[i]) {
                for (int j = i * i; j <= right; j += i) {
                    sieve[j] = false;
                }
            }
        }
        
        List<Integer> primes = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            if (sieve[i]) {
                primes.add(i);
            }
        }
        
        if (primes.size() < 2) {
            return new int[]{-1, -1};
        }
        
        int minGap = Integer.MAX_VALUE;
        int[] result = {-1, -1};
        
        for (int i = 1; i < primes.size(); i++) {
            int gap = primes.get(i) - primes.get(i - 1);
            if (gap < minGap) {
                minGap = gap;
                result[0] = primes.get(i - 1);
                result[1] = primes.get(i);
            }
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2523_ClosestPrimeNumbersInRange_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2523_closest_prime_numbers_in_range/java/Solution2523_ClosestPrimeNumbersInRange_Approach1Test.java)
- [`Solution2523_ClosestPrimeNumbersInRange_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2523_closest_prime_numbers_in_range/java/Solution2523_ClosestPrimeNumbersInRange_Approach2Test.java)
- [`Solution2523_ClosestPrimeNumbersInRange_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2523_closest_prime_numbers_in_range/java/Solution2523_ClosestPrimeNumbersInRange_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
