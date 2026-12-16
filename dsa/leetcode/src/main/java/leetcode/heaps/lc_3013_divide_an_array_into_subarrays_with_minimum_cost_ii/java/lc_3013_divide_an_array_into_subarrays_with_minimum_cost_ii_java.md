<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3013 — Divide an Array Into Subarrays With Minimum Cost II

### *Heaps & Priority Queues · Array, Hash Table, Sliding Window, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3013** | 🔴 Hard | Array, Hash Table, Sliding Window, Heap (Priority Queue) | [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1.java`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1.java) · [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2.java`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2.java) · [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3.java`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of integers `nums` of length `n`, and two **positive** integers `k` and `dist`.

The **cost** of an array is the value of its **first** element. For example, the cost of `[1,2,3]` is `1` while the cost of `[3,4,1]` is `3`.

You need to divide `nums` into `k` **disjoint contiguous** subarrays, such that the difference between the starting index of the **second** subarray and the starting index of the `kth` subarray should be **less than or equal to** `dist`. In other words, if you divide `nums` into the subarrays `nums[0..(i_1 - 1)], nums[i_1..(i_2 - 1)], ..., nums[i_k-1..(n - 1)]`, then `i_k-1 - i_1 <= dist`.

Return _the**minimum** possible sum of the cost of these_ _subarrays_.

**Example 1:**
    
    
    **Input:** nums = [1,3,2,6,4,2], k = 3, dist = 3
    **Output:** 5
    **Explanation:** The best possible way to divide nums into 3 subarrays is: [1,3], [2,6,4], and [2]. This choice is valid because i_k-1 - i_1 is 5 - 2 = 3 which is equal to dist. The total cost is nums[0] + nums[2] + nums[5] which is 1 + 2 + 2 = 5.
    It can be shown that there is no possible way to divide nums into 3 subarrays at a cost lower than 5.
    

**Example 2:**
    
    
    **Input:** nums = [10,1,2,2,2,1], k = 4, dist = 3
    **Output:** 15
    **Explanation:** The best possible way to divide nums into 4 subarrays is: [10], [1], [2], and [2,2,1]. This choice is valid because i_k-1 - i_1 is 3 - 1 = 2 which is less than dist. The total cost is nums[0] + nums[1] + nums[2] + nums[3] which is 10 + 1 + 2 + 2 = 15.
    The division [10], [1], [2,2,2], and [1] is not valid, because the difference between i_k-1 and i_1 is 5 - 1 = 4, which is greater than dist.
    It can be shown that there is no possible way to divide nums into 4 subarrays at a cost lower than 15.
    

**Example 3:**
    
    
    **Input:** nums = [10,8,18,9], k = 3, dist = 1
    **Output:** 36
    **Explanation:** The best possible way to divide nums into 3 subarrays is: [10], [8], and [18,9]. This choice is valid because i_k-1 - i_1 is 2 - 1 = 1 which is equal to dist.The total cost is nums[0] + nums[1] + nums[2] which is 10 + 8 + 18 = 36.
    The division [10], [8,18], and [9] is not valid, because the difference between i_k-1 and i_1 is 3 - 1 = 2, which is greater than dist.
    It can be shown that there is no possible way to divide nums into 3 subarrays at a cost lower than 36.
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `3 <= k <= n`
  * `k - 2 <= dist <= n - 2`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1.java`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1.java)

```java
import java.util.*;

class Container {

    private int k;
    private int st1Size;
    private int st2Size;
    // st1 saves the k smallest values, st2 saves the other values
    private TreeMap<Integer, Integer> st1;
    private TreeMap<Integer, Integer> st2;
    // sm represents the sum of the first k smallest elements
    private long sm;

    public Container(int k) {
        this.k = k;
        this.st1 = new TreeMap<>();
        this.st2 = new TreeMap<>();
        this.sm = 0;
        this.st1Size = 0;
        this.st2Size = 0;
    }

    private void removeOne(TreeMap<Integer, Integer> map, int key) {
        int count = map.get(key);
        if (count == 1) {
            map.remove(key);
        } else {
            map.put(key, count - 1);
        }
    }

    private void addOne(TreeMap<Integer, Integer> map, int key) {
        map.put(key, map.getOrDefault(key, 0) + 1);
    }

    private void adjust() {
        while (st1Size < k && !st2.isEmpty()) {
            int x = st2.firstKey();
            addOne(st1, x);
            st1Size++;
            sm += x;
            removeOne(st2, x);
            st2Size--;
        }
        while (st1Size > k) {
            int x = st1.lastKey();
            addOne(st2, x);
            st2Size++;
            removeOne(st1, x);
            st1Size--;
            sm -= x;
        }
    }

    // insert element x
    public void add(int x) {
        if (!st2.isEmpty() && x >= st2.firstKey()) {
            addOne(st2, x);
            st2Size++;
        } else {
            addOne(st1, x);
            st1Size++;
            sm += x;
        }
        adjust();
    }

    // delete element x
    public void erase(int x) {
        if (st1.containsKey(x)) {
            removeOne(st1, x);
            st1Size--;
            sm -= x;
        } else if (st2.containsKey(x)) {
            removeOne(st2, x);
            st2Size--;
        }
        adjust();
    }

    // sum of the first k smallest elements
    public long sum() {
        return sm;
    }
}

public class Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1 {

    public long minimumCost(int[] nums, int k, int dist) {
        int n = nums.length;
        Container cnt = new Container(k - 2);
        for (int i = 1; i < k - 1; i++) {
            cnt.add(nums[i]);
        }

        long ans = cnt.sum() + nums[k - 1];
        for (int i = k; i < n; i++) {
            int j = i - dist - 1;
            if (j > 0) {
                cnt.erase(nums[j]);
            }
            cnt.add(nums[i - 1]);
            ans = Math.min(ans, cnt.sum() + nums[i]);
        }

        return ans + nums[0];
    }
}
```

### 💡 Approach 2: Step by Step 🦉 — [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2.java`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2.java)

#### 📝 Explanation

**TIP**

Solve easier and standard problems first:
https://leetcode.com/problems/sliding-window-median/description/
**Key idea**

The key idea is to fix a position $i > 0$ and assume that in the optimal solution the first subarray starts at position $0$, the second subarray starts at position $\ge i$, while the last, $k$-th, subarray starts before position $i+dist$.

In other words, we have a range of positions $[i, i + dist]$ from which we can choose the starts of the 2nd, 3rd, ... k-th subarray.
Obviously the most optimal choice is to choose the smallest $k-1$ elements in the range(subarray of $nums$) $[i, i + dist]$

Notice that if we do this for each $i$, the range is simply a window that is moving, and we are interested in the $k-1$th lowest elements in that window.

The rest of the solution is how to do this efficiently.

**Lowest K elements in a sliding window**

We need to be able to have a window of some fixed size, let's say $w$ elements, and keep track of the sum of the smallest $k$ elements in the window(we would assume $k\leq w$).

To be able to do this efficiently, we would maintain two sets - more correctly, multisets.

In the first set - let's call it $low$ - we would maintain the lowest $k$ elements in the window.
In the second set - let's call it $high$ - we would keep the other $w-k$ elements.

Usually, when doing a sliding window, we need some data structure that would efficiently do two types of operations:

* $add()$ - when expanding the window to the right, we need to be able to insert an element $x$ in the window.
* $remove()$ - at the same time, we need to shrink the window from the left, i.e., remove an element $x$ from the window.

The key element in implementing this structure is how we balance the $low$ and $high$ sets; i.e., we want the $low$ set to have exactly $k$ elements when the window has size $\ge k$.

For this reason we are introducing the function $rebalance()$:

Note that we keep $sumLow$, which is the sum of the elements in the $low$ set. Every time we add an element to the set $low$, we increase the sum; every time we remove an element, we decrease the sum.

The $add$ function is quite simple now to implement:

If the value $x$ that we are trying to insert is smaller than or equal to the maximum element in the $low$ set, $x$ should definitely be inserted into the $low$ set; otherwise, we insert it into the $high$ set. This way, we guarantee that all of the elements in the $low$ set are smaller than the elements in the $high$ set.
After the insertion, we call the function $rebalance$ to maintain the structure.

The $remove$ function is quite similar:

We need to check whether the element $x$ we are trying to remove is in the $low$ or $high$ set, and then remove it from the set it is in. After that we call $rebalance$.

_Explanation source: [original post](https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-ii/solutions/7544281/)_

```java
import java.util.*;

public class Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2 {
    static class SmartWindow {
        int K;
        TreeMap<Integer, Integer> low = new TreeMap<>();
        TreeMap<Integer, Integer> high = new TreeMap<>();
        long sumLow = 0;
        int szLow = 0, szHigh = 0;
        SmartWindow(int k){
            this.K = k;
        }
        int windowSize(){
            return szLow + szHigh;
        }
        private void addMap(TreeMap<Integer, Integer> mp, int x){
            mp.put(x, mp.getOrDefault(x, 0) + 1);
        }
        private boolean removeMap(TreeMap<Integer, Integer> mp, int x){
            Integer c = mp.get(x);
            if (c == null) return false;
            if (c == 1) mp.remove(x);
            else mp.put(x, c - 1);
            return true;
        }
        private int popLast(TreeMap<Integer, Integer> mp){
            int x = mp.lastKey();
            removeMap(mp, x);
            return x;
        }
        private int popFirst(TreeMap<Integer, Integer> mp){
            int x = mp.firstKey();
            removeMap(mp, x);
            return x;
        }
        void rebalance(){
            int need = Math.min(K, windowSize());
            while(szLow > need){
                int x = popLast(low);
                szLow --;
                sumLow -= x;
                addMap(high, x);
                szHigh ++;
            }
            while(szLow < need && szHigh > 0){
                int x = popFirst(high);
                szHigh --;
                addMap(low, x);
                szLow ++;
                sumLow += x;
            }
        }
        void add(int x){
            if(szLow == 0){
                addMap(low, x);
                szLow ++;
                sumLow += x;
            }
            else{
                int mxLow = low.lastKey();
                if(x <= mxLow){
                    addMap(low, x);
                    szLow ++;
                    sumLow += x;
                }
                else {
                    addMap(high, x);
                    szHigh ++;
                }
            }
            rebalance();
        }
        void remove(int x){
            if(removeMap(low, x)){
                szLow --;
                sumLow -= x;
            }
            else if(removeMap(high, x)){
                szHigh --;
            }
            rebalance();
        }
        long query(){
            return sumLow;
        }
    }

    public long minimumCost(int[] nums, int k, int dist) {
        int n = nums.length;
        k -= 1;
        SmartWindow window = new SmartWindow(k);

        for(int i = 1; i <= 1 + dist; i ++){
            window.add(nums[i]);
        }
        long ans = window.query();

        for(int i = 2; i + dist < n; i ++){
            window.remove(nums[i - 1]);
            window.add(nums[i + dist]);
            ans = Math.min(ans, window.query());
        }
        return ans + nums[0];
    }
}
```

### 💡 Approach 3: Binary Indexed Tree (BIT) with Binary Lifting approach to ensure a 100% performance score. — [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3.java`](./Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks to divide the array into $k$ subarrays. The first element nums[0] is always the cost of the first subarray. We need to pick $k-1$ other starting indices $i_1, i_2, \dots, i_{k-1}$ such that $i_{k-1} - i_1 \leq dist$. This means we need to find the $k-1$ smallest elements within a sliding window of size $dist+1$ that starts after the first element.

Join [Telegram](https://t.me/leetcodelab) for daily coding insights and stay updated!

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Coordinate Compression: Since values in nums can be up to $10^9$, we map them to their relative ranks ($1$ to $M$) to use them as indices in a Fenwick Tree.

2. Dual Fenwick Trees (BIT): We maintain two BITs: bitCount to track the frequency of numbers in the current window, and bitSum to track their actual values.

3. Binary Lifting: Instead of a $O(\log^2 N)$ search, we use Binary Lifting on the BIT to find the sum of the $k-1$ smallest elements in $O(\log N)$.

4. Sliding Window: As we iterate through the array, we add the current element to the BIT and remove the element that is more than dist indices away.

**Complexity**

- Time complexity: $O(n \log n)$ due to initial sorting and BIT operations for each element.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(n)$ to store the BIT arrays and unique values.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-ii/solutions/7544813/)_

```java
import java.util.*;

public class Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3 {
    public long minimumCost(int[] nums, int k, int dist) {
        int n = nums.length;
        int targetK = k - 1;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[m++] = sorted[i];
        }

        long[] bitSum = new long[m + 1];
        int[] bitCount = new int[m + 1];
        int maxPow2 = Integer.highestOneBit(m);

        long minExtra = Long.MAX_VALUE;
        for (int i = 1; i < n; i++) {
            int rank = Arrays.binarySearch(sorted, 0, m, nums[i]) + 1;
            update(rank, nums[i], 1, bitSum, bitCount, m);
            if (i > dist + 1) {
                int oldRank = Arrays.binarySearch(sorted, 0, m, nums[i - dist - 1]) + 1;
                update(oldRank, -nums[i - dist - 1], -1, bitSum, bitCount, m);
            }
            if (i >= targetK) {
                minExtra = Math.min(minExtra, query(targetK, bitSum, bitCount, sorted, m, maxPow2));
            }
        }
        return nums[0] + minExtra;
    }

    private void update(int idx, int val, int cnt, long[] bSum, int[] bCnt, int m) {
        for (; idx <= m; idx += idx & -idx) {
            bSum[idx] += val;
            bCnt[idx] += cnt;
        }
    }

    private long query(int k, long[] bSum, int[] bCnt, int[] sorted, int m, int maxPow2) {
        int idx = 0, curCnt = 0;
        long curSum = 0;
        for (int i = maxPow2; i > 0; i >>= 1) {
            if (idx + i <= m && curCnt + bCnt[idx + i] < k) {
                idx += i;
                curCnt += bCnt[idx];
                curSum += bSum[idx];
            }
        }
        if (curCnt < k) curSum += (long) (k - curCnt) * sorted[idx];
        return curSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii/java/Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach1Test.java)
- [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii/java/Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach2Test.java)
- [`Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii/java/Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
