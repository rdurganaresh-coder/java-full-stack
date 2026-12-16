<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3420 — Count Non-Decreasing Subarrays After K Operations

### *Trees & Tries · Array, Stack, Segment Tree, Queue, Sliding Window, Monotonic Stack, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3420** | 🔴 Hard | Array, Stack, Segment Tree, Queue, Sliding Window, Monotonic Stack, Monotonic Queue | [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1.java`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1.java) · [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2.java`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2.java) · [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3.java`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of `n` integers and an integer `k`.

For each subarray of `nums`, you can apply **up to** `k` operations on it. In each operation, you increment any element of the subarray by 1.

**Note** that each subarray is considered independently, meaning changes made to one subarray do not persist to another.

Return the number of subarrays that you can make **non-decreasing** ​​​​​after performing at most `k` operations.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous element, if it exists.

**Example 1:**

**Input:** nums = [6,3,1,2,4,4], k = 7

**Output:** 17

**Explanation:**

Out of all 21 possible subarrays of `nums`, only the subarrays `[6, 3, 1]`, `[6, 3, 1, 2]`, `[6, 3, 1, 2, 4]` and `[6, 3, 1, 2, 4, 4]` cannot be made non-decreasing after applying up to k = 7 operations. Thus, the number of non-decreasing subarrays is `21 - 4 = 17`.

**Example 2:**

**Input:** nums = [6,3,1,3,6], k = 4

**Output:** 12

**Explanation:**

The subarray `[3, 1, 3, 6]` along with all subarrays of `nums` with three or fewer elements, except `[6, 3, 1]`, can be made non-decreasing after `k` operations. There are 5 subarrays of a single element, 4 subarrays of two elements, and 2 subarrays of three elements except `[6, 3, 1]`, so there are `1 + 5 + 4 + 2 = 12` subarrays that can be made non-decreasing.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1.java`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1.java)

```java
import java.util.*;

public class Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1 {

    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        long ans = 0;
        long operations = 0;
        // Maintain the window maximum with a priority queue
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        // Record the set of elements covered by this index
        List<List<Integer>> cnt = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            cnt.add(new ArrayList<>());
        }
        // Index of the first greater-or-equal element to the right
        int[] pos = new int[n];
        Arrays.fill(pos, n);
        // Decreasing monotonic stack
        Deque<Integer> st = new ArrayDeque<>();

        for (int left = 0, right = 0; right < n; right++) {
            // Maintain the monotonic stack
            while (!st.isEmpty() && nums[right] >= nums[st.peek()]) {
                pos[st.peek()] = right;
                st.pop();
            }
            // The stack top is the nearest greater element to the left of nums[right]
            if (!st.isEmpty()) {
                cnt.get(st.peek()).add(right);
            }
            st.push(right);

            // The priority queue front is the window maximum
            q.offer(new int[] { nums[right], right });
            // Adding nums[right] increases the operation count
            operations += Math.max(0, q.peek()[0] - nums[right]);

            // The minimum operation count exceeds k; shrink the window
            while (operations > k) {
                // Removing nums[left] from the window decreases the operation count
                for (int i : cnt.get(left)) {
                    // Subtract the contribution
                    operations -=
                        (long) (nums[left] - nums[i]) *
                        (Math.min(pos[i], right + 1) - i);
                }
                left++;
            }

            // Remove elements with indices less than left from the priority queue
            while (!q.isEmpty() && q.peek()[1] < left) {
                q.poll();
            }

            // There are right - left + 1 valid contiguous subarrays ending at right
            ans += right - left + 1;
        }

        return ans;
    }
}
```

### 💡 Approach 2: ✅ Just Add Water | Sliding Window + Monotonic Deque | One Pass — [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2.java`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2.java)

#### 📝 Explanation

**Intuition**

**Each subarray is a row of bars**
Every subarray gets its own fresh , so judge each one alone. Draw its numbers as bars:
- an operation puts one block ░ on a bar,
- non-decreasing means the bars never get shorter from left to right,
- blocks only add height, so each bar must reach the tallest bar on its left, and exactly that is enough.

The blocks fill every dip like water, into a staircase, and a subarray is good when its water fits in . Three subarrays of the example:

**A shorter subarray holds less water**
Checking every subarray is too slow. But cutting bars off the right end only removes water, so for each left end  we only need the longest good subarray : all  subarrays from  inside it are good too.

**Slide the window from right to left**
A bar's water depends only on the bars to its left, so a bar leaving on the right takes just its own water, while one leaving on the left could drain a whole plateau.

So we grow on the left and shrink on the right, counting water without changing anything:
- a new bar  on the left floods every lower plateau to its right up to : the 6 adds (6 − 3)·3 + (6 − 4)·2 = 13,
- while the water is over , bars leave from the right and take their water with them: 4, 4, 2, 1 take 2 + 2 + 4 + 5, and 6 3 keeps 3.

A new bar never lowers the water, so the right end never has to come back.

**The deque holds the plateaus**
It keeps where each plateau starts: the height is , and the plateau reaches the next start or . Every index enters and leaves it once.

**Approach**

**Window**
The left end  walks from the last index to the first. The right end  starts at the last index and only moves left.

**Plateaus**
A deque of plateau starts, left to right. The plateau that starts at  has height  and runs to the next start, or to  for the last one.

**Flood**
The new bar  floods the plateaus to its right, nearest first, until one is taller: each of their bars gains  blocks. Then  starts its own plateau:

**Shrink**
While the water is over , the bar at  leaves and takes its water with it. If that bar was all that's left of the last plateau, the plateau goes too:

**Count**
Now  is the longest good window from , so all  subarrays from  inside it are good:

Example 1, ,

**Complexity**

$$O(n)$$ Time and $$O(n)$$ Space

_Explanation source: [original post](https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/solutions/8610899/)_

```java
import java.util.*;

public class Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2 {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        Deque<Integer> starts = new ArrayDeque<>();  // where each plateau starts, left to right
        long ans = 0, water = 0;
        int n = nums.length, r = n - 1;
        for (int l = n - 1; l >= 0; l--) {
            int x = nums[l];
            while (!starts.isEmpty() && nums[starts.peekFirst()] <= x) {  // x floods the plateau that starts at starts.peekFirst()
                int s = starts.pollFirst();
                int end = starts.isEmpty() ? r + 1 : starts.peekFirst();
                water += (long) (x - nums[s]) * (end - s);
            }
            starts.offerFirst(l);
            while (water > k) {  // the right end leaves with its water
                water -= nums[starts.peekLast()] - nums[r];
                if (starts.peekLast() == r)
                    starts.pollLast();
                r--;
            }
            ans += r - l + 1;
        }
        return ans;
    }
}
```

### 💡 Approach 3: 60ms | Beats 60.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3.java`](./Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3.java)

#### 📝 Explanation

---

**Approach**

1\. Traverse the array from right to left using `i`. Keep `j` as the right end of the current valid window.

2\. Use a monotonic deque to store groups of `(value, count)`, where each group represents positions with the same final value.

3\. Insert `nums[i]`:

- While the back value is smaller than `nums[i]`, remove that group.
- Add `(nums[i] - oldValue) * count` to the cost.
- Merge the removed groups with the new value and push the updated group into the deque.

4\. If the cost exceeds `k`:

- Remove one element from the front group.
- Subtract its contribution from the cost.
- Move `j` one position to the left.
- Keep any remaining elements in that group.

5\. Once the cost is within `k`, add `j - i + 1` to the answer, since every subarray starting at `i` and ending between `i` and `j` is valid.

6\. Return the total count.

---

_Explanation source: [original post](https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/solutions/8610956/)_

```java
import java.util.*;

public class Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3 {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        long ans = 0;
        long cost = 0;
        Deque<int[]> dq = new ArrayDeque<>();
        int n = nums.length;
        for (int i = n - 1, j = n - 1; i >= 0; --i) {
            int num = nums[i];
            int count = 1;
            while (!dq.isEmpty() && dq.peekLast()[0] < num) {
                int[] back = dq.pollLast();
                count += back[1];
                cost += (long) (num - back[0]) * back[1];
            }
            dq.offerLast(new int[]{num, count});
            while (cost > k) {
                int[] front = dq.pollFirst();
                cost -= (long) (front[0] - nums[j]);
                --j;
                if (front[1] > 1) {
                    dq.offerFirst(new int[]{front[0], front[1] - 1});
                }
            }
            ans += j - i + 1;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3420_count_non_decreasing_subarrays_after_k_operations/java/Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1Test.java)
- [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3420_count_non_decreasing_subarrays_after_k_operations/java/Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2Test.java)
- [`Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3420_count_non_decreasing_subarrays_after_k_operations/java/Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
