<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #239 — Sliding Window Maximum

### *Heaps & Priority Queues · Array, Queue, Sliding Window, Heap (Priority Queue), Monotonic Queue, Range Minimum/Maximum Query*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#239** | 🔴 Hard | Array, Queue, Sliding Window, Heap (Priority Queue), Monotonic Queue, Range Minimum/Maximum Query | [`Solution0239_SlidingWindowMaximum_Approach1.java`](./Solution0239_SlidingWindowMaximum_Approach1.java) · [`Solution0239_SlidingWindowMaximum_Approach2.java`](./Solution0239_SlidingWindowMaximum_Approach2.java) | [Open Problem](https://leetcode.com/problems/sliding-window-maximum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums`, there is a sliding window of size `k` which is moving from the very left of the array to the very right. You can only see the `k` numbers in the window. Each time the sliding window moves right by one position.

Return _the max sliding window_.

**Example 1:**
    
    
    **Input:** nums = [1,3,-1,-3,5,3,6,7], k = 3
    **Output:** [3,3,5,5,6,7]
    **Explanation:** 
    Window position                Max
    ---------------               -----
    [1  3  -1] -3  5  3  6  7       **3**
     1 [3  -1  -3] 5  3  6  7       **3**
     1  3 [-1  -3  5] 3  6  7      **5**
     1  3  -1 [-3  5  3] 6  7       **5**
     1  3  -1  -3 [5  3  6] 7       **6**
     1  3  -1  -3  5 [3  6  7]      **7**
    

**Example 2:**
    
    
    **Input:** nums = [1], k = 1
    **Output:** [1]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Keep decreasing order in deque — [`Solution0239_SlidingWindowMaximum_Approach1.java`](./Solution0239_SlidingWindowMaximum_Approach1.java)

#### 📝 Explanation

**Intuition**

Think about easy way to get maxinum number in the window.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

In this case,

If we sort all numbers in each window, we can get maximum number from the last index in the window. But sorting algorithm needs $$O(nlogn)$$ which is a bit high cost.

Actually **we can keep maximum number at the first index in each window, so that we can get maximum number easily.** I'll show you how.

To do that, we will use `deque`.

Let's see how it works!

First of all we have `5` at index `0`. Then check `deque` but no value, so just add `5` to `deque`.

Next we are not sure if `5` is maxinum number in the window, because length of window size doesn't reach `k` so far.

Let's move to next index.

Now we have `5` in `deque`. As I told you, we keep maximum number at index `0` in `deque`, so **compare current number with the last number in deque.
**

We should keep `5` as a maximum value, so just add `3` to `deque`.

Widnow size is still length of `2`, so skip adding maximum number to `res`.

Next,

Check current number vs the lastest number in deque. We should keep `5` and `3` because they are greater than current number, so just add `-1` to `deque`.

Now window size is length of `3` which is equal to `k`. It's time to add maximum number to `res`.

Next

Current number is less than the lastest number in `deque`, so add `-3` to `deque`.

Now `5` is maxinum number so far, but maxinum window size should be `k` which is `3` in this case. If we expand window size toward index `0`, window should be like this.

**Though `5` is maxinum number, it's out of bounds, so we should pop 5 from deque.**

Now `3` is maxinum number, so add `3` to `res`.

Next

Check current number vs the lastest number in `deque`. current number is greather than the lastest number.

In this case, **there is possiblity that current number is maximum number, so pop the latest number in deque.**

We will repeat the same algorithm until we don't meet

Now we check this window.

So just add `4` to `res`.

---

⭐️ Points

1, Check current number is greater than the lastest number in deque. If true, pop the latest number. Try to keep decreasing order.

2, If maxinum number in deque is out of bounds, pop it.

3, If index is greater than or equal to `k - 1`, add maxinum number to `res`.

- Why `k - 1`?

`k - 1` is maxinum window size. The above expamle has `k = 3` which means maxinum window size should be `3`.

We will use index number to check window size, so just convert real number to index number, **because real number starts from `1` but index number usually starts from index `0`.**

---

Easy!😄
Let's see step by step algorithm and solution codes.

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(k)$$
Except `res`.

**Step by Step algorithm**

**Step 1: Initialize Result List and Deque**

- **Explanation**: We initialize an empty list `res` to store the results (the maximum values of each sliding window). We also initialize a deque `q` to store elements in a way that allows us to quickly access the maximum element of the current window.

**Step 2: Iterate Over the List**

- **Explanation**: We iterate over the list `nums` using `enumerate` which gives us both the index `idx` and the current number `num`. This allows us to keep track of the position within the list.

**Step 3: Maintain Deque in Descending Order**

- **Explanation**: For each element in `nums`:
  - **Inner While Loop**: We remove elements from the back of the deque as long as the current element `num` is greater than the elements in the deque. This maintains the deque in a descending order of values.
  - **Append**: We append the current element `num` to the deque.

**Step 4: Remove an Element That Is Out of the Current Window**

- **Explanation**: If the index `idx` is greater than or equal to `k` (indicating that the window has moved forward):
  - We check if the element at the front of the deque is the same as the element that is now out of the window (i.e., `nums[idx - k]`).
  - If it is, we remove this element from the front of the deque (`popleft`).

**Step 5: Append Maximum of Current Window to Result**

- **Explanation**: Once the index `idx` is greater than or equal to `k - 1` (indicating that we have processed at least one full window of size `k`):
  - We append the element at the front of the deque (`q[0]`) to the result list `res`. This element is the maximum value of the current window.

**Step 6: Return the Result List**

- **Explanation**: After processing all elements in `nums`, we return the result list `res` which contains the maximum values for each sliding window.

**Full Code with Comments**

---

**⭐️ Subscribe URL**

**My previous video - #75 Sort Colors**

_Explanation source: [original post](https://leetcode.com/problems/sliding-window-maximum/solutions/5587140/)_

```java
import java.util.*;

public class Solution0239_SlidingWindowMaximum_Approach1 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> res = new ArrayList<>();
        Deque<Integer> deque = new LinkedList<>();

        for (int idx = 0; idx < nums.length; idx++) {
            int num = nums[idx];

            while (!deque.isEmpty() && deque.getLast() < num) {
                deque.pollLast();
            }
            deque.addLast(num);

            if (idx >= k && nums[idx - k] == deque.getFirst()) {
                deque.pollFirst();
            }

            if (idx >= k - 1) {
                res.add(deque.getFirst());
            }
        }

        return res.stream().mapToInt(i -> i).toArray();        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0239_SlidingWindowMaximum_Approach2.java`](./Solution0239_SlidingWindowMaximum_Approach2.java)

```java
import java.util.*;

public class Solution0239_SlidingWindowMaximum_Approach2 {

    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length - k + 1];
        int j = 0;
        Deque<Integer> q = new LinkedList<>();
        for (int i = 0; i < nums.length; i++) {
            if (!q.isEmpty() && q.peekFirst() < i - k + 1) q.pollFirst();
            while (!q.isEmpty() && nums[i] > nums[q.peekLast()]) q.pollLast();
            q.offer(i);
            if (i >= k - 1) ans[j++] = nums[q.peekFirst()];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0239_SlidingWindowMaximum_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0239_sliding_window_maximum/java/Solution0239_SlidingWindowMaximum_Approach1Test.java)
- [`Solution0239_SlidingWindowMaximum_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0239_sliding_window_maximum/java/Solution0239_SlidingWindowMaximum_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
