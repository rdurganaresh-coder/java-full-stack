<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2208 — Minimum Operations to Halve Array Sum

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2208** | 🟡 Medium | Array, Greedy, Heap (Priority Queue) | [`Solution2208_MinimumOperationsToHalveArraySum_Approach1.java`](./Solution2208_MinimumOperationsToHalveArraySum_Approach1.java) · [`Solution2208_MinimumOperationsToHalveArraySum_Approach2.java`](./Solution2208_MinimumOperationsToHalveArraySum_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-halve-array-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of positive integers. In one operation, you can choose **any** number from `nums` and reduce it to **exactly** half the number. (Note that you may choose this reduced number in future operations.)

Return _the**minimum** number of operations to reduce the sum of _`nums` _by**at least** half._

**Example 1:**
    
    
    **Input:** nums = [5,19,8,1]
    **Output:** 3
    **Explanation:** The initial sum of nums is equal to 5 + 19 + 8 + 1 = 33.
    The following is one of the ways to reduce the sum by at least half:
    Pick the number 19 and reduce it to 9.5.
    Pick the number 9.5 and reduce it to 4.75.
    Pick the number 8 and reduce it to 4.
    The final array is [5, 4.75, 4, 1] with a total sum of 5 + 4.75 + 4 + 1 = 14.75. 
    The sum of nums has been reduced by 33 - 14.75 = 18.25, which is at least half of the initial sum, 18.25 >= 33/2 = 16.5.
    Overall, 3 operations were used so we return 3.
    It can be shown that we cannot reduce the sum by at least half in less than 3 operations.
    

**Example 2:**
    
    
    **Input:** nums = [3,8,20]
    **Output:** 3
    **Explanation:** The initial sum of nums is equal to 3 + 8 + 20 = 31.
    The following is one of the ways to reduce the sum by at least half:
    Pick the number 20 and reduce it to 10.
    Pick the number 10 and reduce it to 5.
    Pick the number 3 and reduce it to 1.5.
    The final array is [1.5, 8, 5] with a total sum of 1.5 + 8 + 5 = 14.5. 
    The sum of nums has been reduced by 31 - 14.5 = 16.5, which is at least half of the initial sum, 16.5 >= 31/2 = 15.5.
    Overall, 3 operations were used so we return 3.
    It can be shown that we cannot reduce the sum by at least half in less than 3 operations.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅💯🔥Simple Code📌🚀| 🔥✔️Easy to understand🎯 | 🎓🧠Greedy Approach🔥| Priority queue — [`Solution2208_MinimumOperationsToHalveArraySum_Approach1.java`](./Solution2208_MinimumOperationsToHalveArraySum_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to reduce the sum of the array by at least half using the minimum number of operations. The most efficient way to achieve this is by repeatedly halving the largest number in the array, as this provides the greatest immediate reduction in sum.

**Approach**

1. Initialize a priority queue of type double for storing the halved value also along with initial values in reversed order.
2. Initialize totalOperations to store total no of operations and double sum for extracting the sum of the array.
3. Iterate through the nums and add the double value of current number and add to sum.
4. Initialize halvedSum as half of the sum, as this will be the terminating condition.
5. While sum is greater then it's halved value, increment totalOperations and extract the greatest number in queue, subtract half of it's value from sum and add back to queue.
6. Return totalOperations.

**Complexity**

- Time complexity:
O(n*logn)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-halve-array-sum/solutions/6417506/)_

```java
import java.util.*;

public class Solution2208_MinimumOperationsToHalveArraySum_Approach1 {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> pq=new PriorityQueue<>(Collections.reverseOrder());
        int totalOperations=0;
        double sum=0;
        for(int num:nums){
            pq.add(num*1.0);
            sum+=num;
        }
        double halveSum=sum/2;
        while(sum > halveSum){
            totalOperations++;
            double num=pq.poll();
            sum-=num/2;
            pq.add(num/2);
        }
        return totalOperations;
    }
}
```

### 💡 Approach 2: Simple max heap Solution || Java || C++ — [`Solution2208_MinimumOperationsToHalveArraySum_Approach2.java`](./Solution2208_MinimumOperationsToHalveArraySum_Approach2.java)

#### 📝 Explanation

**Intuition**

- It is always optimal to halve the largest element.
- Use max heap to efficiently operate on largest elements
<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

- Initialise a max heap to store the array elements  as double and sum
- Run a loop from 0 to nums.length
  - add the elements into max heap as Double
  - Compute the sum
- let reqsum be sum
- a variable to store moves
- while reqsum>sum/2
  - get the max element as peek from pq
  - subtract it from reqsum
  - add the other half to pq
  - increment moves
- return the moves
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(n log n)$$
  - Adding elements to max heap - $$O(n log n)$$
  - Internal sorting of max heap - $$O(n log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
  - max heap will store all the array elements
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-halve-array-sum/solutions/6415456/)_

```java
import java.util.*;

public class Solution2208_MinimumOperationsToHalveArraySum_Approach2 {
    public int halveArray(int[] nums) {
        double sum =0.0;
        PriorityQueue<Double> pq=  new PriorityQueue<>((a,b)->Double.compare(b,a));
        for(int i=0;i<nums.length;i++){
            pq.add((double)nums[i]);
            sum+=nums[i];
        }
        double reqsum=sum;
        int moves=0;
        while(reqsum>sum/2){
            double a = pq.peek();
            pq.poll();
            reqsum-=a/2;
            pq.add(a-a/2);
            moves++;
        }
        return moves;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2208_MinimumOperationsToHalveArraySum_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2208_minimum_operations_to_halve_array_sum/java/Solution2208_MinimumOperationsToHalveArraySum_Approach1Test.java)
- [`Solution2208_MinimumOperationsToHalveArraySum_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2208_minimum_operations_to_halve_array_sum/java/Solution2208_MinimumOperationsToHalveArraySum_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
