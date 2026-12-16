<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #42 — Trapping Rain Water

### *Dynamic Programming · Array, Two Pointers, Dynamic Programming, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#42** | 🔴 Hard | Array, Two Pointers, Dynamic Programming, Stack, Monotonic Stack | [`Solution0042_TrappingRainWater_Approach1.java`](./Solution0042_TrappingRainWater_Approach1.java) · [`Solution0042_TrappingRainWater_Approach2.java`](./Solution0042_TrappingRainWater_Approach2.java) · [`Solution0042_TrappingRainWater_Approach3.java`](./Solution0042_TrappingRainWater_Approach3.java) | [Open Problem](https://leetcode.com/problems/trapping-rain-water/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `n` non-negative integers representing an elevation map where the width of each bar is `1`, compute how much water it can trap after raining.

**Example 1:**

![](./images/lc_0042_trapping_rain_water_img1.png)
    
    
    **Input:** height = [0,1,0,2,1,0,1,3,2,1,2,1]
    **Output:** 6
    **Explanation:** The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1]. In this case, 6 units of rain water (blue section) are being trapped.
    

**Example 2:**
    
    
    **Input:** height = [4,2,0,3,2,5]
    **Output:** 9
    

**Constraints:**

  * `n == height.length`
  * `1 <= n <= 2 * 10^4`
  * `0 <= height[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Keep max height on the both side. — [`Solution0042_TrappingRainWater_Approach1.java`](./Solution0042_TrappingRainWater_Approach1.java)

#### 📝 Explanation

**Intuition**

Keep max height on the both side.

---

**Solution Video**

**[⭐️ Trapping Rain Water video is available from here](https://youtu.be/7yg_WJA35uo)**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

To keep water, we have to have a bar on the left side and on the right side. Between them, we can keep water.

Let's think about this example.

I think we can easily imagine that we can keep water at `0 height`(= index `2`), because we have bars in the adjacent places(= index `1` and `3`).

But how about `1 height` at index `1`. We can keep water there. I think left side is easy to imagine because we have a bar in adjacent place(= index `0`). But how about right side? In the end, we can keep water because we have `3 height` at index `4`.

---

Question

How can we judge if we can have water when there is some distance between water and a bar? In this case, water is at index `1` and the bar is at index `4`.

---

My strategy is to keep `max height of left and right`. I'll show you how algorithm works.

**How it works**

`L` is current left pointer.
`R` is current right pointer.
`left max` is max height of left side we found so far. Initialized with the first number.
`right max` is max height of right side we found so far. Initialized with the last number
`water` is return value.

If `L` is smaller than `R`, we continue. After that, check `left max` and `right max` and **take smaller max height**. I'll explain why later.

In this case, they are the same, so we can choose one of them. I'll take `right`.

First of all, move `R` to the next.

Next, update `right max` if current bar is taller than current `right max`.

Then, count number of water. Formula is

`water` should be `0`.

Next, `L < R`, so we continue

First of all, take smaller max height between left and right. I'll take `left max`.

Move `L` to the next and update `left max` if needed. No udpate this time.

Then here is an important point. `water` should be

Are you sure?

Yes, I'm sure.

---

⭐️ Points

We take smaller max height between left(= `2 height`) and right(= `3 height`) and handle left side because `left max` is smaller than `right max`. That means we don't have to care about right side because we know that we have current tallest bar(= `3 height` at index `4`) on the right side, so at least we can keep water at `2 height`(= `left max`)

---

That's the reason why we take smaller max height.

We can take 2 height as max height but there is bar at index `1`. That's why

I'll speed up.

`L < R`, so we continue.
Move `L` to the next because left max is smaller than right max and update `left max` if needed. No update this time.

`water` should be...

Next, `L < R`, so we continue.
Move `L` to the next because left max is smaller than right max and update `left max` if needed. No update this time.

`water` should be...

Next, `L < R`, so we continue.
Move `L` to the next because left max is smaller than right max and update `left max` if needed. we found `3` this time.

`water` should be...

Now `L == R`. We stop iteration.

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialize pointers and variables**:
   - Initialize two pointers `left` and `right` at the beginning and end of the `height` list respectively.
   - Initialize variables `left_max` and `right_max` to store the maximum height encountered from the left and right sides respectively.
   - Initialize a variable `water` to keep track of the total trapped water.

2. **Loop until pointers meet**:
   - Continue looping while `left` pointer is less than `right` pointer, indicating there are still bars to process.

3. **Check which side to move**:
   - Compare `left_max` and `right_max` heights.
   - If `left_max` is less than `right_max`, move the `left` pointer to the right and update `left_max`.
   - Otherwise, move the `right` pointer to the left and update `right_max`.

4. **Calculate trapped water**:
   - Calculate the water trapped at the current position based on the difference between the maximum height and the current height.
   - Accumulate this water amount to the `water` variable.

5. **Return total trapped water**:
   - After the loop ends, return the total trapped water accumulated in the `water` variable.

This algorithm efficiently iterates through the elevation map, moving pointers inward based on the comparison of maximum heights encountered so far from both sides, ultimately calculating the total trapped water between the bars.

---

**⭐️ Subscribe URL**

---

**Related question**

**[⭐️ Coin Change video is available from here](https://youtu.be/IrHPiwWUTKw)**

_Explanation source: [original post](https://leetcode.com/problems/trapping-rain-water/solutions/5126477/)_

```java
import java.util.*;

public class Solution0042_TrappingRainWater_Approach1 {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = height[left];
        int rightMax = height[right];
        int water = 0;

        while (left < right) {
            if (leftMax < rightMax) {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
            }
        }

        return water;        
    }
}
```

### 💡 Approach 2: Two Pointers Approach | Beats 100% | Detailed Dry Run — [`Solution0042_TrappingRainWater_Approach2.java`](./Solution0042_TrappingRainWater_Approach2.java)

#### 📝 Explanation

**Intuition**

- Water at any position depends on the maximum bar to the left and the maximum bar to the right.
- Instead of precomputing with extra arrays, we can use two pointers with running max values.

**Approach**

- Maintain two pointers left and right.

- Track leftMax and rightMax.

- If height[left] < height[right], then water trapped at left depends only on leftMax.

- If height[left] >= leftMax, update leftMax.

- Else, add leftMax - height[left].

- Move left++.

- Else do the same for right using rightMax.

**Dry Run**

**Complexity**

- Time complexity:
O(N), where N is size of height array.

- Space complexity:
O(1), no extra space is used.

_Explanation source: [original post](https://leetcode.com/problems/trapping-rain-water/solutions/7154224/)_

```java
import java.util.*;

public class Solution0042_TrappingRainWater_Approach2 {
    public int trap(int[] height) {
        int n = height.length;
        int left = 0, right = n-1;
        int leftMax = 0, rightMax = 0;
        int res = 0;
        while (left <= right) {
            if (height[left] <= height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    res += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    res += rightMax - height[right];
                }
                right--;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0042_TrappingRainWater_Approach3.java`](./Solution0042_TrappingRainWater_Approach3.java)

```java
import java.util.*;

public class Solution0042_TrappingRainWater_Approach3 {

    public int trap(int[] heights) {
        int left[] = new int[heights.length], right[] = new int[heights.length], max =
            heights[0], c = 0;

        for (int i = 0; i < heights.length; i++) {
            left[i] = Math.max(heights[i], max);
            max = left[i];
        }

        max = heights[heights.length - 1];
        for (int i = heights.length - 1; i >= 0; i--) {
            right[i] = Math.max(heights[i], max);
            max = right[i];
        }

        for (int i = 0; i < heights.length; i++) {
            c = c + Math.min(left[i], right[i]) - heights[i];
        }
        return c;
    }
}

//O(1) space
class Solution {

    public int trap(int[] heights) {
        if (heights.length == 0) return 0;

        int l = 0, r = heights.length - 1;
        int leftMax = heights[l], rightMax = heights[r];
        int res = 0;

        while (l < r) {
            if (leftMax < rightMax) {
                l++;
                leftMax = Math.max(leftMax, heights[l]);
                res += leftMax - heights[l];
            } else {
                r--;
                rightMax = Math.max(rightMax, heights[r]);
                res += rightMax - heights[r];
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0042_TrappingRainWater_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0042_trapping_rain_water/java/Solution0042_TrappingRainWater_Approach1Test.java)
- [`Solution0042_TrappingRainWater_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0042_trapping_rain_water/java/Solution0042_TrappingRainWater_Approach2Test.java)
- [`Solution0042_TrappingRainWater_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0042_trapping_rain_water/java/Solution0042_TrappingRainWater_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
