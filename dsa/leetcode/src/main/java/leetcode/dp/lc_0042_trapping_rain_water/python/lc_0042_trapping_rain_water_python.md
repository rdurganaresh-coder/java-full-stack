[← Back to Dynamic Programming](../../README.md)

# 🧩 #42 — Trapping Rain Water (Python)

## 📖 Problem Statement

Given `n` non-negative integers representing an elevation map where the width of each bar is `1`, compute how much water it can trap after raining.

**Example 1:**

![](../java/images/lc_0042_trapping_rain_water_img1.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0042_TrappingRainWater_Approach1_test.py`](../../../../../../test/python/dp/lc_0042_trapping_rain_water/Solution0042_TrappingRainWater_Approach1_test.py) · [`Solution0042_TrappingRainWater_Approach2_test.py`](../../../../../../test/python/dp/lc_0042_trapping_rain_water/Solution0042_TrappingRainWater_Approach2_test.py) · [`Solution0042_TrappingRainWater_Approach3_test.py`](../../../../../../test/python/dp/lc_0042_trapping_rain_water/Solution0042_TrappingRainWater_Approach3_test.py)

### 🐍 Python 1: 【Video】Keep max height on the both side. — [`Solution0042_TrappingRainWater_Approach1.py`](./Solution0042_TrappingRainWater_Approach1.py)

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

```python
class Solution0042_TrappingRainWater_Approach1:
    def trap(self, height: List[int]) -> int:
        left = 0
        right = len(height) - 1
        left_max = height[left]
        right_max = height[right]
        water = 0

        while left < right:
            if left_max < right_max:
                left += 1
                left_max = max(left_max, height[left])
                water += left_max - height[left]
            else:
                right -= 1
                right_max = max(right_max, height[right])
                water += right_max - height[right]

        return water
```

### 🐍 Python 2: 🚀 Best Optimal Solution | O(n) | O(1) | Java | C++ | Python | JavaScript — [`Solution0042_TrappingRainWater_Approach2.py`](./Solution0042_TrappingRainWater_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

In this problem we are given an array where:

represents the height of a bar.

When it rains, water can be trapped between bars.

Example:

Some positions trap water because **taller bars exist on both sides**.

Key idea:

The water trapped at position `i` depends on:

---

**⚙️ Approach 1: Prefix Array (Commented Code)**

The commented code uses **two extra arrays**:

**Step 1: Calculate left maximum**

Example:

---

**Step 2: Calculate right maximum**

Example:

---

**Step 3: Calculate water**

For each index:

Then we add all trapped water.

---

**⏱️ Complexity (Prefix Array)**

**Time Complexity**

We traverse the array 3 times.

---

**Space Complexity**

Because we store two extra arrays:

---

**⚙️ Approach 2: Two Pointer (Optimal)**

Instead of storing `leftMax` and `rightMax` arrays, we can compute them **on the fly**.

We use **two pointers**:

And maintain:

These track the **highest wall seen so far from both sides**.

---

**Why Two Pointers Work**

The water trapped depends on:

If:

Then the **left side determines the water level**, because the smaller wall limits the water.

So we calculate water on the **left side** and move the left pointer.

Otherwise, the **right side determines the water level**, so we process the right side.

---

**Algorithm**

Initialize:

Then iterate:

---

**Step 1: Update maximum heights**

---

**Step 2: Decide which side to process**

If:

Water trapped at `start`:

Then move:

---

Otherwise:

Water trapped at `end`:

Then move:

---

**Why This Does Not Use Extra Memory**

Unlike the prefix approach, we **do not store arrays**.

Instead we keep only:

So memory usage stays **constant**.

---

**⏱️ Complexity (Two Pointer)**

**Time Complexity**

We traverse the array once.

---

**Space Complexity**

Only a few variables are used.

---

**💻 Code**

---

**✅ Key Idea**

Water trapped depends on:

Using two pointers allows us to **compute this without storing extra arrays**, giving:

---

_Explanation source: [original post](https://leetcode.com/problems/trapping-rain-water/solutions/7649874/)_

```python
class Solution0042_TrappingRainWater_Approach2:
    def trap(self, height):

        start = 0
        end = len(height) - 1

        leftMax = 0
        rightMax = 0
        totalWater = 0

        while start < end:

            leftMax = max(leftMax, height[start])
            rightMax = max(rightMax, height[end])

            if leftMax < rightMax:
                totalWater += leftMax - height[start]
                start += 1
            else:
                totalWater += rightMax - height[end]
                end -= 1

        return totalWater
```

### 🐍 Python 3: ✅ 2 Methods | Explained with Diagrams | Beats 100% 🔥 | Beginner Friendly 🧠  — [`Solution0042_TrappingRainWater_Approach3.py`](./Solution0042_TrappingRainWater_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The fundamental idea behind solving this problem is to determine, for each bar in the elevation map, how much water can be held above it. The amount of water above any given bar i is limited by the height of the walls around it. Specifically, the water level can only rise to the height of the shorter of the two tallest bars to its left and its right.

Therefore, for any bar at index i, the amount of trapped water is:
water_at_i = min(max_height_to_the_left, max_height_to_the_right) - height[i]

If this value is negative (meaning the current bar is taller than one of the boundaries), no water is trapped at that position. The total trapped water is the sum of water_at_i for all indices. The challenge lies in calculating this efficiently.

**Approach 1: Pre-computation using Arrays**

<!-- Describe your approach to solving the problem. -->
This approach pre-calculates the necessary maximums to avoid re-computing them for every single bar.

1. Left Max Array (left): We create an array left where left[i] stores the maximum height of a bar from index 0 up to and including i. This is populated with a single pass from left to right.

2. Right Max Array (right): Similarly, we create an array right where right[i] stores the maximum height from index i to the end of the map. This is populated with a single pass from right to left.

3. Calculate Total Water: With both left and right arrays filled, we can make a final pass through the height array. For each index i, we find the water level (min(left[i], right[i])) and add the trapped water (water_level - height[i]) to our total result.

**Walktrhough with Diagrams**

Let's see this approach through an example walkthrough

**Approach 2: Two Pointers**

This method is a space-optimized improvement over the first. Instead of using extra arrays, it uses two pointers and a few variables to achieve the same result in a single pass.

1. Initialization: We start with a left pointer at the beginning (0) and a right pointer at the end (n-1) of the array. We also initialize lMax = 0 and rMax = 0 to track the maximum heights encountered so far from each side.

2. Iteration: We move the pointers inward until they meet. In each step:

- We compare the heights at the left and right pointers.

- If height[left] is smaller than height[right], we process the left side. We know the water level at left is determined by lMax because there's a guaranteed wall (height[right]) that is taller than height[left]. So, we update lMax if needed and add lMax - height[left] to our result. Then, we increment left.

- If height[right] is smaller, we do the symmetric operation for the right side, using rMax to calculate trapped water and decrementing right.

This works because by always processing the side with the lower boundary, we ensure that the water calculation is correct.
**Walktrhough with Diagrams**

**Complexity**

**Approach 1: Pre-computation using Arrays**
- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We make three separate passes through the array.
- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We use two additional arrays (left and right) to store the maximums.

**Approach 2: Two Pointers**
- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We make a single pass through the array with two pointers.
- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We only use a constant number of variables, making it the more space-efficient solution.

**Please Upvote me**

_Explanation source: [original post](https://leetcode.com/problems/trapping-rain-water/solutions/7264704/)_

```python
class Solution0042_TrappingRainWater_Approach3(object):
    def trap(self, height):
        """
        :type height: List[int]
        :rtype: int
        """
        if not height:
            return 0

        n = len(height)
        result = 0

        left_max = [0] * n
        right_max = [0] * n

        # Fill left_max array
        left_max[0] = height[0]
        for i in range(1, n):
            left_max[i] = max(left_max[i-1], height[i])

        # Fill right_max array
        right_max[n-1] = height[n-1]
        for i in range(n-2, -1, -1):
            right_max[i] = max(right_max[i+1], height[i])

        # Calculate trapped water
        for i in range(n):
            result += min(left_max[i], right_max[i]) - height[i]

        return result
```
