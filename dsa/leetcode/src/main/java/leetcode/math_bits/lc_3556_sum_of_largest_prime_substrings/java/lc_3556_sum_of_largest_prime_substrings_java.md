<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3556 — Sum of Largest Prime Substrings

### *Bit Manipulation & Math · Hash Table, Math, String, Sorting, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3556** | 🟡 Medium | Hash Table, Math, String, Sorting, Number Theory | [`Solution3556_SumOfLargestPrimeSubstrings_Approach1.java`](./Solution3556_SumOfLargestPrimeSubstrings_Approach1.java) · [`Solution3556_SumOfLargestPrimeSubstrings_Approach2.java`](./Solution3556_SumOfLargestPrimeSubstrings_Approach2.java) · [`Solution3556_SumOfLargestPrimeSubstrings_Approach3.java`](./Solution3556_SumOfLargestPrimeSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-largest-prime-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, find the sum of the **3 largest unique prime numbers** that can be formed using any of its** substrings**.

Return the **sum** of the three largest unique prime numbers that can be formed. If fewer than three exist, return the sum of **all** available primes. If no prime numbers can be formed, return 0.

**Note:** Each prime number should be counted only **once** , even if it appears in **multiple** substrings. Additionally, when converting a substring to an integer, any leading zeros are ignored.

**Example 1:**

**Input:** s = "12234"

**Output:** 1469

**Explanation:**

  * The unique prime numbers formed from the substrings of `"12234"` are 2, 3, 23, 223, and 1223.
  * The 3 largest primes are 1223, 223, and 23. Their sum is 1469.



**Example 2:**

**Input:** s = "111"

**Output:** 11

**Explanation:**

  * The unique prime number formed from the substrings of `"111"` is 11.
  * Since there is only one prime number, the sum is 11.



**Constraints:**

  * `1 <= s.length <= 10`
  * `s` consists of only digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Check all Substrings & Return 3 Largest [C++/Python/Java] — [`Solution3556_SumOfLargestPrimeSubstrings_Approach1.java`](./Solution3556_SumOfLargestPrimeSubstrings_Approach1.java)

#### 📝 Explanation

**🤔 How to Come Up With The Solution**

- The main observation here was to just look at the constraints.
- If the constraints would've been larger you could've used something like sieve / a better way to traverse the substrings but due to the constraints being low, we can just brute force our way through this problem.
---
**🚀 Approach**

- As the constraints here are too low, `s.length < 10`
- Therefore, we can just traverse all possible substrings which would take $$O(n^2)$$ = $$O(100)$$ time.
- Here `primes` is used to store the unique prime substrings possible.
- This is a simple 4 step code.
**1️⃣ Step 1 → Compute all substrings**

- This is used to simply check whether all the substrings in `s` are primes or not.

---
**2️⃣ Step 2 → Prime check**

- As there will be only 100 substrings in the worst case due to the low constraints, we can simply brute force this instead of using a sieve.

---
**3️⃣ Step 3 → Sort & Delete Duplicates**

- We sort the `primes` array and then remove duplicates from it as the problem statement states that we only need to consider **unique prime substrings**.
- The sorting is done as we need to return the sum of the **3 largest primes possible**.

---
**4️⃣ Step 4 → Return Sum**

- For the two cases of the number of primes :
    - **Number of primes < 3** : Return sum of all primes.
    - Else return sum of **3 largest primes**.

---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-largest-prime-substrings/solutions/6777711/)_

```java
import java.util.*;

public class Solution3556_SumOfLargestPrimeSubstrings_Approach1 {
    List<Long> primes = new ArrayList<>(primeSet);
    Collections.sort(primes);
}
```

### 💡 Approach 2: [Python3/C++/Java/Go] BruteForce - Simple Solution — [`Solution3556_SumOfLargestPrimeSubstrings_Approach2.java`](./Solution3556_SumOfLargestPrimeSubstrings_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
the constraint is very small -> Brute Force for all cases

**Approach**

<!-- Describe your approach to solving the problem. -->

The solution aims to find all unique prime numbers that can be formed from substrings of the input string `s`, and then sum the largest three of these primes.

---
**1. The `is_prime(num)` Function**

This is a helper function designed to determine if a given number `num` is prime.

* It first handles base cases:
    * Numbers less than or equal to 1 are not prime, so it returns `False`.
    * The numbers 2 and 3 are prime, so it returns `True` for these.
* Next, it includes an optimization:
    * If `num` is divisible by 2 or 3 (and isn't 2 or 3 itself), it cannot be prime, so it returns `False`. This check quickly eliminates many composite numbers.
* For numbers greater than 3, the function uses the property that all prime numbers can be expressed in the form $6k \pm 1$.
    * It initializes a variable `i` to 5.
    * It then enters a `while` loop that continues as long as `i * i <= num`. We only need to check for divisors up to the square root of `num`. If `num` has a divisor larger than its square root, it must also have a corresponding divisor smaller than its square root.
    * Inside the loop, it checks if `num` is divisible by `i` or by `i + 2`. If it is divisible by either, `num` is not prime, and the function returns `False`.
    * `i` is then incremented by 6 in each iteration, ensuring that the checks `num % i` and `num % (i + 2)` cover potential divisors of the form $6k \pm 1$ (e.g., 5 and 7, then 11 and 13, then 17 and 19, and so on).
* If the loop completes without finding any divisors, `num` is prime, and the function returns `True`.

---
**2. The `sumOfLargestPrimes(self, s: str)` Method**

This is the main method that orchestrates the process of finding prime numbers from substrings and summing them.

* It initializes an empty `set` called `primes`. A set is used to store the prime numbers found because sets automatically ensure that each prime number is stored only once, even if it's formed multiple times from different substrings.
* It gets the length of the input string `s` and stores it in `n`.

**Generating Numbers from Substrings and Checking Primality**

The core logic for finding primes involves iterating through all possible substrings of `s`, converting these substrings into integer values, and then using the `is_prime` helper function to check if they are prime. The provided solution generates numbers in a specific way:

* It uses a `for` loop where `i` ranges from `0` to `n-1`. The variable `i` represents the starting index of a substring.
* Inside this loop, a variable `c` is initialized with the integer value of the single character `s[i]`. For example, if `s[i]` is '7', `c` becomes 7.
* This single-digit number `c` is immediately checked for primality using `is_prime(c)`. If it's prime, it's added to the `primes` set.
* Then, a nested `for` loop starts, where `j` ranges from `i + 1` to `n-1`. This inner loop is responsible for extending the number `c` by appending subsequent digits from the string `s`.
    * In each iteration of this inner loop, `c` is updated: `c = c * 10 + int(s[j])`. This effectively takes the existing number `c`, shifts it one decimal place to the left (by multiplying by 10), and then adds the integer value of the next character `s[j]`. For instance, if `c` was 2 and `s[j]` is '3', `c` becomes $2 \times 10 + 3 = 23$.
    * This newly formed multi-digit number `c` is then checked for primality using `is_prime(c)`. If it's prime, it's added to the `primes` set.

This nested loop structure ensures that all contiguous substrings are effectively converted into numbers and checked. For example, if `s = "123"`:
1.  **`i = 0`** (`s[0] = '1'`):
    * `c = int('1') = 1`. `is_prime(1)` is false.
    * **Inner loop `j`**:
        * `j = 1` (`s[1] = '2'`): `c = 1 * 10 + int('2') = 12`. `is_prime(12)` is false.
        * `j = 2` (`s[2] = '3'`): `c = 12 * 10 + int('3') = 123`. `is_prime(123)` is false (it's $3 \times 41$).
2.  **`i = 1`** (`s[1] = '2'`):
    * `c = int('2') = 2`. `is_prime(2)` is true. `primes` gets 2.
    * **Inner loop `j`**:
        * `j = 2` (`s[2] = '3'`): `c = 2 * 10 + int('3') = 23`. `is_prime(23)` is true. `primes` gets 23.
3.  **`i = 2`** (`s[2] = '3'`):
    * `c = int('3') = 3`. `is_prime(3)` is true. `primes` gets 3.
    * Inner loop does not run.

The problem statement notes that "any leading zeros are ignored" when converting a substring to an integer. The method `c = c * 10 + int(s[j])` handles this naturally. If `s[i]` is '0', `c` starts as 0. If the next digit `s[j]` is '7', `c` becomes $0 \times 10 + 7 = 7$.

**Sorting and Summing the Primes**

Once all substrings have been processed and the `primes` set contains all unique prime numbers found:

* The set `primes` is converted into a list.
* This list is then sorted in descending order (largest to smallest) using `sorted(list(primes), reverse=True)`.
* A slice `[:3]` is taken from this sorted list. This operation retrieves:
    * The three largest prime numbers if there are three or more primes in the list.
    * All prime numbers if there are fewer than three (e.g., 0, 1, or 2 primes). For example, if the sorted list is `[11, 2]`, `[:3]` will result in `[11, 2]`. If the list is empty, `[:3]` results in an empty list.
* Finally, the `sum()` function is called on this slice.
    * If three or more primes were found, it sums the three largest.
    * If fewer than three primes were found, it sums all of them.
    * If no primes were found, the slice is an empty list, and `sum([])` correctly returns 0.

---
**Example Walkthrough (`s = "12234"`)**

1.  The `is_prime` function is available.
2.  `primes` is initialized as an empty set. `n` is 5.
3.  The loops proceed as described:
    * `i = 0` (`s[0] = '1'`):
        * `c = 1`. Not prime.
        * `c` becomes `12` (not prime), then `122` (not prime), then `1223` (prime, added to `primes`), then `12234` (not prime).
        * `primes = {1223}`
    * `i = 1` (`s[1] = '2'`):
        * `c = 2`. Prime, added to `primes`.
        * `c` becomes `22` (not prime), then `223` (prime, added to `primes`), then `2234` (not prime).
        * `primes = {1223, 2, 223}`
    * `i = 2` (`s[2] = '2'`):
        * `c = 2`. Prime (already in set).
        * `c` becomes `23` (prime, added to `primes`), then `234` (not prime).
        * `primes = {1223, 2, 223, 23}`
    * `i = 3` (`s[3] = '3'`):
        * `c = 3`. Prime, added to `primes`.
        * `c` becomes `34` (not prime).
        * `primes = {1223, 2, 223, 23, 3}`
    * `i = 4` (`s[4] = '4'`):
        * `c = 4`. Not prime.
        * Inner loop does not run.
4.  The final `primes` set is `{2, 3, 23, 223, 1223}`.
5.  Sorting and Summing:
    * `sorted(list(primes), reverse=True)` gives `[1223, 223, 23, 3, 2]`.
    * Slicing `[:3]` gives `[1223, 223, 23]`.
    * `sum([1223, 223, 23])` results in `1469`.

This matches the example output, demonstrating the solution correctly identifies the required primes and calculates their sum according to the problem's rules.

**Complexity**

- Time complexity: $$O(N^2)$$ with `N` is length of `s`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N^2)$$ with `N` is length of `s`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-largest-prime-substrings/solutions/6777073/)_

```java
import java.util.*;

public class Solution3556_SumOfLargestPrimeSubstrings_Approach2 {
    private boolean isPrime(long num) {
        if (num <= 1) {
            return false;
        }
        if (num <= 3) {
            return true;
        }
        if (num % 2 == 0 || num % 3 == 0) {
            return false;
        }
        for (long i = 5; i * i <= num; i = i + 6) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    public long sumOfLargestPrimes(String s) {
        Set<Long> primesFound = new HashSet<>();
        int n = s.length();

        if (n == 0) {
            return 0;
        }

        for (int i = 0; i < n; ++i) {
            long currentNum = s.charAt(i) - '0';

            if (isPrime(currentNum)) {
                primesFound.add(currentNum);
            }

            for (int j = i + 1; j < n; ++j) {
                int digit = s.charAt(j) - '0';
                if (currentNum > Long.MAX_VALUE / 10 || 
                    (currentNum == Long.MAX_VALUE / 10 && digit > Long.MAX_VALUE % 10)) {
                    break; 
                }
                
                currentNum = currentNum * 10 + digit;
                if (isPrime(currentNum)) {
                    primesFound.add(currentNum);
                }
            }
        }

        if (primesFound.isEmpty()) {
            return 0;
        }

        List<Long> sortedPrimes = new ArrayList<>(primesFound);
        
        sortedPrimes.sort(Collections.reverseOrder());

        long sumOfTopPrimes = 0;
        int count = 0;
        for (long p : sortedPrimes) {
            if (count < 3) {
                sumOfTopPrimes += p;
                count++;
            } else {
                break;
            }
        }

        return sumOfTopPrimes;
    }
}
```

### 💡 Approach 3: HashSet + Heap — [`Solution3556_SumOfLargestPrimeSubstrings_Approach3.java`](./Solution3556_SumOfLargestPrimeSubstrings_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:  O( N * N * sqrt(N) )
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N * N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-largest-prime-substrings/solutions/6777374/)_

```java
import java.util.*;

public class Solution3556_SumOfLargestPrimeSubstrings_Approach3 {
    //to keep track of unique primes
    HashSet<Long> set = new HashSet<Long>();
    //to get max three primes
    PriorityQueue<Long> heap = new PriorityQueue<Long>();
    //check if given num is prime
    boolean isPrime(String num){
        long prime = Long.parseLong(num);
        if(prime <=1) return false;
        
        for(long i = 2;i*i<=prime;i++){
            if(prime%i == 0) return false;
        }
        //if the prime is unique then add in heap and set
        if(!set.contains(prime)){
            heap.offer(prime);
            //we need only largest three primes
            if(heap.size()>3) heap.poll();
            set.add(prime);
        }
        return true;

    }
    public long sumOfLargestPrimes(String s) {
        int n = s.length();
        for(int i = 0;i<n;i++){
            for(int j = i+1;j<=n;j++){
                //generate all the substrings
                isPrime(s.substring(i,j));
            }
        }
        long ans = 0;
        //poll all the elements from heap
        while(!heap.isEmpty()){
            ans += heap.poll();
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3556_SumOfLargestPrimeSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3556_sum_of_largest_prime_substrings/java/Solution3556_SumOfLargestPrimeSubstrings_Approach1Test.java)
- [`Solution3556_SumOfLargestPrimeSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3556_sum_of_largest_prime_substrings/java/Solution3556_SumOfLargestPrimeSubstrings_Approach2Test.java)
- [`Solution3556_SumOfLargestPrimeSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3556_sum_of_largest_prime_substrings/java/Solution3556_SumOfLargestPrimeSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
