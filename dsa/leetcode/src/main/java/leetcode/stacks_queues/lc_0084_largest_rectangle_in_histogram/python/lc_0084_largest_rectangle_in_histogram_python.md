[← Back to Stacks & Queues](../../README.md)

# 🧩 #84 — Largest Rectangle in Histogram (Python)

## 📖 Problem Statement

Given an array of integers `heights` representing the histogram's bar height where the width of each bar is `1`, return _the area of the largest rectangle in the histogram_.

**Example 1:**

![](../java/images/lc_0084_largest_rectangle_in_histogram_img1.jpg)
    
    
    **Input:** heights = [2,1,5,6,2,3]
    **Output:** 10
    **Explanation:** The above is a histogram where width of each bar is 1.
    The largest rectangle is shown in the red area, which has an area = 10 units.
    

**Example 2:**

![](../java/images/lc_0084_largest_rectangle_in_histogram_img2.jpg)
    
    
    **Input:** heights = [2,4]
    **Output:** 4
    

**Constraints:**

  * `1 <= heights.length <= 10^5`
  * `0 <= heights[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0084_LargestRectangleInHistogram_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0084_largest_rectangle_in_histogram/Solution0084_LargestRectangleInHistogram_Approach1_test.py) · [`Solution0084_LargestRectangleInHistogram_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0084_largest_rectangle_in_histogram/Solution0084_LargestRectangleInHistogram_Approach2_test.py) · [`Solution0084_LargestRectangleInHistogram_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0084_largest_rectangle_in_histogram/Solution0084_LargestRectangleInHistogram_Approach3_test.py)

### 🐍 Python 1: Video Explanation — [`Solution0084_LargestRectangleInHistogram_Approach1.py`](./Solution0084_LargestRectangleInHistogram_Approach1.py)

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

```python
class Solution0084_LargestRectangleInHistogram_Approach1:
    def largestRectangleArea(self, heights: List[int]) -> int:
        stack = [-1]
        max_area = 0

        for i in range(len(heights)):
            while stack[-1] != -1 and heights[i] <= heights[stack[-1]]:
                height = heights[stack.pop()]
                width = i - stack[-1] - 1
                max_area = max(max_area, height * width)
            stack.append(i)

        while stack[-1] != -1:
            height = heights[stack.pop()]
            width = len(heights) - stack[-1] - 1
            max_area = max(max_area, height * width)

        return max_area
```

### 🐍 Python 2: [Using Stack🔥] | Beginner Friendly Explanation 🚀 | C++, Java, Python3, JavaScript 💪 — [`Solution0084_LargestRectangleInHistogram_Approach2.py`](./Solution0084_LargestRectangleInHistogram_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

To find the largest rectangle in a histogram, for each bar we want to determine:

* How far left and right the rectangle can extend while being at least as tall as the current bar.
  This means we need the **Previous Smaller Element (PSE)** and the **Next Smaller Element (NSE)** for each bar.
  Using a stack helps efficiently compute this during a single pass.

---

**🛠️ Approach**

1. **Initialize** an empty stack to store indices.
2. **Iterate** through each index in the `heights` array:

   * If the current bar is **shorter** than the bar at the stack's top, that means we've found the NSE for the bar at the top of the stack.
   * Pop from the stack and calculate area for the popped bar:

     * Height = `heights[bar]`
     * Width = `current index - index before popped element - 1`
     * Update `area` as the maximum of current and newly computed area.
   * Push current index to the stack.
3. After the loop, **clear the stack**:

   * For each remaining bar, NSE is assumed to be `length`.
   * Again compute the area similarly as above.
4. **Return the maximum area** found.

This approach ensures **every bar is pushed and popped at most once**, making it very efficient.

---

**⏱️ Complexity**

* **Time Complexity:** $O(n)$
* **Space Complexity:** $O(n)$

---

---

_Explanation source: [original post](https://leetcode.com/problems/largest-rectangle-in-histogram/solutions/6757248/)_

```python
class Solution0084_LargestRectangleInHistogram_Approach2:
    def largestRectangleArea(self, heights: List[int]) -> int:
        stack = []
        area = 0
        length = len(heights)

        for i in range(length):
            while stack and heights[i] < heights[stack[-1]]:
                bar = stack.pop()
                pse = stack[-1] if stack else -1
                nse = i
                area = max(area, heights[bar] * (nse - pse - 1))
            stack.append(i)

        while stack:
            bar = stack.pop()
            pse = stack[-1] if stack else -1
            nse = length
            area = max(area, heights[bar] * (nse - pse - 1))

        return area
```

### 🐍 Python 3: NeetCode Python — [`Solution0084_LargestRectangleInHistogram_Approach3.py`](./Solution0084_LargestRectangleInHistogram_Approach3.py)

```python
class Solution0084_LargestRectangleInHistogram_Approach3:
    def largestRectangleArea(self, heights: List[int]) -> int:
        maxArea = 0
        stack = []  # pair: (index, height)

        for i, h in enumerate(heights):
            start = i
            while stack and stack[-1][1] > h:
                index, height = stack.pop()
                maxArea = max(maxArea, height * (i - index))
                start = index
            stack.append((start, h))

        for i, h in stack:
            maxArea = max(maxArea, h * (len(heights) - i))
        return maxArea
```
