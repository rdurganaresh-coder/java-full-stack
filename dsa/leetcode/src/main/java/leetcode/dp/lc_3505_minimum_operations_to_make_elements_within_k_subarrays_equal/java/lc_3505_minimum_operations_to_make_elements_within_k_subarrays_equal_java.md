<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3505 — Minimum Operations to Make Elements Within K Subarrays Equal

### *Dynamic Programming · Array, Hash Table, Math, Dynamic Programming, Sliding Window, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3505** | 🔴 Hard | Array, Hash Table, Math, Dynamic Programming, Sliding Window, Heap (Priority Queue) | [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1.java`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1.java) · [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2.java`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2.java) · [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3.java`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers, `x` and `k`. You can perform the following operation any number of times (**including zero**):

  * Increase or decrease any element of `nums` by 1.



Return the **minimum** number of operations needed to have **at least** `k` _non-overlapping subarrays_ of size **exactly** `x` in `nums`, where all elements within each subarray are equal.

**Example 1:**

**Input:** nums = [5,-2,1,3,7,3,6,4,-1], x = 3, k = 2

**Output:** 8

**Explanation:**

  * Use 3 operations to add 3 to `nums[1]` and use 2 operations to subtract 2 from `nums[3]`. The resulting array is `[5, 1, 1, 1, 7, 3, 6, 4, -1]`.
  * Use 1 operation to add 1 to `nums[5]` and use 2 operations to subtract 2 from `nums[6]`. The resulting array is `[5, 1, 1, 1, 7, 4, 4, 4, -1]`.
  * Now, all elements within each subarray `[1, 1, 1]` (from indices 1 to 3) and `[4, 4, 4]` (from indices 5 to 7) are equal. Since 8 total operations were used, 8 is the output.



**Example 2:**

**Input:** nums = [9,-2,-2,-2,1,5], x = 2, k = 2

**Output:** 3

**Explanation:**

  * Use 3 operations to subtract 3 from `nums[4]`. The resulting array is `[9, -2, -2, -2, -2, 5]`.
  * Now, all elements within each subarray `[-2, -2]` (from indices 1 to 2) and `[-2, -2]` (from indices 3 to 4) are equal. Since 3 operations were used, 3 is the output.



**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `-10^6 <= nums[i] <= 10^6`
  * `2 <= x <= nums.length`
  * `1 <= k <= 15`
  * `2 <= k * x <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1.java`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1.java)

```java
import java.util.*;

public class Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1 {

    private static class DualHeap {

        PriorityQueue<Integer> left = new PriorityQueue<>(
            Comparator.reverseOrder()
        );
        PriorityQueue<Integer> right = new PriorityQueue<>();
        Map<Integer, Integer> delayed = new HashMap<>();
        int leftSize = 0,
            rightSize = 0;
        long sumL = 0,
            sumR = 0;

        void prune(PriorityQueue<Integer> heap) {
            while (
                !heap.isEmpty() && delayed.getOrDefault(heap.peek(), 0) > 0
            ) {
                int num = heap.poll();
                delayed.put(num, delayed.get(num) - 1);
            }
        }

        void balance() {
            if (leftSize > rightSize + 1) {
                int num = left.poll();
                right.offer(num);
                sumR += num;
                sumL -= num;
                ++rightSize;
                --leftSize;
                prune(left);
            } else if (rightSize > leftSize) {
                int num = right.poll();
                left.offer(num);
                sumL += num;
                sumR -= num;
                ++leftSize;
                --rightSize;
                prune(right);
            }
        }

        void add(int num) {
            if (left.isEmpty() || num <= left.peek()) {
                left.offer(num);
                ++leftSize;
                sumL += num;
            } else {
                right.offer(num);
                ++rightSize;
                sumR += num;
            }
            balance();
        }

        void remove(int num) {
            delayed.put(num, delayed.getOrDefault(num, 0) + 1);
            if (num <= left.peek()) {
                --leftSize;
                sumL -= num;
                if (num == left.peek()) {
                    prune(left);
                }
            } else {
                --rightSize;
                sumR -= num;
                if (num == right.peek()) {
                    prune(right);
                }
            }
            balance();
        }
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        DualHeap heaps = new DualHeap();
        long[] ops = new long[n];
        for (int i = 0; i < n; ++i) {
            heaps.add(nums[i]);
            if (i >= x) {
                heaps.remove(nums[i - x]);
            }
            if (i >= x - 1) {
                long mid = heaps.left.peek();
                ops[i] =
                    heaps.sumR -
                    heaps.sumL +
                    mid * (heaps.leftSize - heaps.rightSize);
            }
        }

        long[][] dp = new long[n][k + 1];
        for (int i = 0; i < n; ++i) {
            Arrays.fill(dp[i], Long.MAX_VALUE);
            dp[i][0] = 0;
        }
        for (int j = 1; j <= k; ++j) {
            if (j == 1) {
                dp[x - 1][j] = ops[x - 1];
            } else {
                dp[j * x - 1][j] = dp[(j - 1) * x - 1][j - 1] + ops[j * x - 1];
            }
        }
        for (int j = 1; j <= k; ++j) {
            for (int i = j * x; i < n; ++i) {
                dp[i][j] = Math.min(dp[i - x][j - 1] + ops[i], dp[i - 1][j]);
            }
        }
        return dp[n - 1][k];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2.java`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2.java)

```java
import java.util.*;

public class Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2 {

    private static class MultiSet {

        TreeMap<Integer, Integer> counts = new TreeMap<>();
        int size = 0;
        long sum = 0;

        void add(int value) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
            ++size;
            sum += value;
        }

        void remove(int value) {
            int count = counts.get(value);
            if (count == 1) {
                counts.remove(value);
            } else {
                counts.put(value, count - 1);
            }
            --size;
            sum -= value;
        }

        int min() {
            return counts.firstKey();
        }

        int max() {
            return counts.lastKey();
        }
    }

    private long[] getCosts(int[] nums, int x) {
        int n = nums.length;
        long[] ops = new long[n];
        MultiSet left = new MultiSet();
        MultiSet right = new MultiSet();

        for (int i = 0; i < n; ++i) {
            int value = nums[i];
            if (left.size == 0 || value <= left.max()) {
                left.add(value);
            } else {
                right.add(value);
            }
            if (i >= x) {
                value = nums[i - x];
                if (left.counts.containsKey(value)) {
                    left.remove(value);
                } else {
                    right.remove(value);
                }
            }
            if (left.size > right.size + 1) {
                value = left.max();
                left.remove(value);
                right.add(value);
            } else if (left.size < right.size) {
                value = right.min();
                right.remove(value);
                left.add(value);
            }
            if (i >= x - 1) {
                long mid = left.max();
                ops[i] =
                    mid * left.size - left.sum + right.sum - mid * right.size;
            }
        }
        return ops;
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        long[] ops = getCosts(nums, x);
        long[] pre = new long[n + 1];
        long[] cur = new long[n + 1];

        for (int j = 1; j <= k; ++j) {
            Arrays.fill(cur, Long.MAX_VALUE);
            for (int i = j * x; i <= n; ++i) {
                cur[i] = Math.min(cur[i - 1], pre[i - x] + ops[i - 1]);
            }
            long[] temp = pre;
            pre = cur;
            cur = temp;
        }
        return pre[n];
    }
}
```

### 💡 Approach 3: ✅ The Median Strikes Back | Sliding Median + DP | Beats 100% — [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3.java`](./Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3.java)

#### 📝 Explanation

**Intuition**

Two steps: find the cost of every window of size , then pick the cheapest  that don't overlap.

**A pair costs its gap.** Making two values equal takes at least the distance between them, and any target between them reaches exactly that.

**Pair a window from the outside in.** Sort it, then pair the smallest value with the largest, the second smallest with the second largest, and so on. The median sits between every pair, so each pair pays only its gap. In an odd window the middle value is the median, so it pays nothing.

These are the two windows Example 1 picks: . Choosing the median is the result from [Part II](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/solutions/8598028/all-you-need-is-the-median-proof-sort-on-a7a3/), now inside every window.

**So a window costs its larger half minus its smaller half.**
$$\text{cost} = (\text{sum of the } h \text{ largest}) - (\text{sum of the } h \text{ smallest}), \qquad h = \lfloor x / 2 \rfloor$$

**Only the smaller half needs a sum.** Track , the sum of the  smallest values. The larger half is the window's total minus , minus the middle value when  is odd.

**Sliding changes only the boundary.** Each step right adds one value and removes one, so  changes in only two cases. With  the low half is just the smallest value.

If the new value is smaller than the largest value of the low half, it takes that value's place:

If the leaving value was in the low half, the smallest value of the high half moves down:

**Picking  windows is a DP over prefixes.** Costs are never negative, so "at least " means exactly .

Let  be the cheapest way to fit  windows into the first  elements. Either element  is left out, or a window ends there and the other  fit before it:
$$\text{best}_j[i] = \min\left(\text{best}_j[i-1],\ \text{best}_{j-1}[i-x] + \text{cost}[i-x]\right)$$

Each layer is a running minimum of the previous layer shifted by  plus the costs, built  times.

**The DP keeps one layer.**  starts as zeros, for no windows yet. Each of the  passes builds  copies of , then  for every start : a window on  after the best placement inside .  turns that into a running minimum. After  passes,  is the answer.

**Approach**

There is a lot of code so I will explain it step by step following the intuition:  finds the cost of one window at a time, and the DP picks  of them.

** sorts the first window.**

 is the size of each half, and  is  when the window has a middle value.  is the sum of the low half,  the sum of the whole window. In sorted order,  is the largest value of the low half and  is the one right after it.

** reads both halves off the boundary.**

The larger half is , minus the middle value if there is one. Subtracting  once more gives the larger half minus the smaller half. For  that's .

** adds the new value first.**

If  is smaller than the largest value of the low half, it takes that value's place, so  gains  and loses . Otherwise  goes into the high half and  stays the same. In , , so  goes from  to .

**Then it removes the old value.**

If  is in the low half,  moves down to fill its place, so  loses  and gains . In , , so  moves down and  goes from  to . When  equals the boundary value, it doesn't matter which copy is removed, because the sums are the same.

Each  reads the boundary just before its own change. Then  is updated and  returns the new cost.

** finds every window's cost in one line.**

 pairs each leaving value with the entering one, so  is the cost of .

**Then DP adds one window per pass.**

-  starts as zeros, because placing no windows costs nothing.
-  places a window on  after the best placement inside . That candidate belongs at index , which is why  copies of  come first: no window fits in fewer than  elements.
-  takes a running minimum, so  can also leave element  uncovered and keep .

After  passes,  covers the whole array.

**Complexity**

**Time $$O(n \log x + nk)$$**
Each of the  slides is one add, one remove and a few lookups by position in a  of about  values,  each. The DP makes  passes over  values.

**Space $$O(n)$$**
The costs and one DP layer take , and the window holds  values.

--------

**Bonus: numpy | every window at once | Beats 100%**

**No sliding, every window at once.** numpy is fast when one step runs on all windows together, so each window is asked directly for  and its middle value.

**A wavelet matrix answers that.** Replace the values by their ranks . Then, bit by bit from the top, move the -bit values to the front, keeping their order, and store their running counts and sums.

**Each window walks down the bits.** At each bit, its -bit values are all smaller than its -bit values. If the value we want is among them, go left. Otherwise add their sum to  and go right. After the last bit, the window points at its middle value.

- Time: $$O(n \log n + nk)$$, with  vectorized passes to build and to walk, plus  for the DP
- Space: $$O(n \log n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-elements-within-k-subarrays-equal/solutions/8600940/)_

```java
import java.util.*;

class Window {
    private final int[] nums;
    private final int x, odd;
    private final Comparator<Integer> order;  // by value, then by index
    private final TreeSet<Integer> s;         // indices of the window
    private int mid;                          // index of the (h+1)-th smallest: everything before it is the low half
    private long low, total;

    Window(int[] nums, int x) {
        this.nums = nums;
        this.x = x;
        odd = x & 1;
        order = (a, b) -> nums[a] != nums[b] ? Integer.compare(nums[a], nums[b]) : Integer.compare(a, b);
        s = new TreeSet<>(order);
        for (int i = 0; i < x; i++) {
            s.add(i);
            total += nums[i];
        }
        Iterator<Integer> it = s.iterator();
        for (int i = 0; i < x / 2; i++)
            low += nums[it.next()];
        mid = it.next();
    }

    long cost() {  // larger half minus smaller half
        return total - 2 * low - (long) odd * nums[mid];
    }

    long slide(int in) {
        int out = in - x;
        s.add(in);
        if (order.compare(in, mid) < 0) {  // in joins the low half and pushes its largest up
            mid = s.lower(mid);
            low += nums[in] - nums[mid];
        }
        if (order.compare(out, mid) < 0) {  // out leaves the low half: mid moves down into it
            low += nums[mid] - nums[out];
            mid = s.higher(mid);
        } else if (out == mid) {
            mid = s.higher(mid);
        }
        s.remove(out);
        total += nums[in] - nums[out];
        return cost();
    }
}

public class Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3 {
    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        Window win = new Window(nums, x);
        long[] cost = new long[n - x + 1];
        cost[0] = win.cost();
        for (int i = x; i < n; i++)
            cost[i - x + 1] = win.slide(i);

        long[] best = new long[n + 1];  // best[i]: min ops for the windows placed so far inside nums[0..i)
        for (int j = 0; j < k; j++) {
            long[] layer = new long[n + 1];
            Arrays.fill(layer, 0, x, Long.MAX_VALUE / 2);
            for (int i = x; i <= n; i++)
                layer[i] = Math.min(layer[i - 1], best[i - x] + cost[i - x]);
            best = layer;
        }
        return best[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal/java/Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach1Test.java)
- [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal/java/Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach2Test.java)
- [`Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3505_minimum_operations_to_make_elements_within_k_subarrays_equal/java/Solution3505_MinimumOperationsToMakeElementsWithinKSubarraysEqual_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
