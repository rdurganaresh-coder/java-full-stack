<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3413 — Maximum Coins From K Consecutive Bags

### *Binary Search · Array, Binary Search, Greedy, Sliding Window, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3413** | 🟡 Medium | Array, Binary Search, Greedy, Sliding Window, Sorting, Prefix Sum | [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1.java`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1.java) · [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2.java`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2.java) · [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3.java`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are an infinite amount of bags on a number line, one bag for each coordinate. Some of these bags contain coins.

You are given a 2D array `coins`, where `coins[i] = [l_i, r_i, c_i]` denotes that every bag from `l_i` to `r_i` contains `c_i` coins.

The segments that `coins` contain are non-overlapping.

You are also given an integer `k`.

Return the **maximum** amount of coins you can obtain by collecting `k` consecutive bags.

**Example 1:**

**Input:** coins = [[8,10,1],[1,3,2],[5,6,4]], k = 4

**Output:** 10

**Explanation:**

Selecting bags at positions `[3, 4, 5, 6]` gives the maximum number of coins: `2 + 0 + 4 + 4 = 10`.

**Example 2:**

**Input:** coins = [[1,10,3]], k = 2

**Output:** 6

**Explanation:**

Selecting bags at positions `[1, 2]` gives the maximum number of coins: `3 + 3 = 6`.

**Constraints:**

  * `1 <= coins.length <= 10^5`
  * `1 <= k <= 10^9`
  * `coins[i] == [l_i, r_i, c_i]`
  * `1 <= l_i <= r_i <= 10^9`
  * `1 <= c_i <= 1000`
  * The given segments are non-overlapping.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Sliding Window — [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1.java`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1.java)

#### 📝 Explanation

**Intuition**

The interval to pick will either/or
- Start at A[i][0]
- End at A[i][1]

**Explanation**

One sliding window to check the interval starting at `A[i][0]`.
One sliding window to check the interval ending at `A[i][0]`.

`cur` is the `coins` from `k` consecutive bags.
`part` need to calculate if the edge interval is overlapped with `k` bags.

return the bigger result from two passes.

**Complexity**

Sort
Time `O(sort)`
Space `O(sort)`

Sliding window
Time `O(n)`
Space `O(1)`
<br>

**More Similar Sliding Window Problems**

Here are some similar sliding window problems.
Also find more explanations and discussion.
Good luck and have fun.

- [3413. Maximum Coins From K Consecutive Bags](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/solutions/6232195/javacpython-sliding-window-by-lee215-3418/)
- [3347. Maximum Frequency of an Element After Performing Operations II](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/discuss/6027259/JavaC%2B%2BPython-Two-cases)
- [2958. Length of Longest Subarray With at Most K Frequency](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/solutions/4382698/java-c-python-sliding-window/)
- [2831. Find the Longest Equal Subarray](https://leetcode.com/problems/find-the-longest-equal-subarray/discuss/3934172/JavaC%2B%2BPython-One-Pass-Sliding-Window-O(n))
- [2799. Count Complete Subarrays in an Array](https://leetcode.com/problems/count-complete-subarrays-in-an-array/discuss/3836137/JavaC%2B%2BPython-Sliding-Window-O(n))
- [2779. Maximum Beauty of an Array After Applying Operation](https://leetcode.com/problems/maximum-beauty-of-an-array-after-applying-operation/discuss/3771308/JavaC%2B%2BPython-Sliding-Window)
- [2730. Find the Longest Semi-Repetitive Substring](https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/discuss/3629621/JavaC%2B%2BPython-Sliding-Window)
- [2555. Maximize Win From Two Segments](https://leetcode.com/problems/maximize-win-from-two-segments/discuss/3141449/JavaC%2B%2BPython-DP-%2B-Sliding-Segment-O(n))
- [2537. Count the Number of Good Subarrays](https://leetcode.com/problems/count-the-number-of-good-subarrays/discuss/3052559/C%2B%2BPython-Sliding-Window)
- [2401. Longest Nice Subarray](https://leetcode.com/problems/longest-nice-subarray/discuss/2527496/Python-Sliding-Window)
- [2398. Maximum Number of Robots Within Budget](https://leetcode.com/problems/maximum-number-of-robots-within-budget/discuss/2524838/Python-Sliding-Window-O(n))
- [2024. Maximize the Confusion of an Exam](https://leetcode.com/problems/maximize-the-confusion-of-an-exam/discuss/1499049/JavaC%2B%2BPython-Sliding-Window-strict-O(n))
- [1838. Frequency of the Most Frequent Element](https://leetcode.com/problems/frequency-of-the-most-frequent-element/discuss/1175090/JavaC%2B%2BPython-Sliding-Window)
- [1493. Longest Subarray of 1's After Deleting One Element](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/discuss/708112/JavaC%2B%2BPython-Sliding-Window-at-most-one-0)
- [1425. Constrained Subsequence Sum](https://leetcode.com/problems/constrained-subsequence-sum/discuss/597751/JavaC++Python-O(N)-Decreasing-Deque)
- [1358. Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/discuss/516977/JavaC++Python-Easy-and-Concise)
- [1248. Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/discuss/419378/JavaC%2B%2BPython-Sliding-Window-atMost(K)-atMost(K-1))
- [1234. Replace the Substring for Balanced String](https://leetcode.com/problems/replace-the-substring-for-balanced-string/discuss/408978/javacpython-sliding-window/)
- [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/discuss/247564/JavaC%2B%2BPython-Sliding-Window)
- [930. Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/discuss/186683/)
- [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/discuss/523136/JavaC%2B%2BPython-Sliding-Window)
- [904. Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/discuss/170740/Sliding-Window-for-K-Elements)
- [862. Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/discuss/143726/C%2B%2BJavaPython-O(N)-Using-Deque)
- [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/discuss/278271/JavaC%2B%2BPython-Sliding-Window-just-O(n))
- [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/discuss/433123/JavaC++Python-Sliding-Window)

_Explanation source: [original post](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/solutions/6232195/)_

```java
import java.util.*;

public class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1 {
    public long maximumCoins(int[][] A, int k) {
            Arrays.sort(A, (a, b) -> a[0] - b[0]);
            int n = A.length;
    
            // Start at A[i][0]
            long res = 0, cur = 0;
            for (int i = 0, j = 0; i < n; ++i) {
                while (j < n && A[j][1] <= A[i][0] + k - 1) {
                    cur += 1L * (A[j][1] - A[j][0] + 1) * A[j][2];
                    j++;
                }
                if (j < n) {
                    long part = 1L * Math.max(0, A[i][0] + k - 1 - A[j][0] + 1) * A[j][2];
                    res = Math.max(res, cur + part);
                }
                cur -= 1L * (A[i][1] - A[i][0] + 1) * A[i][2];
            }
    
            // End at A[i][1]
            cur = 0;
            for (int i = 0, j = 0; i < n; ++i) {
                cur += 1L * (A[i][1] - A[i][0] + 1) * A[i][2];
                while (A[j][1] < A[i][1] - k + 1) {
                    cur -= 1L * (A[j][1] - A[j][0] + 1) * A[j][2];
                    j++;
                }
                long part = 1L * Math.max(0, A[i][1] - k - A[j][0] + 1) * A[j][2];
                res = Math.max(res, cur - part);
            }
    
            return res;
        }
}
```

### 💡 Approach 2: Java | Fixing Start/End - Prefix | Sliding Window | 2 - Approaches — [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2.java`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2.java)

#### 📝 Explanation

**Intuition**

Try to Fix the one position(start/end) and other postion will be ((start+k-1)/end-k+1) and for that postion find the index from coins segment and get the sum between them using prefix

**Approach 1**

For Each Coins Segement fixed start and end if **we fixed the start then our end will be start+k-1** and for reqEnd find highest index in coins which start<=reqEnd and vice versa.

**Complexity**

- Time complexity: O(N*log(N))

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Approach 2**

Try to Pick Every Segment and if the windowSize exceed the k then we have remove segment from starting and before removing calculate answer for fixing start[left] or end[right].

**Complexity**

- Time complexity: O(N*log(N))

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/solutions/6233138/)_

```java
import java.util.*;

public class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2 {
    public long maximumCoins(int[][] coins, int k) {
        int n = n=coins.length;
        Arrays.sort(coins, (a, b)->a[0]-b[0]);
        long[] prefix = prefix(coins, n);
        //System.out.println(Arrays.toString(prefix));
        
        long maxCoins = 0;
        for(int i=0;i<n;i++){
            int start = coins[i][0], end = coins[i][1];
            int reqEnd = start+k-1, reqStart = end-k+1;

            // Cost For start to reqEnd(start+k-1);
            // Find highest index which l<=reqEnd
            int ub = upperBound(coins, n, reqEnd);
            if(ub != -1) {
                long totoalCoins1 = prefix[ub+1] - prefix[i];
                long extraCoins1 = coins[ub][2] * 1l * Math.max(coins[ub][1]-reqEnd, 0);
                maxCoins = Math.max(maxCoins, totoalCoins1 - extraCoins1);
            }
            

            // Cost For reqStart(end-k+1) to end;
            // Find smallest index which h>=reqStart
            int lb = lowerBound(coins, n, reqStart);
            if(lb < n) {
                long totoalCoins2 = prefix[i+1] - prefix[lb];
                long extraCoins2 = coins[lb][2] * 1l * Math.max(reqStart-coins[lb][0], 0);
                maxCoins = Math.max(maxCoins, totoalCoins2 - extraCoins2);
            }
        }
        return maxCoins;

    }

    private long[] prefix(int[][] coins, int n){
        long[] pre = new long[n+1];
        for(int i=0;i<n;i++){
            pre[i+1] = pre[i] + coins[i][2]*1l*(coins[i][1]-coins[i][0]+1);
        }
        return pre;
    }

    public int lowerBound(int[][] arr, int n, int x) {
        int l = 0, h = n - 1;
        while (l <= h) {
            int m = l + (h - l) / 2;
            if (arr[m][1] >= x) {
                h = m - 1;
            } else
                l = m + 1;
        }
        return l;
    }

    public int upperBound(int[][] arr, int n, int x) {
        int l = 0, h = n - 1;
        while (l <= h) {
            int m = l + (h - l) / 2;
            if (arr[m][0] <= x) {
                l = m + 1;
            } else
                h = m - 1;
        }
        return h;
    }
}
```

### 💡 Approach 3: Clean readable code using HashMaps  — [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3.java`](./Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(NLogN)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/solutions/6233814/)_

```java
import java.util.*;

public class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3 {
    public long maximumCoins(int[][] coins, int k) {
        Arrays.sort(coins, (a, b) -> a[0] - b[0]);
        int n = coins.length;
        long[] prefixSum = new long[n]; // Prefix sum array
        prefixSum[0] = (coins[0][1] - coins[0][0] + 1) * (long) coins[0][2];

        // Build prefix sum array
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + (coins[i][1] - coins[i][0] + 1) * (long) coins[i][2];
        }

        TreeMap<Integer, int[]> map = new TreeMap<>(); // Key: left, Value: {right, coins, index}
        for (int i = 0; i < n; i++) {
            map.put(coins[i][0], new int[]{coins[i][1], coins[i][2], i});
        }

        long max = 0;
        // my optimal k window will either end at ith interval or will start from ith interval, the optimal window will never span two intervals paritially
        for (int i = 0; i < n; i++) {
            max = Math.max(max, Math.max(
                value(map, prefixSum, coins[i][1] - k + 1, coins[i][1], false),
                value(map, prefixSum, coins[i][0], coins[i][0] + k - 1, true)
            ));
        }
        return max;
    }

    public long value(TreeMap<Integer, int[]> map, long[] prefixSum, int left, int right, boolean forward) {
        Map.Entry<Integer, int[]> startEntry = map.floorEntry(left) ;
        if (startEntry == null) return 0;

        Map.Entry<Integer, int[]> endEntry =  map.floorEntry(right);
        if (endEntry == null) return 0;

        int startIndex = startEntry.getValue()[2];
        int endIndex = endEntry.getValue()[2];

        long totalCoins = prefixSum[endIndex] - (startIndex > 0 ? prefixSum[startIndex - 1] : 0);

        if (forward) {
            // Adjust for partial interval at the end
            if (endEntry.getValue()[0] > right) {
                long excessLength = endEntry.getValue()[0] - right;
                totalCoins -= excessLength * (long) endEntry.getValue()[1];
            }
        } else {
            // Adjust for partial interval at the start
            if (startEntry.getKey() < left) {
                long excessLength = left - startEntry.getKey();
                totalCoins -= excessLength * (long) startEntry.getValue()[1];
            }
        }

        return totalCoins;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3413_maximum_coins_from_k_consecutive_bags/java/Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1Test.java)
- [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3413_maximum_coins_from_k_consecutive_bags/java/Solution3413_MaximumCoinsFromKConsecutiveBags_Approach2Test.java)
- [`Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3413_maximum_coins_from_k_consecutive_bags/java/Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
