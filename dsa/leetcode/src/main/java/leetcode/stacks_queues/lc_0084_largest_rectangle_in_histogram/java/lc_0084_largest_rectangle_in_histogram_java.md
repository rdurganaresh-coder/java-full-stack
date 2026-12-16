<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #84 — Largest Rectangle in Histogram

### *Stacks & Queues · Array, Stack, Monotonic Stack, Range Minimum/Maximum Query*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#84** | 🔴 Hard | Array, Stack, Monotonic Stack, Range Minimum/Maximum Query | [`Solution0084_LargestRectangleInHistogram_Approach1.java`](./Solution0084_LargestRectangleInHistogram_Approach1.java) · [`Solution0084_LargestRectangleInHistogram_Approach2.java`](./Solution0084_LargestRectangleInHistogram_Approach2.java) · [`Solution0084_LargestRectangleInHistogram_Approach3.java`](./Solution0084_LargestRectangleInHistogram_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-rectangle-in-histogram/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `heights` representing the histogram's bar height where the width of each bar is `1`, return _the area of the largest rectangle in the histogram_.

**Example 1:**

![](./images/lc_0084_largest_rectangle_in_histogram_img1.jpg)
    
    
    **Input:** heights = [2,1,5,6,2,3]
    **Output:** 10
    **Explanation:** The above is a histogram where width of each bar is 1.
    The largest rectangle is shown in the red area, which has an area = 10 units.
    

**Example 2:**

![](./images/lc_0084_largest_rectangle_in_histogram_img2.jpg)
    
    
    **Input:** heights = [2,4]
    **Output:** 4
    

**Constraints:**

  * `1 <= heights.length <= 10^5`
  * `0 <= heights[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Video Explanation — [`Solution0084_LargestRectangleInHistogram_Approach1.java`](./Solution0084_LargestRectangleInHistogram_Approach1.java)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Video Link ⭐️⭐️**

**[84. Largest Rectangle in Histogram](https://youtu.be/WTbLeCP8rwM)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

⭐️ If you are struggle with LeetCode...

**[How to use LeetCode effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ My recent video**

**33 Search in Rotated Sorted Array**

_Explanation source: [original post](https://leetcode.com/problems/largest-rectangle-in-histogram/solutions/5378360/)_

```java
import java.util.*;

import java.util.Stack;

public class Solution0084_LargestRectangleInHistogram_Approach1 {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int maxArea = 0;

        for (int i = 0; i < heights.length; i++) {
            while (stack.peek() != -1 && heights[i] <= heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }

        while (stack.peek() != -1) {
            int height = heights[stack.pop()];
            int width = heights.length - stack.peek() - 1;
            maxArea = Math.max(maxArea, height * width);
        }

        return maxArea;
    }
}
```

### 💡 Approach 2: Easiest Explanation 🧠 | Nearest greator to Left & Right logic🎯 | Java, Javascript, Python, C++ 🔥 — [`Solution0084_LargestRectangleInHistogram_Approach2.java`](./Solution0084_LargestRectangleInHistogram_Approach2.java)

#### 📝 Explanation

**Intuition**

To find the largest rectangle area, we need to determine for each bar **how far it can extend to the left and right** without encountering a shorter bar.
Using **monotonic stacks**, we can compute the **Nearest Smaller to Left (NSL)** and **Nearest Smaller to Right (NSR)** efficiently.

**Approach**

1️⃣ Use a stack to compute `left[i]` → index of the **nearest smaller element to the left**.
2️⃣ Clear stack and compute `right[i]` → index of the **nearest smaller element to the right**.
3️⃣ For each bar, calculate `width[i] = right[i] - left[i] - 1`.
4️⃣ Compute `area = heights[i] * width[i]` and track `maxArea`.
5️⃣ Return `maxArea`.

**Complexity**

- **Time complexity:** $$O(n)$$ – Each element is pushed and popped at most once.
- **Space complexity:** $$O(n)$$ – Arrays `left`, `right`, and stack storage.

**Upvote**

_Explanation source: [original post](https://leetcode.com/problems/largest-rectangle-in-histogram/solutions/7039068/)_

```java
import java.util.*;

// Java
public class Solution0084_LargestRectangleInHistogram_Approach2 {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();

        // Nearest Smaller to Left
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) stack.pop();
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear(); // Reuse stack

        // Nearest Smaller to Right
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) stack.pop();
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = right[i] - left[i] - 1;
            maxArea = Math.max(maxArea, heights[i] * width);
        }
        return maxArea;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0084_LargestRectangleInHistogram_Approach3.java`](./Solution0084_LargestRectangleInHistogram_Approach3.java)

```java
import java.util.*;

public class Solution0084_LargestRectangleInHistogram_Approach3 {
    public int largestRectangleArea(int[] heights) {
      int area = 0, n = heights.length;
      int start;
      Stack<Pair<Integer,Integer>> stack = new Stack<>();
      for(int i=0;i<heights.length;i++){
         int curHt =heights[i];
         start = i;
        while(!stack.isEmpty() && stack.peek().getValue() > curHt){
          Pair<Integer,Integer> pair = stack.pop();
          int index = pair.getKey();
          int h = pair.getValue();
          area = Math.max(area, h * (i - index));
          start = index;
        }
        stack.push(new Pair(start,curHt));
      }
      
       while(!stack.isEmpty()){
          Pair<Integer,Integer> pair = stack.pop();
          int index = pair.getKey();
          int h = pair.getValue();
          area = Math.max(area, h * (n - index));
       }
        return area;
    }
  
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0084_LargestRectangleInHistogram_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0084_largest_rectangle_in_histogram/java/Solution0084_LargestRectangleInHistogram_Approach1Test.java)
- [`Solution0084_LargestRectangleInHistogram_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0084_largest_rectangle_in_histogram/java/Solution0084_LargestRectangleInHistogram_Approach2Test.java)
- [`Solution0084_LargestRectangleInHistogram_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0084_largest_rectangle_in_histogram/java/Solution0084_LargestRectangleInHistogram_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
