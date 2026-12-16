<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #11 — Container With Most Water

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#11** | 🟡 Medium | Array, Two Pointers, Greedy | [`Solution0011_ContainerWithMostWater_Approach1.java`](./Solution0011_ContainerWithMostWater_Approach1.java) · [`Solution0011_ContainerWithMostWater_Approach2.java`](./Solution0011_ContainerWithMostWater_Approach2.java) | [Open Problem](https://leetcode.com/problems/container-with-most-water/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `height` of length `n`. There are `n` vertical lines drawn such that the two endpoints of the `i^th` line are `(i, 0)` and `(i, height[i])`.

Find two lines that together with the x-axis form a container, such that the container contains the most water.

Return _the maximum amount of water a container can store_.

**Notice** that you may not slant the container.

**Example 1:**

![](./images/lc_0011_container_with_most_water_img1.jpg)
    
    
    **Input:** height = [1,8,6,2,5,4,8,3,7]
    **Output:** 49
    **Explanation:** The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.
    

**Example 2:**
    
    
    **Input:** height = [1,1]
    **Output:** 1
    

**Constraints:**

  * `n == height.length`
  * `2 <= n <= 10^5`
  * `0 <= height[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple Two Pointer Solution — [`Solution0011_ContainerWithMostWater_Approach1.java`](./Solution0011_ContainerWithMostWater_Approach1.java)

#### 📝 Explanation

**Intuition**

Using two pointer to get width easily and improve time complexity from $$O(n^2)$$ to $$O(n)$$.

---

**Solution Video Link**

**[⭐️ 11. Container with Most Water is available from here](https://youtu.be/-nvQm6f84Yg)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews.**

Thank you for your support!

---

**Approach**

Simply, we calculate max area of rectangle then return it. Formula is

Let's think about `width` and `height` with this example.

Each number is `height`, so we can easily get `height`. But how about `width`?

`width` is also simple. It's just distance between two heights. That's why it's good idea to have two pointers `left` and `right`.

Let's see how it works!

For height, we take smaller height between `left` and `right`, **because if we calculate based on the taller height, the water would overflow from the container.**

Current max area should be

After that, we want to move one of the pointers. How can we judge it? It's simple. We want to keep taller height between `left` and `right` because there is a possibility that we will get max area with the taller height.

In this case,

So we move the left pointer to next.

We will repeat the same process until we break `left < right` condition. I'll speed up.

In the above case, we can also move `R` instead of `L` because `L` and `R`are the same(= `8`).

Now `L` and `R` are the same index. We shop iteration.

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialization**:

    - `max_area = 0`: Initialize a variable `max_area` to keep track of the maximum area of water.
    - `left = 0`: Initialize a pointer `left` at the beginning of the array.
    - `right = len(height) - 1`: Initialize another pointer `right` at the end of the array.

2. **Main Loop**:

    - `while left < right`: Continue looping until `left` pointer is not equal to or exceeds the `right` pointer.

3. **Calculating Current Area**:

    - `current_area = (right - left) * min(height[left], height[right])`: Calculate the area of the container formed by the two lines at indices `left` and `right`. It is the width of the container (distance between the two pointers) multiplied by the minimum of the heights of the two lines.

4. **Updating Maximum Area**:

    - `max_area = max(max_area, current_area)`: Update `max_area` to be the maximum of its current value and `current_area`. This ensures that `max_area` always holds the maximum area encountered so far.

5. **Moving Pointers**:

    - `if height[left] < height[right]: left += 1`: If the height of the line at the `left` pointer is less than the height of the line at the `right` pointer, increment the `left` pointer. This means we're trying to find a line with greater height to potentially increase the area.
    - `else: right -= 1`: Otherwise, decrement the `right` pointer. This means we're trying to find a line with greater height on the right side to potentially increase the area.

6. **Return Maximum Area**:

    - `return max_area`: After the loop ends, return the maximum area calculated.

Overall, this algorithm uses a two-pointer approach to scan the array from both ends towards the center, continuously updating the maximum area encountered so far until the pointers meet. This approach ensures that all possible container areas are considered while minimizing unnecessary computations.

---

Thank you for reading my post.

---

**Next Question**

**[⭐️ 13. Roman to Integer is available from here](https://youtu.be/yUYp0LlVXH4)**

[

_Explanation source: [original post](https://leetcode.com/problems/container-with-most-water/solutions/5139915/)_

```java
import java.util.*;

public class Solution0011_ContainerWithMostWater_Approach1 {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;

        while (left < right) {
            maxArea = Math.max(maxArea, (right - left) * Math.min(height[left], height[right]));

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0011_ContainerWithMostWater_Approach2.java`](./Solution0011_ContainerWithMostWater_Approach2.java)

```java
import java.util.*;

public class Solution0011_ContainerWithMostWater_Approach2 {

    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int res = 0;
        while (left < right) {
            int containerLength = right - left;
            int area = containerLength * Math.min(height[left], height[right]);
            res = Math.max(res, area);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0011_ContainerWithMostWater_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0011_container_with_most_water/java/Solution0011_ContainerWithMostWater_Approach1Test.java)
- [`Solution0011_ContainerWithMostWater_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0011_container_with_most_water/java/Solution0011_ContainerWithMostWater_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
