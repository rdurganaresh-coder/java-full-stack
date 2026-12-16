<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2962 — Count Subarrays Where Max Element Appears at Least K Times

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2962** | 🟡 Medium | Array, Sliding Window | [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1.java`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1.java) · [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2.java`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2.java) · [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3.java`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and a **positive** integer `k`.

Return _the number of subarrays where the**maximum** element of _`nums` _appears**at least** _`k` _times in that subarray._

A **subarray** is a contiguous sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,2,3,3], k = 2
    **Output:** 6
    **Explanation:** The subarrays that contain the element 3 at least 2 times are: [1,3,2,3], [1,3,2,3,3], [3,2,3], [3,2,3,3], [2,3,3] and [3,3].
    

**Example 2:**
    
    
    **Input:** nums = [1,4,2,1], k = 3
    **Output:** 0
    **Explanation:** No subarray contains the element 4 at least 3 times.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1.java`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1.java)

```java
import java.util.*;

public class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1 {

    public long countSubarrays(int[] nums, int k) {
        int maxElement = Arrays.stream(nums).max().getAsInt();
        long ans = 0, start = 0;
        int maxElementsInWindow = 0;

        for (int end = 0; end < nums.length; end++) {
            if (nums[end] == maxElement) {
                maxElementsInWindow++;
            }
            while (maxElementsInWindow == k) {
                if (nums[(int) start] == maxElement) {
                    maxElementsInWindow--;
                }
                start++;
            }
            ans += start;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2.java`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2.java)

```java
import java.util.*;

public class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2 {

    public long countSubarrays(int[] nums, int k) {
        // Finding the maximum element in the array

        int maxElement = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > maxElement) {
                maxElement = nums[i];
            }
        }

        ArrayList<Integer> indexesOfMaxElements = new ArrayList<>();
        long ans = 0;

        // Iterating through the array

        for (int index = 0; index < nums.length; index++) {
            if (nums[index] == maxElement) {
                indexesOfMaxElements.add(index);
            }

            int freq = indexesOfMaxElements.size();
            if (freq >= k) {
                ans += indexesOfMaxElements.get(freq - k) + 1;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Hashmap/Sliding Window |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3.java`](./Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an array `nums` and an integer `k` and we need to find the number of subarrays present in `nums`, such that the occurences of the **largest element** of `nums` in the subarray is `>= k`.
---
**🐢 Two Pointers / Brute Force [TLE]**

- The brute force approach here is to simply traverse through all the possible subarrays and count the ones having `>= k` occurences of the largest element in `nums`.
- **🕒 Time Complexity →** $$O(n^2)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🛠️ Brute Force Implementation**

---
**🚀 Using Sliding Window**

- We use 4 tracking variables here :
    - **maxi →** Stores the **largest element** in `nums`
    - **maxiOccurence →** Stores the **frequency** / number of occurences of **maxi** in the current window
    - **left →** the **left end** of the window
    - **right →** the **right end** of the window
- The approach here is to simply traverse through `nums` and keep a track of the **occurences** of `maxi` in the current window.
- Whenever the occurences of maxi or `maxiOcurrence >= k`, that is, the condition mentioned in the problem statement is satisfied, then we start shrinking our window from the `left` until the occurences of maxi is `< k` in the window.
- Lastly we simply **accumulate** the `left` through all the indices and return this sum at the end.
---
**🧐 Why do we use `res += left` to count the subarrays?**

- Let's say our subarray from `left` to `right` has atleast `k` maxi's.
- That also means that the subarrays from `0` to `right` have `>= k` maxi's.
- **For example :** for `nums = [1, 2, 5, 3, 7, 3]` & `k = 2`

- So in the context of this problem, it means that when we move our `left` or start **shrinking** the window from the left end till `maxiOccurences < k`.
- For the above example when we reach the subarray / window `[3, 2, 1, 3]`, that is, for the window of indices `[3...5]`, the occurence of maxi is `>= k` or `2 >= 2`.
- So here we start **shrinking the window** from the `left` until we reach the index `3` where `maxiOccurences` now turns to `< k` as we're now on window `[2, 1, 3]`.

- So the `left` that we move to has exactly `[0, 1, 2... left - 1]` valid subarrays or subarrays with `3` occurring `>= k` times.
- You can simply keep this in mind that let's say there are `k` maximum's in the window currently.
- After the while loop, the `left` moves to the index of the **first maximum from the left in window + 1**.
**How can we count the number of subarrays from `[0...left - 1]`?**

- By simply adding `left` to our count because the total numbers from `[0...left - 1]` is `left`. (**For example :** count of numbers from **0 to 3** is **4** `[0, 1, 2, 3]`).
- If you're still not clear with this kindly check out the example walkthrough once.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🚶‍♂️Example Walkthrough**

- For the array `nums = [1, 2, 3, 2, 1, 3]` & `k = 2`
- Here is how our initial setup looks like :

- Now we simply start traversing `nums` using `right`,

- At `right = 1`,
- The `maxi` for this subarray is `3` and it still hasn't occured so `maxOccurrences` remains 0.

- At `right = 2`,
- The `maxi` has occurred at the current index but the count of its occurences `maxOccurrences` is `< k` so there is no updation in the value of `res`.

- At `right = 3`,
- There is no updations as `maxi` hasn't occurred.

- At `right = 4`,
- There is no updations again as `maxi` hasn't occurred.

- At `right = 5` & `left = 0`,
- `maxOccurrences` is `>= k` now so our while loop activates and we start **shrinking the window** from the `left` end.

- At `right = 5` & `left = 1`,
- The `maxOccurrences` is still `>= k` so we continue shrinking.

- At `right = 5` & `left = 2`,
- As the `nums[left] == maxi` now so we need to reduce it from the current `maxOccurrences` count.
- After the reduction in the count of `maxOccurrences` it reaches a value of `< k` so the while loop gets terminated at this index.
- **Note :** As we **increment** `left` at the **end** of the while loop where we're shrinking the window so our final setup here will be :

---
**🔍 How to visualize `res += left` here?**

- As you can see that there are `3` valid subarrays and the `left` that we get after the while loop is `3`.
- So inorder to count the number of **valid subarrays**, that is, the number of subarrays from `[0...right]` where `maxOccurrences >= k` we simply add `left` to our **total count** (stored in`res`).
---
**💻 Sliding Window Implementation**

---
**🧠 Using Hashmap**

- Using the same approach as mentioned above we can implement the same but using a hashmap, this will be easier to understand for beginners.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**🗃️ Hashmap Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/solutions/6696940/)_

```java
import java.util.*;

public class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3 {
    public long countSubarrays(int[] nums, int k) {
        int maxi = Integer.MIN_VALUE;
        for (int num : nums) maxi = Math.max(maxi, num);
        int left = 0;
        long maxiOccurence = 0;
        long res = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == maxi) maxiOccurence++;
            while (maxiOccurence >= k) {
                if (nums[left] == maxi) maxiOccurence--;
                left++;
            }
            res += left;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2962_count_subarrays_where_max_element_appears_at_least_k_times/java/Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1Test.java)
- [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2962_count_subarrays_where_max_element_appears_at_least_k_times/java/Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2Test.java)
- [`Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2962_count_subarrays_where_max_element_appears_at_least_k_times/java/Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
