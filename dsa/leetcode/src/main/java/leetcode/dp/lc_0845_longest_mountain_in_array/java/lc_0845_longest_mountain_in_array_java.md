<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #845 — Longest Mountain in Array

### *Dynamic Programming · Array, Two Pointers, Dynamic Programming, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#845** | 🟡 Medium | Array, Two Pointers, Dynamic Programming, Enumeration | [`Solution0845_LongestMountainInArray_Approach1.java`](./Solution0845_LongestMountainInArray_Approach1.java) · [`Solution0845_LongestMountainInArray_Approach2.java`](./Solution0845_LongestMountainInArray_Approach2.java) · [`Solution0845_LongestMountainInArray_Approach3.java`](./Solution0845_LongestMountainInArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-mountain-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You may recall that an array `arr` is a **mountain array** if and only if:

  * `arr.length >= 3`
  * There exists some index `i` (**0-indexed**) with `0 < i < arr.length - 1` such that: 
    * `arr[0] < arr[1] < ... < arr[i - 1] < arr[i]`
    * `arr[i] > arr[i + 1] > ... > arr[arr.length - 1]`



Given an integer array `arr`, return _the length of the longest subarray, which is a mountain_. Return `0` if there is no mountain subarray.

**Example 1:**
    
    
    **Input:** arr = [2,1,4,7,3,2,5]
    **Output:** 5
    **Explanation:** The largest mountain is [1,4,7,3,2] which has length 5.
    

**Example 2:**
    
    
    **Input:** arr = [2,2,2]
    **Output:** 0
    **Explanation:** There is no mountain.
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `0 <= arr[i] <= 10^4`



**Follow up:**

  * Can you solve it using only one pass?
  * Can you solve it in `O(1)` space?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0845_LongestMountainInArray_Approach1.java`](./Solution0845_LongestMountainInArray_Approach1.java)

```java
import java.util.*;

public class Solution0845_LongestMountainInArray_Approach1 {
    public int longestMountain(int[] A) {
        int N = A.length;
        int ans = 0, base = 0;
        while (base < N) {
            int end = base;
            // if base is a left-boundary
            if (end + 1 < N && A[end] < A[end + 1]) {
                // set end to the peak of this potential mountain
                while (end + 1 < N && A[end] < A[end + 1]) end++;

                // if end is really a peak..
                if (end + 1 < N && A[end] > A[end + 1]) {
                    // set end to the right-boundary of mountain
                    while (end + 1 < N && A[end] > A[end + 1]) end++;
                    // record candidate answer
                    ans = Math.max(ans, end - base + 1);
                }
            }

            base = Math.max(end, base + 1);
        }

        return ans;
    }
}
```

### 💡 Approach 2: Beats 100% | Peak Finding & Two Pointers | Java | C++ | Python — [`Solution0845_LongestMountainInArray_Approach2.java`](./Solution0845_LongestMountainInArray_Approach2.java)

#### 📝 Explanation

**Intuition**

To identify a "mountain" subarray, the most defining characteristic we can look for is its **peak**. A peak is an element that is strictly greater than both its left and right neighbors. Instead of checking every single possible subarray (which would be too slow), we can just scan the array to spot these peaks. Once we find one, we know a mountain exists there, and we just need to measure how far its left and right slopes extend downwards.

**Approach**

1. **Base Case:** A mountain requires at least 3 elements (going up, a peak, and going down). If the array length is less than 3, we can immediately return `0`.
2. **Scan for Peaks:** Iterate through the array starting from index `1` to `n - 2` (since the very first and very last elements cannot possibly be peaks). We look for a condition where `arr[i] > arr[i - 1]` AND `arr[i] > arr[i + 1]`.
3. **Measure the Slopes:** Whenever we hit a peak at index `i`, we initialize two pointers, `left = i - 1` and `right = i + 1`.
* We expand the `left` pointer backwards as long as the elements are strictly decreasing backwards (i.e., `arr[left] > arr[left - 1]`).
* We expand the `right` pointer forwards as long as the elements are strictly decreasing forwards (i.e., `arr[right] > arr[right + 1]`).

4. **Update Maximum:** The total length of this specific mountain is `right - left + 1`. We update our `maxLen` variable if this is the largest mountain we've seen so far.
5. **Crucial Optimization (Fast-Forward):** Once we've reached the bottom of the right slope (at pointer `right`), we can safely jump our main loop iterator `i` directly to `right`. This is because the downward right slope of the current mountain cannot possibly act as the upward left slope of the *next* mountain. This guarantees we don't do redundant checks.

**Complexity**

* Time complexity:
$O(n)$
Although there are `while` loops nested inside our main traversal, the fast-forward optimization (`i = right`) guarantees that each element in the array is visited at most a constant number of times. We traverse the array exactly once.
* Space complexity:
$O(1)$
We only use a few integer variables (`maxLen`, `left`, `right`) to track indices and lengths, which requires strictly constant extra space regardless of the input array size.

_Explanation source: [original post](https://leetcode.com/problems/longest-mountain-in-array/solutions/8234413/)_

```java
import java.util.*;

public class Solution0845_LongestMountainInArray_Approach2 {
    public int longestMountain(int[] arr) {
        int n = arr.length;
        if (n < 3) {
            return 0;
        }
        int maxLen = 0;
        
        for (int i = 1; i < n - 1; i++) {
            // Identify a peak
            if (arr[i] > arr[i + 1] && arr[i] > arr[i - 1]) {
                int left = i - 1;
                int right = i + 1;
                
                // Expand down the left slope
                while (left > 0 && arr[left] > arr[left - 1]) {
                    left--;
                }
                // Expand down the right slope
                while (right < n - 1 && arr[right + 1] < arr[right]) {
                    right++;
                }

                maxLen = Math.max(maxLen, right - left + 1);
                
                // Fast-forward i to the end of the right slope
                i = right;
            }
        }
        return maxLen;
    }
}
```

### 💡 Approach 3: Easy to Understand (with Diagram) | Optimal Java Solution | Time Complexity: O(n) — [`Solution0845_LongestMountainInArray_Approach3.java`](./Solution0845_LongestMountainInArray_Approach3.java)

#### 📝 Explanation

**Intuition**

A valid mountain has three consecutive phases:
- Strictly increasing (uphill)
- A single peak
- Strictly decreasing (downhill)

So instead of checking every subarray, we can scan the array once and try to grow a mountain whenever we see an upward slope.
If the slope ever becomes flat or invalid, we reset and look for a new starting point.

**Approach**

1. If the array has fewer than 3 elements, a mountain is impossible → return 0.

2. Use:
    - si → start index of a potential mountain
    - i → iterator that walks through the array

3. While traversing the array:

- Skip invalid starts
If the current element is flat or decreasing, it cannot start a mountain.
Move si forward and continue.

- Climb up (increasing phase)
Move i forward while the values are strictly increasing.

- Validate peak
If we reach the end or encounter a flat slope, the mountain is invalid → restart.

- Go down (decreasing phase)
Move i forward while the values are strictly decreasing.

- Update answer
If both climb and descent exist, update the maximum length using
i - si.

- Reset for next mountain
Set si = i - 1 to allow overlapping mountains.

4. Return the maximum mountain length found.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/longest-mountain-in-array/solutions/7532696/)_

```java
import java.util.*;

public class Solution0845_LongestMountainInArray_Approach3 {
    public int longestMountain(int[] arr) {
         // A mountain needs at least 3 elements
        if(arr.length < 3)
            return 0;
        int ans = 0;
        int si =0; // si -> start index of a potential mountain
        int i = si+1; //i -> moving pointer to scan the array
        while(i<arr.length){
            // If the slope is flat or decreasing, a mountain cannot start here.
            // Move the start index forward and continue scanning.
            if(arr[i] <= arr[i-1]){
                si=i;
                i++;
                continue;
            }
            // Climb up: strictly increasing sequence until we reach the peak
            while(i<arr.length && arr[i] > arr[i-1]){
                i++;
            }
            // If we reached the end or encountered a flat slope,
            // then this cannot form a valid mountain
            // Reset start
            if(i==arr.length || arr[i] == arr[i-1])
                continue;        
            
            // Descend: strictly decreasing sequence after the peak
            while(i<arr.length && arr[i] < arr[i-1])
                i++;
            
            // i is already one step past the last valid element of the mountain,
            // so the mountain length is (i - si)
            ans = Math.max(i-si, ans);

            // Reset start index to the last element of the mountain
            // This allows detection of overlapping mountains
            si=i-1;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0845_LongestMountainInArray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0845_longest_mountain_in_array/java/Solution0845_LongestMountainInArray_Approach1Test.java)
- [`Solution0845_LongestMountainInArray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0845_longest_mountain_in_array/java/Solution0845_LongestMountainInArray_Approach2Test.java)
- [`Solution0845_LongestMountainInArray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0845_longest_mountain_in_array/java/Solution0845_LongestMountainInArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
