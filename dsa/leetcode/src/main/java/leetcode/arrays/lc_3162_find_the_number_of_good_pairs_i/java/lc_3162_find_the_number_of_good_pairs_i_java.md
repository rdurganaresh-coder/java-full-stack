<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3162 — Find the Number of Good Pairs I

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3162** | 🟢 Easy | Array, Hash Table | [`Solution3162_FindTheNumberOfGoodPairsI_Approach1.java`](./Solution3162_FindTheNumberOfGoodPairsI_Approach1.java) · [`Solution3162_FindTheNumberOfGoodPairsI_Approach2.java`](./Solution3162_FindTheNumberOfGoodPairsI_Approach2.java) · [`Solution3162_FindTheNumberOfGoodPairsI_Approach3.java`](./Solution3162_FindTheNumberOfGoodPairsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-good-pairs-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given 2 integer arrays `nums1` and `nums2` of lengths `n` and `m` respectively. You are also given a **positive** integer `k`.

A pair `(i, j)` is called **good** if `nums1[i]` is divisible by `nums2[j] * k` (`0 <= i <= n - 1`, `0 <= j <= m - 1`).

Return the total number of **good** pairs.

**Example 1:**

**Input:** nums1 = [1,3,4], nums2 = [1,3,4], k = 1

**Output:** 5

**Explanation:**

The 5 good pairs are `(0, 0)`, `(1, 0)`, `(1, 1)`, `(2, 0)`, and `(2, 2)`.

**Example 2:**

**Input:** nums1 = [1,2,4,12], nums2 = [2,4], k = 3

**Output:** 2

**Explanation:**

The 2 good pairs are `(3, 0)` and `(3, 1)`.

**Constraints:**

  * `1 <= n, m <= 50`
  * `1 <= nums1[i], nums2[j] <= 50`
  * `1 <= k <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution3162_FindTheNumberOfGoodPairsI_Approach1.java`](./Solution3162_FindTheNumberOfGoodPairsI_Approach1.java)

#### 📝 Explanation

**Intuition**

When I first looked at this problem, I realized we need to check if elements from `nums1` are divisible by elements from `nums2` multiplied by `k`. A brute force approach using nested loops to check all possible pairs seemed like the straightforward solution.

**Approach**

The solution uses a nested loop to check all pairs:
1. Initialize a counter to 0 to track valid pairs
2. Iterate through each element `i` in `nums1` (outer loop)
3. For each element in `nums1`, iterate through each element `j` in `nums2` (inner loop)
4. Check if `i` is divisible by `j * k` using the modulo operator
5. If the condition is satisfied (remainder is 0), increment the counter
6. After checking all pairs, return the total count

This approach systematically examines every possible combination of elements from both arrays to find valid pairs.

**Complexity**

- Time complexity: $$O(n \cdot m)$$
  where n is the length of `nums1` and m is the length of `nums2`. We have nested loops where the outer loop runs n times and the inner loop runs m times.

- Space complexity: $$O(1)$$
  We only use a single variable to store the count, regardless of the input size.

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-good-pairs-i/solutions/7280085/)_

```java
import java.util.*;

public class Solution3162_FindTheNumberOfGoodPairsI_Approach1 {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        int count = 0;
        for (int i : nums1) {
            for (int j : nums2) {
                if (i % (j * k) == 0) {
                    count++;
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: Java ✅🤯 - Best Solution (HashMap) — [`Solution3162_FindTheNumberOfGoodPairsI_Approach2.java`](./Solution3162_FindTheNumberOfGoodPairsI_Approach2.java)

#### 📝 Explanation

**Intuition**

To count the number of valid pairs `(i, j)` such that `nums1[i] % (nums2[j] * k) == 0`, the brute-force way would be to check every combination.
However, this would take O(n * m) time and can be optimized using mathematical observations and a HashMap.

The key idea is:
- If `nums1[i] % (nums2[j] * k) == 0`, then `nums2[j] * k` must be a **divisor** of `nums1[i]`.
- So for each number in `nums1`, we find all its divisors, and check whether any of them is a multiple of `k` and also corresponds to a value in `nums2`.

**Approach**

1. Create a frequency map (`check`) of `nums2` values.
2. For each number in `nums1`, find all of its divisors.
3. For each divisor `d`, if `d % k == 0`, check if `d / k` exists in `nums2` using the map.
4. Do the same for the co-divisor `num / d` to avoid missing valid pairs.
5. Accumulate the counts based on frequency in the map.

**Complexity**

- Time complexity:
  $$O(n \cdot \sqrt{m})$$
  Where `n` is the size of `nums1` and `m` is the maximum value in `nums1`.
  For each number in `nums1`, we find all divisors (up to √m), and for each divisor, we check the map in O(1).

- Space complexity:
  $$O(m)$$
  Where `m` is the size of `nums2`, used to build the frequency map.

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-good-pairs-i/solutions/6770093/)_

```java
import java.util.*;

public class Solution3162_FindTheNumberOfGoodPairsI_Approach2 {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        int count =0;
        HashMap <Integer, Integer>check = new HashMap<>(); 
        for(int num : nums2){
            check.put(num, check.getOrDefault(num, 0)+1);
        }
        for(int num : nums1){
            for (int d = 1; d*d <= num; d++) {
                if (num%d == 0) {
                    if (d%k == 0 && check.containsKey(d/k)) {
                        count += check.get(d/k);
                    }
                    int other = num/d;
                    if (other!=d && other % k==0 && check.containsKey(other/k)) {
                        count += check.get(other/k);
                    }
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Counting Perfect Pairs 🧮 — [`Solution3162_FindTheNumberOfGoodPairsI_Approach3.java`](./Solution3162_FindTheNumberOfGoodPairsI_Approach3.java)

#### 📝 Explanation

**Intuition**

Check every possible pair (i, j) and count it if, nums1[i] is divisible by nums2[j] * k.
**Approach**

Use two nested loops:
Loop through nums1
Loop through nums2
If nums1[i] % (nums2[j] * k) == 0, increase count
**Complexity**

- Time complexity:
O(n × m) - two loops.
- Space complexity:
O(1) - constant space.

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-good-pairs-i/solutions/7485387/)_

```java
import java.util.*;

public class Solution3162_FindTheNumberOfGoodPairsI_Approach3 {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) 
    {
        int n=nums1.length;
        int m=nums2.length;
        int ans=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(nums1[i]%(nums2[j]*k)==0) ans++;
            }
        }
        return ans;
    }
//please upvote...
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3162_FindTheNumberOfGoodPairsI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3162_find_the_number_of_good_pairs_i/java/Solution3162_FindTheNumberOfGoodPairsI_Approach1Test.java)
- [`Solution3162_FindTheNumberOfGoodPairsI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3162_find_the_number_of_good_pairs_i/java/Solution3162_FindTheNumberOfGoodPairsI_Approach2Test.java)
- [`Solution3162_FindTheNumberOfGoodPairsI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3162_find_the_number_of_good_pairs_i/java/Solution3162_FindTheNumberOfGoodPairsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
