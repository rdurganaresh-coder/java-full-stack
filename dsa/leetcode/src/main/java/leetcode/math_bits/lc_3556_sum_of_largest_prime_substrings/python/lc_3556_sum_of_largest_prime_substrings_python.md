[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3556 — Sum of Largest Prime Substrings (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3556_SumOfLargestPrimeSubstrings_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3556_sum_of_largest_prime_substrings/Solution3556_SumOfLargestPrimeSubstrings_Approach1_test.py) · [`Solution3556_SumOfLargestPrimeSubstrings_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3556_sum_of_largest_prime_substrings/Solution3556_SumOfLargestPrimeSubstrings_Approach2_test.py) · [`Solution3556_SumOfLargestPrimeSubstrings_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3556_sum_of_largest_prime_substrings/Solution3556_SumOfLargestPrimeSubstrings_Approach3_test.py)

### 🐍 Python 1: Python3 ||  Miller-Rabin primality test  || T/S: 99% / 60% — [`Solution3556_SumOfLargestPrimeSubstrings_Approach1.py`](./Solution3556_SumOfLargestPrimeSubstrings_Approach1.py)

#### 📝 Explanation

[Wiki for Miller-Rabin](https://en.wikipedia.org/wiki/Miller%E2%80%93Rabin_primality_test)

[https://leetcode.com/problems/sum-of-largest-prime-substrings/submissions/1643434878/](https://leetcode.com/problems/sum-of-largest-prime-substrings/submissions/1643434878/)

I could be wrong, but I think that time complexity is *O*(*N* ^3) and space complexity is *O*(1), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/sum-of-largest-prime-substrings/solutions/6777868/)_

```python
class Solution3556_SumOfLargestPrimeSubstrings_Approach1:
    def is_prime(self, num):

        basePrimes = [2, 3, 5, 7, 11, 13, 17, 19]

        if num <= basePrimes[-1]: return num in basePrimes

        for prime in basePrimes:
            if num %prime == 0: return False


        oddPart,twoFactors = num - 1, 0     #  Miller-Rabin primality test,
                                            #  based of Fermat's Little Thm
        while oddPart%2 == 0:
            oddPart //= 2
            twoFactors+= 1

        for prime in basePrimes:
            if prime >= num: break
            modExp = pow(prime, oddPart, num)

            if 1 < modExp < num - 1:
                for _ in range(twoFactors - 1):
                    modExp = pow(modExp, 2, num)
                    if modExp == num - 1: break
                else: return False

        return True


    def sumOfLargestPrimes(self, s: str) -> int:

        n, primes = len(s), [0,0,0]

        for left in range(n):
            for rght in range(n, left, -1):
                num = int(s[left:rght])

                if num not in primes and num > primes[0] and self.is_prime(num):
                    primes.append(num)
                    primes = sorted(primes)[1:]

        return sum(primes)
```

### 🐍 Python 2: [Python3/C++/Java/Go] BruteForce - Simple Solution — [`Solution3556_SumOfLargestPrimeSubstrings_Approach2.py`](./Solution3556_SumOfLargestPrimeSubstrings_Approach2.py)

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

```python
class Solution3556_SumOfLargestPrimeSubstrings_Approach2:
    def sumOfLargestPrimes(self, s: str) -> int:
        def is_prime(num):
            if num <= 1:
                return False
            if num <= 3:
                return True
            if num % 2 == 0 or num % 3 == 0:
                return False
            i = 5
            while i * i <= num:
                if num % i == 0 or num % (i + 2) == 0:
                  return False
                i += 6
            return True

        primes = set()
        n = len(s)
        for i in range(n):
            c = int(s[i])
            if is_prime(c): primes.add(c)
            for j in range(i + 1, n):
                c = c * 10 + int(s[j])
                if is_prime(c): primes.add(c)

        return sum(sorted(primes, reverse=True)[:3])
```

### 🐍 Python 3: Bruteforce All Substrings | C++, Python — [`Solution3556_SumOfLargestPrimeSubstrings_Approach3.py`](./Solution3556_SumOfLargestPrimeSubstrings_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
Since `s.length()` is small, we can use bruteforce to solve this problem. We create an `isPrime` function to test whether a given number is prime or not. Then we generate each substring in `s` with two for-loops and if the number created is unique and larger than any previously found prime numbers (stored with `first`, `second`, and `third`), we store it. In the end, just return the sum of the values. Initialize them to zero since if we have less than 3 prime numbers, we return the sum of primes we do have.
**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-largest-prime-substrings/solutions/6777033/)_

```python
class Solution3556_SumOfLargestPrimeSubstrings_Approach3:
    def sumOfLargestPrimes(self, s: str) -> int:

        def isPrime(n):
            if n <= 1: return False
            elif n <= 3: return True
            elif n % 2 == 0 or n % 3 == 0: return False

            i = 5
            while i * i <= n:
                if n % i == 0 or n % (i + 2) == 0:
                    return False
                i += 6
            return True

        nums = []
        n = len(s)

        for i in range(n):
            for j in range(i + 1, n + 1):
                num = int(s[i:j])
                if isPrime(num) and num not in nums:
                    heapq.heappush(nums, num)
                    if len(nums) > 3:
                        heapq.heappop(nums)
        return sum(nums)
```
