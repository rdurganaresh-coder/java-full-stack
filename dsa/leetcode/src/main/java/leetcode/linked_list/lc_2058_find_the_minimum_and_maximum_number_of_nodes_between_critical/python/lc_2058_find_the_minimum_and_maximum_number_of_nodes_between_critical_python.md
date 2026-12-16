[← Back to Linked Lists](../../README.md)

# 🧩 #2058 — Find the Minimum and Maximum Number of Nodes Between Critical Points (Python)

## 📖 Problem Statement

A **critical point** in a linked list is defined as **either** a **local maxima** or a **local minima**.

A node is a **local maxima** if the current node has a value **strictly greater** than the previous node and the next node.

A node is a **local minima** if the current node has a value **strictly smaller** than the previous node and the next node.

Note that a node can only be a local maxima/minima if there exists **both** a previous node and a next node.

Given a linked list `head`, return _an array of length 2 containing_`[minDistance, maxDistance]`_where_`minDistance` _is the**minimum distance** between **any two distinct** critical points and _`maxDistance` _is the**maximum distance** between **any two distinct** critical points. If there are **fewer** than two critical points, return _`[-1, -1]`.

**Example 1:**

![](../java/images/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical_img1.png)
    
    
    **Input:** head = [3,1]
    **Output:** [-1,-1]
    **Explanation:** There are no critical points in [3,1].
    

**Example 2:**

![](../java/images/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical_img2.png)
    
    
    **Input:** head = [5,3,1,2,5,1,2]
    **Output:** [1,3]
    **Explanation:** There are three critical points:
    - [5,3,**_1_** ,2,5,1,2]: The third node is a local minima because 1 is less than 3 and 2.
    - [5,3,1,2,_**5**_ ,1,2]: The fifth node is a local maxima because 5 is greater than 2 and 1.
    - [5,3,1,2,5,_**1**_ ,2]: The sixth node is a local minima because 1 is less than 5 and 2.
    The minimum distance is between the fifth and the sixth node. minDistance = 6 - 5 = 1.
    The maximum distance is between the third and the sixth node. maxDistance = 6 - 3 = 3.
    

**Example 3:**

![](../java/images/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical_img3.png)
    
    
    **Input:** head = [1,3,2,2,3,2,2,2,7]
    **Output:** [3,3]
    **Explanation:** There are two critical points:
    - [1,_**3**_ ,2,2,3,2,2,2,7]: The second node is a local maxima because 3 is greater than 1 and 2.
    - [1,3,2,2,_**3**_ ,2,2,2,7]: The fifth node is a local maxima because 3 is greater than 2 and 2.
    Both the minimum and maximum distances are between the second and the fifth node.
    Thus, minDistance and maxDistance is 5 - 2 = 3.
    Note that the last node is not considered a local maxima because it does not have a next node.
    

**Constraints:**

  * The number of nodes in the list is in the range `[2, 10^5]`.
  * `1 <= Node.val <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach1_test.py`](../../../../../../test/python/linked_list/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical/Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach1_test.py) · [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2_test.py`](../../../../../../test/python/linked_list/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical/Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2_test.py) · [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach3_test.py`](../../../../../../test/python/linked_list/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical/Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach1.py`](./Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach1.py)

```python
class Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach1:
    def nodesBetweenCriticalPoints(self, head: Optional[ListNode]) -> List[int]:
        result = [-1, -1]

        # Initialize minimum distance to the maximum possible value
        min_distance = float("inf")

        # Pointers to track the previous node, current node, and indices
        previous_node = head
        current_node = head.next
        current_index = 1
        previous_critical_index = 0
        first_critical_index = 0

        while current_node.next is not None:
            # Check if the current node is a local maxima or minima
            if (
                current_node.val < previous_node.val
                and current_node.val < current_node.next.val
            ) or (
                current_node.val > previous_node.val
                and current_node.val > current_node.next.val
            ):

                # If this is the first critical point found
                if previous_critical_index == 0:
                    previous_critical_index = current_index
                    first_critical_index = current_index
                else:
                    # Calculate the minimum distance between critical points
                    min_distance = min(
                        min_distance, current_index - previous_critical_index
                    )
                    previous_critical_index = current_index

            # Move to the next node and update indices
            current_index += 1
            previous_node = current_node
            current_node = current_node.next

        # If at least two critical points were found
        if min_distance != float("inf"):
            max_distance = previous_critical_index - first_critical_index
            result = [min_distance, max_distance]

        return result
```

### 🐍 Python 2: ᯓ★ 100% beats! | Pointer's Visualization with Images | 2 Simple Approachs ✈︎ — [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2.py`](./Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2.py)

#### 📝 Explanation

**ᯓ★ Intuition**

A **critical point** is a node that is either:

- A local maximum: greater than both neighbors.
- A local minimum: smaller than both neighbors.

We only care about the **positions** of these critical points.

***For example:***

- min = Local Minimum
- max = Local Maximum

Once we know these positions:

- The minimum distance will always be between two **consecutive** critical points.
- The maximum distance will always be between the **first** and **last** critical point.

So we don't need to compare every pair.

---

**Approach 1: Convert to Array!**

**Approach 2: Single Pass Using Pointers!**

---

<a id="approach-1"></a>

**ᯓ★ Approach 1: Convert to Array**

**Step 1: Convert the Linked List to an Array**

It is easier to compare `previous, current, next` using an array. So we first store all node values:

**Step 2: Find Critical Points**

A node can only be a critical point if it has both a previous node and a next node. So we check:

For every `i`:

**Local Maximum**

**Local Minimum**

If either condition is true, store `i`.

**Step 3: If Fewer Than 2 Critical Points**

A distance needs two different critical points. So if:

return:

**Step 4: Find Maximum Distance**

The farthest two critical points are simply the first and last ones.

If:

then:

So:

**Step 5: Find Minimum Distance**

The closest pair must be adjacent in the critical-point list.

For:

possible consecutive distances are:

So:

We only check consecutive critical points because if we skip one, `criticalPoints[i] ... criticalPoints[j]`, the distance will always be at least as large as the distance between some consecutive points in between.

**Dry Run**

Consider:

Check every middle element:

So:

**Minimum Distance**

Therefore:

**Maximum Distance**

Therefore:

**Final answer:**

<a id="approach-2"></a>

**ᯓ★ Approach 2: Single Pass Using Pointers**

Storing every value in an array works, but it uses extra `O(n)` space just to hold the values. Since we only ever look at three nodes at a time — `prev`, `cur`, and `next` — we can walk the list once and carry those three pointers along, without ever building an array.

**Step 1: Set Up the Three Pointers**

We start with:

`idx` tracks the position of `cur`, exactly like the array index did in Approach 1.

**Step 2: Slide the Window Forward**

At each step we look at `cur->next` as the third pointer:

Now `prev`, `cur`, and `next` play the same role as `nums[i-1]`, `nums[i]`, `nums[i+1]` did before. We check the same two conditions:

**Step 3: Track First, Last, and Minimum Distance on the Fly**

Instead of collecting every critical point into a list, we only need to remember:

Whenever a new critical point is found at position `idx`:

- If this is the **first** one, just record it as `firstCritical` and `lastCritical`.
- Otherwise, update `minDist` using the gap from the previous critical point, then move `lastCritical` forward to `idx`.

**Step 4: Advance the Window**

After processing `cur`, shift everything one step forward:

**Step 5: Compute the Answer**

Once the traversal finishes:

- If `firstCritical` was never set, or only one critical point was ever found, there is no valid pair, so return `[-1, -1]`.
- Otherwise, the maximum distance is simply the gap between the first and last critical point found:

and `minDist` was already computed incrementally while walking the list.

---

**ᯓ★ Code**

**Approach 1: Using an Array**

**Approach 2: Using Pointers (Single Pass)**

**Complexity**

Let `n` be the number of nodes.

**Approach 1: Using an Array**

**Time complexity:**

We traverse the linked list once and then scan the array and critical points once.

**Space complexity:**

because we store the node values and critical-point positions.

**Approach 2: Using Pointers (Single Pass)**

**Time complexity:**

We still visit every node exactly once.

**Space complexity:**

because we only keep a fixed number of pointers and integer variables, with no array or list used to store values or positions.

---

**ᯓ★ Upvote!**

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-and-maximum-number-of-nodes-between-critical-points/solutions/8492327/)_

```python
class Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach2:
    def nodesBetweenCriticalPoints(self, head):
        nums = []

        while head:
            nums.append(head.val)
            head = head.next

        criticalPoints = []

        n = len(nums)

        for i in range(1, n - 1):
            if nums[i] > nums[i - 1] and nums[i] > nums[i + 1]:
                criticalPoints.append(i)
            elif nums[i] < nums[i - 1] and nums[i] < nums[i + 1]:
                criticalPoints.append(i)

        m = len(criticalPoints)

        if m < 2:
            return [-1, -1]

        minDist = float('inf')

        maxDist = criticalPoints[m - 1] - criticalPoints[0]

        for i in range(1, m):
            minDist = min(
                minDist,
                criticalPoints[i] - criticalPoints[i - 1]
            )

        return [minDist, maxDist]
```

### 🐍 Python 3: God is Great 449 — [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach3.py`](./Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-and-maximum-number-of-nodes-between-critical-points/solutions/8492955/)_

```python
class Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints_Approach3:
    def nodesBetweenCriticalPoints(self, head: Optional[ListNode]) -> List[int]:
        if not head or not head.next or not head.next.next:
            return [-1, -1]

        criticalPts = []  
        prev = head
        curr = head.next
        pos = 1  

        while curr.next:
            # 1. Traverse and find points
            if (curr.val > prev.val and curr.val > curr.next.val) or (curr.val < prev.val and curr.val < curr.next.val):
                criticalPts.append(pos)  # Record position of critical points
            prev = curr
            curr = curr.next
            pos += 1  

        if len(criticalPts) < 2:
            return [-1, -1]

        # 2. Calculate Distances
        minDist = float('inf')
        maxDist = criticalPts[-1] - criticalPts[0]

        for i in range(1, len(criticalPts)):
            minDist = min(minDist, criticalPts[i] - criticalPts[i - 1])  # Find the minimum distance

        # Return the result
        return [minDist, maxDist]
```
