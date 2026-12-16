<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #414 — Third Maximum Number

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#414** | 🟢 Easy | Array, Sorting | [`Solution0414_ThirdMaximumNumber_Approach1.java`](./Solution0414_ThirdMaximumNumber_Approach1.java) · [`Solution0414_ThirdMaximumNumber_Approach2.java`](./Solution0414_ThirdMaximumNumber_Approach2.java) · [`Solution0414_ThirdMaximumNumber_Approach3.java`](./Solution0414_ThirdMaximumNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/third-maximum-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Return the **third distinct maximum** number in this array. If the third **maximum** does not exist, return the **maximum** number.

**Example 1:**
    
    
    **Input:** nums = [3,2,1]
    **Output:** 1
    **Explanation:**
    The first distinct maximum is 3.
    The second distinct maximum is 2.
    The third distinct maximum is 1.
    

**Example 2:**
    
    
    **Input:** nums = [1,2]
    **Output:** 2
    **Explanation:**
    The first distinct maximum is 2.
    The second distinct maximum is 1.
    The third distinct maximum does not exist, so the maximum (2) is returned instead.
    

**Example 3:**
    
    
    **Input:** nums = [2,2,3,1]
    **Output:** 1
    **Explanation:**
    The first distinct maximum is 3.
    The second distinct maximum is 2 (both 2's are counted together since they have the same value).
    The third distinct maximum is 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-2^31 <= nums[i] <= 2^31 - 1`



**Follow up:** Can you find an `O(n)` solution?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0414_ThirdMaximumNumber_Approach1.java`](./Solution0414_ThirdMaximumNumber_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

This function iterates through an array, updating three variables to track the top three maximum elements. It ensures the third maximum is distinct, returning it if found, otherwise returning the first maximum.

**I Think This Can Help You(For Proof Click on the Image)**

[](https://leetcode.com/problems/third-maximum-number/submissions/1243147881/)

**Approach**

1. Initialize three variables (`max1`, `max2`, and `max3`) to store the first, second, and third maximum elements, respectively. Initialize them with the smallest possible value in the `long` data type to ensure that they get updated properly.

2. Iterate through each element in the input array (`nums`).

3. Finally, return the third maximum element. If the third maximum is still equal to the initialized value (`Long.MIN_VALUE`), it means there is no distinct third maximum, so return the first maximum instead.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/third-maximum-number/solutions/5079062/)_

```java
import java.util.*;

public class Solution0414_ThirdMaximumNumber_Approach1 {
    public int thirdMax(int[] nums) {
        // Sort the array in non-increasing order.
        Arrays.sort(nums);
        
        // Reverse array to make it non-increasing.
        for (int index = 0; index < nums.length / 2; ++index) {
            int temp = nums[index];
            nums[index] = nums[nums.length - 1 - index];
            nums[nums.length - 1 - index] = temp;
        }
        
        int elemCounted = 1;
        int prevElem = nums[0];
        
        for (int index = 1; index < nums.length; ++index) {
            // Current element is different from previous.
            if (nums[index] != prevElem) {
                elemCounted += 1;
                prevElem = nums[index];
            }
            
            // If we have counted 3 numbers then return current number.
            if (elemCounted == 3) {
                return nums[index];
            }
        }
        
        // We never counted 3 distinct numbers, return largest number.
        return nums[0];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0414_ThirdMaximumNumber_Approach2.java`](./Solution0414_ThirdMaximumNumber_Approach2.java)

```java
import java.util.*;

public class Solution0414_ThirdMaximumNumber_Approach2 {
    public int thirdMax(int[] nums) {
        PriorityQueue<Integer> minHeap = new PriorityQueue();
        Set<Integer> taken = new HashSet<Integer>();
        
        for (int index = 0; index < nums.length; ++index) {
            // If current number was already taken, skip it.
            if (taken.contains(nums[index])) {
                continue;
            }
            
            // If min heap already has three numbers in it.
            // Pop the smallest if current number is bigger than it.
            if (minHeap.size() == 3) {
                if (minHeap.peek() < nums[index]) {
                    taken.remove(minHeap.poll());
                    
                    minHeap.add(nums[index]);
                    taken.add(nums[index]);
                }
            } 
            // If min heap does not have three numbers we can push it.
            else {
                minHeap.add(nums[index]);
                taken.add(nums[index]);
            }
        }
        
        // 'nums' has only one distinct element it will be the maximum.
        if (minHeap.size() == 1) {
            return minHeap.peek();
        }
        // 'nums' has two distinct elements.
        else if (minHeap.size() == 2) {
            int firstNum = minHeap.poll();
            return Math.max(firstNum, minHeap.peek());
        }
        
        return minHeap.peek();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0414_ThirdMaximumNumber_Approach3.java`](./Solution0414_ThirdMaximumNumber_Approach3.java)

```java
import java.util.*;

public class Solution0414_ThirdMaximumNumber_Approach3 {
    public int thirdMax(int[] nums) {
        // Sorted set to keep elements in sorted order.
        TreeSet<Integer> sortedNums = new TreeSet<Integer>();
        
        // Iterate on all elements of 'nums' array.
        for (int num : nums) {
            // Do not insert same element again.
            if (sortedNums.contains(num)) {
                continue;
            }
            
            // If sorted set has 3 elements.
            if (sortedNums.size() == 3) {
                // And the smallest element is smaller than current element.
                if (sortedNums.first() < num) {
                    // Then remove the smallest element and push the current element.
                    sortedNums.pollFirst();
                    sortedNums.add(num);
                }
                
            } 
            // Otherwise push the current element of nums array.
            else {
                sortedNums.add(num);
            }
        }
        
        // If sorted set has three elements return the smallest among those 3.
        if (sortedNums.size() == 3) {
            return sortedNums.first();
        }
        
        // Otherwise return the biggest element of nums array.
        return sortedNums.last();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0414_ThirdMaximumNumber_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0414_third_maximum_number/java/Solution0414_ThirdMaximumNumber_Approach1Test.java)
- [`Solution0414_ThirdMaximumNumber_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0414_third_maximum_number/java/Solution0414_ThirdMaximumNumber_Approach2Test.java)
- [`Solution0414_ThirdMaximumNumber_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0414_third_maximum_number/java/Solution0414_ThirdMaximumNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
