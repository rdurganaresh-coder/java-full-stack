<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3478 — Choose K Elements With Maximum Sum

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3478** | 🟡 Medium | Array, Sorting, Heap (Priority Queue) | [`Solution3478_ChooseKElementsWithMaximumSum_Approach1.java`](./Solution3478_ChooseKElementsWithMaximumSum_Approach1.java) · [`Solution3478_ChooseKElementsWithMaximumSum_Approach2.java`](./Solution3478_ChooseKElementsWithMaximumSum_Approach2.java) · [`Solution3478_ChooseKElementsWithMaximumSum_Approach3.java`](./Solution3478_ChooseKElementsWithMaximumSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/choose-k-elements-with-maximum-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays, `nums1` and `nums2`, both of length `n`, along with a positive integer `k`.

For each index `i` from `0` to `n - 1`, perform the following:

  * Find **all** indices `j` where `nums1[j]` is less than `nums1[i]`.
  * Choose **at most** `k` values of `nums2[j]` at these indices to **maximize** the total sum.



Return an array `answer` of size `n`, where `answer[i]` represents the result for the corresponding index `i`.

**Example 1:**

**Input:** nums1 = [4,2,1,5,3], nums2 = [10,20,30,40,50], k = 2

**Output:** [80,30,0,80,50]

**Explanation:**

  * For `i = 0`: Select the 2 largest values from `nums2` at indices `[1, 2, 4]` where `nums1[j] < nums1[0]`, resulting in `50 + 30 = 80`.
  * For `i = 1`: Select the 2 largest values from `nums2` at index `[2]` where `nums1[j] < nums1[1]`, resulting in 30.
  * For `i = 2`: No indices satisfy `nums1[j] < nums1[2]`, resulting in 0.
  * For `i = 3`: Select the 2 largest values from `nums2` at indices `[0, 1, 2, 4]` where `nums1[j] < nums1[3]`, resulting in `50 + 30 = 80`.
  * For `i = 4`: Select the 2 largest values from `nums2` at indices `[1, 2]` where `nums1[j] < nums1[4]`, resulting in `30 + 20 = 50`.



**Example 2:**

**Input:** nums1 = [2,2,2,2], nums2 = [3,1,2,3], k = 1

**Output:** [0,0,0,0]

**Explanation:**

Since all elements in `nums1` are equal, no indices satisfy the condition `nums1[j] < nums1[i]` for any `i`, resulting in 0 for all positions.

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 10^6`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Very intuitive || Easy to understand || Implemented using Priority Queue  — [`Solution3478_ChooseKElementsWithMaximumSum_Approach1.java`](./Solution3478_ChooseKElementsWithMaximumSum_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to compute the maximum sum of at most k elements from nums2 that correspond to elements in nums1 that are smaller than or equal to a given number.

Sorting nums1 and maintaining a priority queue (min-heap) helps us efficiently track the top k elements from nums2.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Pair Elements: Store (nums1[i], i) in an array and sort it based on nums1[i].
2. Use a Min-Heap (priority_queue or heapq): Maintain a heap for the k largest elements from nums2 corresponding to smaller elements in nums1.
3. Compute Prefix Sum: While iterating, update the heap and compute the sum for valid elements efficiently.

**Complexity**

- Time complexity:
    - Sorting takes $$O(n log n)$$.
    - Iterating and maintaining a heap takes $$O(n log k)$$.
    - Overall, $$O(n log n + n log k) ≈ O(n log n)$$ for reasonable values of k.

- Space complexity:
    - The heap stores at most k elements: $$O(k)$$.
    - Other auxiliary storage: $$O(n)$$.
    - Overall: $$O(n)$$.

**⬆️ Upvote**

**⬆️ Upvote**

**⬆️ Upvote**

_Explanation source: [original post](https://leetcode.com/problems/choose-k-elements-with-maximum-sum/solutions/6515913/)_

```java
import java.util.*;

public class Solution3478_ChooseKElementsWithMaximumSum_Approach1 {
    public long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        long[] ans = new long[n];
        int[][] idx = new int[n][2];

        for (int i = 0; i < n; i++)
            idx[i] = new int[]{nums1[i], i};

        Arrays.sort(idx, Comparator.comparingInt(a -> a[0]));

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Map<Integer, Long> map = new HashMap<>();
        long sum = 0;
        int j = 0;

        for (int i = 0; i < n; i++) {
            int index = idx[i][1];

            while (j < i) {
                int prevIndex = idx[j][1];
                if (idx[j][0] >= idx[i][0]) break;

                pq.add(nums2[prevIndex]);
                sum += nums2[prevIndex];

                if (pq.size() > k) {
                    sum -= pq.poll();
                }
                j++;
            }

            map.put(index, sum);
        }

        for (int i = 0; i < n; i++)
            ans[i] = map.getOrDefault(i, 0L);

        return ans;
    }
}
```

### 💡 Approach 2: Simple Solution — [`Solution3478_ChooseKElementsWithMaximumSum_Approach2.java`](./Solution3478_ChooseKElementsWithMaximumSum_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/choose-k-elements-with-maximum-sum/solutions/6515550/)_

```java
import java.util.*;

public class Solution3478_ChooseKElementsWithMaximumSum_Approach2 {
    public long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int[][] arr = new int[n][3];
        for(int i = 0; i < n; i++) {
            arr[i][0] = nums1[i];
            arr[i][1] = nums2[i];
            arr[i][2] = i;
        }
        Arrays.sort(arr, (a,b) -> a[0] - b[0]);
        long[] ans = new long[n];
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        long sum = 0;
        for(int i = 0; i < n; i++) {
            if(i > 0 && arr[i - 1][0] == arr[i][0]) {
               ans[arr[i][2]] = ans[arr[i-1][2]];
            } else {
                 ans[arr[i][2]] = sum;
            }
            pq.add(arr[i][1]);
            sum += arr[i][1];
            if(pq.size() > k) {
                sum -= pq.remove();
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Simple Code with Explanation | TC: (NlogN)  — [`Solution3478_ChooseKElementsWithMaximumSum_Approach3.java`](./Solution3478_ChooseKElementsWithMaximumSum_Approach3.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We had to find all indices of j, this gave me an intuition to create an indexMap, and to find sum of max k elements from a defined group of elements, this can be easily done with priorityQueue

To find all elements which are less that curr element, will take n^2 complexity in brute force but if we sort the aray, we will traverse in such manner that currElements will be less than future elements,

So I am maintaining the sum and a priorityQueue for future elements, while i am on the curr element, and for all indices of currElement, I am assigning the prevSum to them.

**Complexity**

- Time complexity: $$O(NlogN)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/choose-k-elements-with-maximum-sum/solutions/6515563/)_

```java
import java.util.*;

public class Solution3478_ChooseKElementsWithMaximumSum_Approach3 {
    public long[] findMaxSum(int[] nums1, int[] nums2, int k) {
        int n = nums1.length, arr[] = new int[n], temp;
        long ans[] = new long[n], sum = 0, prevSum;
        Map<Integer, List<Integer>> indMap = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i=0; i<n; i++) {
            arr[i] = nums1[i];
            if(indMap.containsKey(nums1[i])) {
                indMap.get(nums1[i]).add(i);
            } else {
                indMap.put(nums1[i], new ArrayList<>(Arrays.asList(i)));
            }
        }

        Arrays.sort(arr);
        // System.out.println(Arrays.toString(arr));
        // System.out.println(indMap);
        for(int i=0; i<n; i++) {
            if(i>0 && arr[i] == arr[i-1]) {
                continue;
            }

            prevSum = sum;
            for(Integer j: indMap.get(arr[i])) {
                ans[j] = prevSum;

                pq.add(nums2[j]);
                sum += nums2[j];
                if(pq.size() > k) {
                    sum -= pq.poll();
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3478_ChooseKElementsWithMaximumSum_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3478_choose_k_elements_with_maximum_sum/java/Solution3478_ChooseKElementsWithMaximumSum_Approach1Test.java)
- [`Solution3478_ChooseKElementsWithMaximumSum_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3478_choose_k_elements_with_maximum_sum/java/Solution3478_ChooseKElementsWithMaximumSum_Approach2Test.java)
- [`Solution3478_ChooseKElementsWithMaximumSum_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3478_choose_k_elements_with_maximum_sum/java/Solution3478_ChooseKElementsWithMaximumSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
