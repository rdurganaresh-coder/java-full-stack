<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1497 — Check If Array Pairs Are Divisible by k

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1497** | 🟡 Medium | Array, Hash Table, Counting | [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1.java`](./Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1.java) · [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2.java`](./Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2.java) | [Open Problem](https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr` of even length `n` and an integer `k`.

We want to divide the array into exactly `n / 2` pairs such that the sum of each pair is divisible by `k`.

Return `true` _If you can find a way to do that or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,4,5,10,6,7,8,9], k = 5
    **Output:** true
    **Explanation:** Pairs are (1,9),(2,8),(3,7),(4,6) and (5,10).
    

**Example 2:**
    
    
    **Input:** arr = [1,2,3,4,5,6], k = 7
    **Output:** true
    **Explanation:** Pairs are (1,6),(2,5) and(3,4).
    

**Example 3:**
    
    
    **Input:** arr = [1,2,3,4,5,6], k = 10
    **Output:** false
    **Explanation:** You can try all possible pairs to see that there is no way to divide arr into 3 pairs each with sum divisible by 10.
    

**Constraints:**

  * `arr.length == n`
  * `1 <= n <= 10^5`
  * `n` is even.
  * `-10^9 <= arr[i] <= 10^9`
  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1.java`](./Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**If you want a video for this question please write in the comments**

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to pair elements in the array such that the sum of each pair is divisible by a given integer \\( k \\). For two integers \\( a \\) and \\( b \\), their sum \\( (a + b) \\) is divisible by \\( k \\) if the sum of their remainders when divided by \\( k \\) is either \\( k \\) or \\( 0 \\). This leads us to consider the remainders of each element when divided by \\( k \\).

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Calculate Remainders**:
   - For each number in the array, calculate its remainder when divided by \\( k \\). If the remainder is negative, convert it to a positive remainder by adding \\( k \\).

2. **Frequency Count**:
   - Maintain a frequency array `freq` where `freq[i]` counts how many numbers in the array give a remainder of \\( i \\) when divided by \\( k \\).

3. **Check Pairs**:
   - **Divisible by \\( k \\)**: If a number has a remainder of \\( 0 \\), it must be paired with another number that also has a remainder of \\( 0 \\). Therefore, `freq[0]` should be even.
   - **Pairs of Remainders**: For any remainder \\( i \\), it must be paired with \\( k - i \\). This means that `freq[i]` must equal `freq[k - i]`.
     - Specifically, for \\( i = 1 \\) to \\( k/2 \\), check that `freq[i]` matches `freq[k - i]`.
   - Handle the special case when \\( k \\) is even: when \\( i = k/2 \\), the numbers with this remainder must also be paired with each other, requiring that `freq[k/2]` be even.
4. **Return Result**:
   - If all conditions are satisfied, return true; otherwise, return false.

**Complexity**

- **Time Complexity**: The algorithm iterates over the array to calculate remainders, leading to a complexity of \\( O(n) \\). It then checks the frequency counts, which takes \\( O(k) \\). Therefore, the overall time complexity is \\( O(n + k) \\). Given the constraints, this is efficient.

- **Space Complexity**: The space used for the frequency array is \\( O(k) \\). Since \\( k \\) can be at most \\( 10^5 \\) (as per the problem constraints), the space complexity is acceptable.

**Step By Step Explanation**

**Example Input**:
- `arr = [1, 2, 3, 4, 5, 10, 6, 7, 8, 9]`
- `k = 5`

**Step 1: Calculate Remainders**

Create a table to show how each number in the array relates to \\( k \\).

| Number | Remainder (num % k) |
|--------|---------------------|
| 1      | 1                   |
| 2      | 2                   |
| 3      | 3                   |
| 4      | 4                   |
| 5      | 0                   |
| 10     | 0                   |
| 6      | 1                   |
| 7      | 2                   |
| 8      | 3                   |
| 9      | 4                   |

**Step 2: Count Frequencies of Remainders**

Next, we will count the occurrences of each remainder in a frequency array.

| Remainder | Count |
|-----------|-------|
| 0         | 2     |
| 1         | 2     |
| 2         | 2     |
| 3         | 2     |
| 4         | 2     |

**Step 3: Check Pairing Conditions**

Now, let\'s analyze the conditions for pairing:

1. **Remainder 0**:
   - Count must be even (since pairs need to be formed).
   - `freq[0] = 2` (even) \u2192 **Condition satisfied**.

2. **Remainders 1 and 4**:
   - `freq[1]` must equal `freq[4]`.
   - `freq[1] = 2` and `freq[4] = 2` \u2192 **Condition satisfied**.

3. **Remainders 2 and 3**:
   - `freq[2]` must equal `freq[3]`.
   - `freq[2] = 2` and `freq[3] = 2` \u2192 **Condition satisfied**.

**Step 4: Conclusion**

Since all pairing conditions are satisfied, we can conclude that it is possible to pair the numbers such that the sum of each pair is divisible by \\( k \\).

**Output**: `true`

**Pairing Example**

Here\u2019s a potential pairing based on the remainders:

| Pair     | Sum | Remainder (sum % k) |
|----------|-----|---------------------|
| (1, 9)   | 10  | 0                   |
| (2, 8)   | 10  | 0                   |
| (3, 7)   | 10  | 0                   |
| (4, 6)   | 10  | 0                   |
| (5, 10)  | 15  | 0                   |

Each pair\'s sum is divisible by \\( k = 5 \\).

**Summary Table**

| Step                       | Result             |
|----------------------------|--------------------|
| Calculate remainders       | Complete            |
| Count frequencies           | Complete            |
| Check pairing conditions    | All conditions met  |
| Final result                | true                |

_Explanation source: [original post](https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/solutions/5854226/)_

```java
import java.util.*;

public class Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1 {

    public boolean canArrange(int[] arr, int k) {
        Map<Integer, Integer> remainderCount = new HashMap<>();

        // Store the count of remainders in a map.
        for (int i : arr) {
            int rem = ((i % k) + k) % k;
            remainderCount.put(rem, remainderCount.getOrDefault(rem, 0) + 1);
        }

        for (int i : arr) {
            int rem = ((i % k) + k) % k;

            // If the remainder for an element is 0, then the count
            // of numbers that give this remainder must be even.
            if (rem == 0) {
                if (remainderCount.get(rem) % 2 == 1) return false;
            }
            // If the remainder rem and k-rem do not have the
            // same count then pairs cannot be made.
            else if (
                !Objects.equals(
                    remainderCount.get(rem),
                    remainderCount.get(k - rem)
                )
            ) return false;
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2.java`](./Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2.java)

```java
import java.util.*;

public class Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2 {

    // Custom comparator to sort based on mod values.
    private class Comparator implements java.util.Comparator<Integer> {

        private int k;

        public Comparator(int k) {
            this.k = k;
        }

        public int compare(Integer i, Integer j) {
            return ((k + (i % k)) % k) - ((k + (j % k)) % k);
        }
    }

    public boolean canArrange(int[] arr, int k) {
        Integer[] array = new Integer[arr.length];
        for (int i = 0; i < arr.length; ++i) {
            array[i] = arr[i];
        }

        Arrays.sort(array, new Comparator(k));

        // Assign the pairs with modulo 0 first.
        int start = 0, end = array.length - 1;
        while (start < end) {
            if (array[start] % k != 0) break;
            if (array[start + 1] % k != 0) return false;
            start = start + 2;
        }

        // Now, pick one element from the beginning and one element from the end.
        while (start < end) {
            if ((array[start] + array[end]) % k != 0) return false;
            start++;
            end--;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1497_check_if_array_pairs_are_divisible_by_k/java/Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach1Test.java)
- [`Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1497_check_if_array_pairs_are_divisible_by_k/java/Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
