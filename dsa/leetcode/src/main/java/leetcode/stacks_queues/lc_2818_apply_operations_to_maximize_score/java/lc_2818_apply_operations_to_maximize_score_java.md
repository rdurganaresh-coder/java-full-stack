<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2818 — Apply Operations to Maximize Score

### *Stacks & Queues · Array, Math, Stack, Greedy, Sorting, Monotonic Stack, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2818** | 🔴 Hard | Array, Math, Stack, Greedy, Sorting, Monotonic Stack, Number Theory | [`Solution2818_ApplyOperationsToMaximizeScore_Approach1.java`](./Solution2818_ApplyOperationsToMaximizeScore_Approach1.java) · [`Solution2818_ApplyOperationsToMaximizeScore_Approach2.java`](./Solution2818_ApplyOperationsToMaximizeScore_Approach2.java) · [`Solution2818_ApplyOperationsToMaximizeScore_Approach3.java`](./Solution2818_ApplyOperationsToMaximizeScore_Approach3.java) | [Open Problem](https://leetcode.com/problems/apply-operations-to-maximize-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of `n` positive integers and an integer `k`.

Initially, you start with a score of `1`. You have to maximize your score by applying the following operation at most `k` times:

  * Choose any **non-empty** subarray `nums[l, ..., r]` that you haven't chosen previously.
  * Choose an element `x` of `nums[l, ..., r]` with the highest **prime score**. If multiple such elements exist, choose the one with the smallest index.
  * Multiply your score by `x`.



Here, `nums[l, ..., r]` denotes the subarray of `nums` starting at index `l` and ending at the index `r`, both ends being inclusive.

The **prime score** of an integer `x` is equal to the number of distinct prime factors of `x`. For example, the prime score of `300` is `3` since `300 = 2 * 2 * 3 * 5 * 5`.

Return _the**maximum possible score** after applying at most _`k` _operations_.

Since the answer may be large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [8,3,9,3,8], k = 2
    **Output:** 81
    **Explanation:** To get a score of 81, we can apply the following operations:
    - Choose subarray nums[2, ..., 2]. nums[2] is the only element in this subarray. Hence, we multiply the score by nums[2]. The score becomes 1 * 9 = 9.
    - Choose subarray nums[2, ..., 3]. Both nums[2] and nums[3] have a prime score of 1, but nums[2] has the smaller index. Hence, we multiply the score by nums[2]. The score becomes 9 * 9 = 81.
    It can be proven that 81 is the highest score one can obtain.

**Example 2:**
    
    
    **Input:** nums = [19,12,14,6,10,18], k = 3
    **Output:** 4788
    **Explanation:** To get a score of 4788, we can apply the following operations: 
    - Choose subarray nums[0, ..., 0]. nums[0] is the only element in this subarray. Hence, we multiply the score by nums[0]. The score becomes 1 * 19 = 19.
    - Choose subarray nums[5, ..., 5]. nums[5] is the only element in this subarray. Hence, we multiply the score by nums[5]. The score becomes 19 * 18 = 342.
    - Choose subarray nums[2, ..., 3]. Both nums[2] and nums[3] have a prime score of 2, but nums[2] has the smaller index. Hence, we multipy the score by nums[2]. The score becomes 342 * 14 = 4788.
    It can be proven that 4788 is the highest score one can obtain.
    

**Constraints:**

  * `1 <= nums.length == n <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= min(n * (n + 1) / 2, 10^9)`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2818_ApplyOperationsToMaximizeScore_Approach1.java`](./Solution2818_ApplyOperationsToMaximizeScore_Approach1.java)

```java
import java.util.*;

public class Solution2818_ApplyOperationsToMaximizeScore_Approach1 {

    final int MOD = 1000000007;

    public int maximumScore(List<Integer> nums, int k) {
        int n = nums.size();
        List<Integer> primeScores = new ArrayList<>(Collections.nCopies(n, 0));

        // Calculate the prime score for each number in nums
        for (int index = 0; index < n; index++) {
            int num = nums.get(index);

            // Check for prime factors from 2 to sqrt(n)
            for (int factor = 2; factor <= Math.sqrt(num); factor++) {
                if (num % factor == 0) {
                    // Increment prime score for each prime factor
                    primeScores.set(index, primeScores.get(index) + 1);

                    // Remove all occurrences of the prime factor from num
                    while (num % factor == 0) num /= factor;
                }
            }

            // If num is still greater than or equal to 2, it's a prime factor
            if (num >= 2) primeScores.set(index, primeScores.get(index) + 1);
        }

        // Initialize next and previous dominant index arrays
        int[] nextDominant = new int[n];
        int[] prevDominant = new int[n];
        Arrays.fill(nextDominant, n);
        Arrays.fill(prevDominant, -1);

        // Stack to store indices for monotonic decreasing prime score
        Stack<Integer> decreasingPrimeScoreStack = new Stack<>();

        // Calculate the next and previous dominant indices for each number
        for (int index = 0; index < n; index++) {
            // While the stack is not empty and the current prime score is greater than the stack's top
            while (
                !decreasingPrimeScoreStack.isEmpty() &&
                primeScores.get(decreasingPrimeScoreStack.peek()) <
                primeScores.get(index)
            ) {
                int topIndex = decreasingPrimeScoreStack.pop();

                // Set the next dominant element for the popped index
                nextDominant[topIndex] = index;
            }

            // If the stack is not empty, set the previous dominant element for the current index
            if (!decreasingPrimeScoreStack.isEmpty()) prevDominant[index] =
                decreasingPrimeScoreStack.peek();

            // Push the current index onto the stack
            decreasingPrimeScoreStack.push(index);
        }

        // Calculate the number of subarrays in which each element is dominant
        long[] numOfSubarrays = new long[n];
        for (int index = 0; index < n; index++) {
            numOfSubarrays[index] =
                ((long) nextDominant[index] - index) *
                (index - prevDominant[index]);
        }

        // Priority queue to process elements in decreasing order of their value
        PriorityQueue<int[]> processingQueue = new PriorityQueue<>((a, b) -> {
            if (b[0] == a[0]) {
                return Integer.compare(a[1], b[1]); // break tie based on the index (ascending order)
            }
            return Integer.compare(b[0], a[0]); // descending order for the value
        });

        // Push each number and its index onto the priority queue
        for (int index = 0; index < n; index++) {
            processingQueue.offer(new int[] { nums.get(index), index });
        }

        long score = 1;

        // Process elements while there are operations left
        while (k > 0) {
            // Get the element with the maximum value from the queue
            int[] top = processingQueue.poll();
            int num = top[0];
            int index = top[1];

            // Calculate the number of operations to apply on the current element
            long operations = Math.min((long) k, numOfSubarrays[index]);

            // Update the score by raising the element to the power of operations
            score = (score * power(num, operations)) % MOD;

            // Reduce the remaining operations count
            k -= operations;
        }

        return (int) score;
    }

    // Helper function to compute the power of a number modulo MOD
    private long power(long base, long exponent) {
        long res = 1;

        // Calculate the exponentiation using binary exponentiation
        while (exponent > 0) {
            // If the exponent is odd, multiply the result by the base
            if (exponent % 2 == 1) {
                res = (res * base) % MOD;
            }

            // Square the base and halve the exponent
            base = (base * base) % MOD;
            exponent /= 2;
        }

        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2818_ApplyOperationsToMaximizeScore_Approach2.java`](./Solution2818_ApplyOperationsToMaximizeScore_Approach2.java)

```java
import java.util.*;

public class Solution2818_ApplyOperationsToMaximizeScore_Approach2 {

    private static final int MOD = 1_000_000_007;

    public int maximumScore(List<Integer> nums, int k) {
        int n = nums.size();
        int[] primeScores = new int[n];

        // Find the maximum element in nums to determine the range for prime generation
        int maxElement = Collections.max(nums);

        // Get all prime numbers up to maxElement using the Sieve of Eratosthenes
        List<Integer> primes = getPrimes(maxElement);

        // Calculate the prime score for each number in nums
        for (int index = 0; index < n; index++) {
            int num = nums.get(index);

            // Iterate over the generated primes to count unique prime factors
            for (int prime : primes) {
                if (prime * prime > num) break; // Stop early if prime^2 exceeds num
                if (num % prime != 0) continue; // Skip if the prime is not a factor

                primeScores[index]++; // Increment prime score for the factor
                while (num % prime == 0) num /= prime; // Remove all occurrences of this factor
            }

            // If num is still greater than 1, it is a prime number itself
            if (num > 1) primeScores[index]++;
        }

        // Initialize next and previous dominant index arrays
        int[] nextDominant = new int[n];
        int[] prevDominant = new int[n];
        Arrays.fill(nextDominant, n);
        Arrays.fill(prevDominant, -1);

        // Stack to store indices for a monotonic decreasing prime score
        Stack<Integer> decreasingPrimeScoreStack = new Stack<>();

        // Calculate the next and previous dominant indices for each number
        for (int index = 0; index < n; index++) {
            while (
                !decreasingPrimeScoreStack.isEmpty() &&
                primeScores[decreasingPrimeScoreStack.peek()] <
                primeScores[index]
            ) {
                int topIndex = decreasingPrimeScoreStack.pop();
                nextDominant[topIndex] = index;
            }

            if (!decreasingPrimeScoreStack.isEmpty()) {
                prevDominant[index] = decreasingPrimeScoreStack.peek();
            }

            decreasingPrimeScoreStack.push(index);
        }

        // Calculate the number of subarrays in which each element is dominant
        long[] numOfSubarrays = new long[n];
        for (int index = 0; index < n; index++) {
            numOfSubarrays[index] =
                (long) (nextDominant[index] - index) *
                (index - prevDominant[index]);
        }

        // Sort elements in decreasing order based on their values
        List<int[]> sortedArray = new ArrayList<>();
        for (int index = 0; index < n; index++) {
            sortedArray.add(new int[] { nums.get(index), index });
        }
        sortedArray.sort((a, b) -> Integer.compare(b[0], a[0])); // Sort in descending order

        long score = 1;
        int processingIndex = 0;

        // Process elements while there are operations left
        while (k > 0) {
            int[] element = sortedArray.get(processingIndex++);
            int num = element[0];
            int index = element[1];

            // Calculate the number of operations to apply on the current element
            long operations = Math.min(k, numOfSubarrays[index]);

            // Update the score by raising the element to the power of operations
            score = (score * power(num, operations)) % MOD;

            // Reduce the remaining operations count
            k -= operations;
        }

        return (int) score;
    }

    // Helper function to compute the power of a number modulo MOD
    private long power(long base, long exponent) {
        long res = 1;

        while (exponent > 0) {
            if (exponent % 2 == 1) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            exponent /= 2;
        }

        return res;
    }

    // Function to generate prime numbers up to a given limit using the Sieve of Eratosthenes
    private List<Integer> getPrimes(int limit) {
        boolean[] isPrime = new boolean[limit + 1];
        Arrays.fill(isPrime, true);
        List<Integer> primes = new ArrayList<>();

        for (int number = 2; number <= limit; number++) {
            if (!isPrime[number]) continue;

            primes.add(number);

            for (
                long multiple = (long) number * number;
                multiple <= limit;
                multiple += number
            ) {
                isPrime[(int) multiple] = false;
            }
        }

        return primes;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2818_ApplyOperationsToMaximizeScore_Approach3.java`](./Solution2818_ApplyOperationsToMaximizeScore_Approach3.java)

#### 📝 Explanation

----

---

**Intuition**

- The goal is to find a **subarray** of length at most `k`, whose **product of elements is maximized**.
- Since we can **choose at most `k` subarrays**, we need a way to **prioritize larger elements**.
- The key observation is to use **monotonic stacks** to efficiently calculate the contribution of each element in forming valid subarrays.

---

**Approach**

1. **Precompute Prime Factors Count**:
   - We use a **sieve-like approach** to precompute the number of **distinct prime factors** for every integer up to `100000`.
   - This helps in **sorting the array efficiently based on complexity**.

2. **Calculate Nearest Smaller Elements**:
   - Use **monotonic stacks** to find the **left boundary (`left[]`)** and **right boundary (`right[]`)** for each element.
   - These represent the **largest valid range** in which the current element is the **minimum**.

3. **Sort Elements in Descending Order**:
   - We process elements in decreasing order of value to **maximize the product**.

4. **Greedily Multiply the Largest Contribution**:
   - Use **modular exponentiation** (`_pow()`) to handle large numbers efficiently.
   - We multiply numbers in order, ensuring we don't exceed `k`.

---

**Complexity**

- **Time Complexity**:
  - **Precomputing Prime Factors**: \( O(N \log N) \) (similar to Sieve of Eratosthenes)
  - **Finding `left[]` and `right[]` using Monotonic Stack**: \( O(N) \)
  - **Sorting the Elements**: \( O(N \log N) \)
  - **Computing the Final Product**: \( O(N) \)
  - **Overall**: \( O(N \log N) \)

- **Space Complexity**:
  - \( O(N) \) for **storing `left[]`, `right[]`, and `primeFactors[]`**.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-to-maximize-score/solutions/6597104/)_

```java
import java.util.*;

public class Solution2818_ApplyOperationsToMaximizeScore_Approach3 {
    static final int MOD = 1000000007;
    static final int MX = 100001;
    int[] primeFactors = new int[MX];

    public Solution2818_ApplyOperationsToMaximizeScore_Approach3() {
        precomputePrimeFactors();
    }

    private void precomputePrimeFactors() {
        for (int i = 2; i < MX; i++) {
            if (primeFactors[i] == 0) {
                for (int j = i; j < MX; j += i) {
                    primeFactors[j]++;
                }
            }
        }
    }

    public int maximumScore(int[] nums, int k) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, n);
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && primeFactors[nums[stack.peek()]] < primeFactors[nums[i]]) {
                right[stack.pop()] = i;
            }
            if (!stack.isEmpty()) {
                left[i] = stack.peek();
            }
            stack.push(i);
        }

        List<int[]> elements = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            elements.add(new int[]{nums[i], left[i], right[i], i});
        }
        elements.sort((a, b) -> b[0] - a[0]);

        int ans = 1;
        for (int[] element : elements) {
            int v = element[0], l = element[1], r = element[2], i = element[3];
            int total = (i - l) * (r - i);
            if (total >= k) {
                ans = (int)((long) ans * pow(v, k) % MOD);
                break;
            }
            ans = (int)((long) ans * pow(v, total) % MOD);
            k -= total;
        }

        return ans;
    }

    private int pow(int base, int exp) {
        long result = 1, x = base;
        while (exp > 0) {
            if (exp % 2 == 1) result = (result * x) % MOD;
            x = (x * x) % MOD;
            exp /= 2;
        }
        return (int) result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2818_ApplyOperationsToMaximizeScore_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2818_apply_operations_to_maximize_score/java/Solution2818_ApplyOperationsToMaximizeScore_Approach1Test.java)
- [`Solution2818_ApplyOperationsToMaximizeScore_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2818_apply_operations_to_maximize_score/java/Solution2818_ApplyOperationsToMaximizeScore_Approach2Test.java)
- [`Solution2818_ApplyOperationsToMaximizeScore_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2818_apply_operations_to_maximize_score/java/Solution2818_ApplyOperationsToMaximizeScore_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
