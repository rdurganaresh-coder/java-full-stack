<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3209 — Number of Subarrays With AND Value of K

### *Trees & Tries · Array, Binary Search, Bit Manipulation, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3209** | 🔴 Hard | Array, Binary Search, Bit Manipulation, Segment Tree | [`Solution3209_NumberOfSubarraysWithAndValueOfK_Approach1.java`](./Solution3209_NumberOfSubarraysWithAndValueOfK_Approach1.java) · [`Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2.java`](./Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-subarrays-with-and-value-of-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` and an integer `k`, return the number of subarrays of `nums` where the bitwise `AND` of the elements of the subarray equals `k`.

**Example 1:**

**Input:** nums = [1,1,1], k = 1

**Output:** 6

**Explanation:**

All subarrays contain only 1's.

**Example 2:**

**Input:** nums = [1,1,2], k = 1

**Output:** 3

**Explanation:**

Subarrays having an `AND` value of 1 are: `[_**1**_ ,1,2]`, `[1,_**1**_ ,2]`, `[_**1,1**_ ,2]`.

**Example 3:**

**Input:** nums = [1,2,3], k = 2

**Output:** 2

**Explanation:**

Subarrays having an `AND` value of 2 are: `[1,**_2_** ,3]`, `[1,_**2,3**_]`.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i], k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: O(N) TC, O(1) SC | 45ms CRUSHES 100%(proof) | EXPLANATION | Simple Logic + EASY Bit Manipulation — [`Solution3209_NumberOfSubarraysWithAndValueOfK_Approach1.java`](./Solution3209_NumberOfSubarraysWithAndValueOfK_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
There are two important things to note.

**Firstly**

The result of bitwise AND can't turn on bits, it can only turn off bits, so **any number that doesn't contain all of $k$'s bits will never be in a valid subarray.**

This means that if a number $X$ contains every bit in $k$, then $(X\ &\ k) = k$.
**More importantly**, if $(X\ &\ k)$ **doesn't** equal $k$, then $X$ is an ***invalid number*** and can't be in any subarrays.

**Secondly**

For a subarray to be valid, **every bit that isn't in $k$ must be turned off**.

If all the numbers in a subarray share a bit that isn't in $k$, the subarray is invalid because the bitwise AND would have that extra bit turned on.
This means for a subarray to be valid, **for each bit in $k$ that is turned off, there must be at least one number in the subarray that also has that bit turned off**.

This essentially means the numbers in the subarray must turn off every bit that isn't in $k$.

**These two principles alone give us the optimal solution**

For each index $i$ in the array, we can calculate how many valid subarrays end at $i$.

As we traverse the array from left to right, we store the previous invalid index (the latest number $X$ where $(X\ &\ k)\ \ !=k$).

No subarrays can include an invalid number, so **the earliest a valid subarray ending at $i$ can start is right after the previous invalid index.**

We know the earliest index a valid subarray ending at $i$ can start, but now let's find the latest index a valid subarray ending at $i$ can start.

We know that the subarray must cancel out any bits that aren't in $k$, and any subarray where all the bits are cancelled out except for the bits in $k$ must be valid.

We make an array of size 31, $zeroBits$, where **$zeroBits[j]$ stores the latest index that has the $j$th bit turned off.**
For each index $i$, we go through all 31 bits of $nums[i]$, and if the $j$th bit is turned off, we set $zeroBits[j]$ to $i$, as $i$ is now the latest index where the $j$th bit is turned off.

Now, we iterate through all bits of $k$ that are turned off.
A valid subarray must cancel out all of these bits, so we track the minimum index in the corresponding $zeroBits$ array, to find the earliest any of these extra bits were turned off.

This means that **somewhere between this minimum index and $i$, every unnecessary bit has been turned off.**
This means any valid subarray ending at $i$ must start before this index.

Now we have the index where all extra bits are turned off, we know **all subarrays ending at $i$ and starting between this minimum index and the previous invalid index must be valid**.
This is because ***every number in the subarray will have any extra bits cancelled***, and ***every number in the subarray contains all the bits in $k$***.

*(Note: If the minimum zero index is less than the previous invalid index, then no subarrays end at $i$)*

**Approach**

<!-- Describe your approach to solving the problem. -->
- Create an array of size 31, $zeroBit$, where $zeroBit[j]$ stores the latest index that has the $j$th bit turned off
- Traverse $nums$ from left to right, while tracking the previous invalid index *(latest index where $(nums[i]\ &\ k)\ \ != k$)*
- For each valid index, update $zeroBit$ with the current number, and find the minimum value of all $zeroBit[j]$ where the $j$th bit of $k$ is $0$
- If the minimum $zeroBit$ is greater than the previous invalid index, add the difference between them to the final answer
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-with-and-value-of-k/solutions/7555823/)_

```java
import java.util.*;

public class Solution3209_NumberOfSubarraysWithAndValueOfK_Approach1 {
    public long countSubarrays(int[] nums, int k) {
        //store latest index with jth bit turned off
        int[] zeroBits = new int[31];
        Arrays.fill(zeroBits, -1);

        int n = nums.length, prevInvalid = -1;
        long ans = 0;
        for(int i = 0; i < n; i++) {
            int num = nums[i];
            if((num & k) != k) { //if current index is invalid
                prevInvalid = i; //set prev invalid index to current index
                continue;
            }

            //track first index where all extra bits are cancelled
            int minZero = i;
            for(int j = 0; j < 31; j++) {
                if((num >>> j & 1) == 0) zeroBits[j] = i; //update zeroBits with current number
                else if((k >>> j & 1) == 0) minZero = Math.min(minZero, zeroBits[j]); //find the min zero index
            }

            //all subarrays ending at i and starting between 
            //the prev invalid index and the min zero index are valid
            if(minZero > prevInvalid) ans += minZero - prevInvalid;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Just Count Streaks for every bit. Simple O(N) solution with O(1) space. — [`Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2.java`](./Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2.java)

```java
import java.util.*;

public class Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2 {
    public long countSubarrays(int[] nums, int k) {
        long res = 0;
        int n = nums.length, kStreak = 0;
        int[] bitStreak = new int[32];

        for(int i = 0; i < n; i++) {
            int largestKComplementStreak = 0;

            for(int j = 0; j < 32; j++) {
                if((nums[i] & (1 << j)) != 0) {
                    bitStreak[j]++;
                    if(((1 << j) & k) == 0) largestKComplementStreak = Math.max(largestKComplementStreak, bitStreak[j]);
                } else {
                    bitStreak[j] = 0;
                }
            }
            if((nums[i] & k) == k) {
                kStreak++;
                res += Math.max(0, kStreak-largestKComplementStreak);
            } else {
                kStreak = 0;
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3209_NumberOfSubarraysWithAndValueOfK_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3209_number_of_subarrays_with_and_value_of_k/java/Solution3209_NumberOfSubarraysWithAndValueOfK_Approach1Test.java)
- [`Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3209_number_of_subarrays_with_and_value_of_k/java/Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
