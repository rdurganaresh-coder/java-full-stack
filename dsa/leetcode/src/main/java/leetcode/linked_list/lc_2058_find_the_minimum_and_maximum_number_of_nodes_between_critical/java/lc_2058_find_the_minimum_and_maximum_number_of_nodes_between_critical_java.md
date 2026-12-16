<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2058 — Find the Minimum and Maximum Number of Nodes Between Critical Points

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2058** | 🟡 Medium | Linked List | [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints.java`](./Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints.java) | [Open Problem](https://leetcode.com/problems/find-the-minimum-and-maximum-number-of-nodes-between-critical-points/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **critical point** in a linked list is defined as **either** a **local maxima** or a **local minima**.

A node is a **local maxima** if the current node has a value **strictly greater** than the previous node and the next node.

A node is a **local minima** if the current node has a value **strictly smaller** than the previous node and the next node.

Note that a node can only be a local maxima/minima if there exists **both** a previous node and a next node.

Given a linked list `head`, return _an array of length 2 containing_`[minDistance, maxDistance]`_where_`minDistance` _is the**minimum distance** between **any two distinct** critical points and _`maxDistance` _is the**maximum distance** between **any two distinct** critical points. If there are **fewer** than two critical points, return _`[-1, -1]`.

**Example 1:**

![](./images/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical_img1.png)
    
    
    **Input:** head = [3,1]
    **Output:** [-1,-1]
    **Explanation:** There are no critical points in [3,1].
    

**Example 2:**

![](./images/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical_img2.png)
    
    
    **Input:** head = [5,3,1,2,5,1,2]
    **Output:** [1,3]
    **Explanation:** There are three critical points:
    - [5,3,**_1_** ,2,5,1,2]: The third node is a local minima because 1 is less than 3 and 2.
    - [5,3,1,2,_**5**_ ,1,2]: The fifth node is a local maxima because 5 is greater than 2 and 1.
    - [5,3,1,2,5,_**1**_ ,2]: The sixth node is a local minima because 1 is less than 5 and 2.
    The minimum distance is between the fifth and the sixth node. minDistance = 6 - 5 = 1.
    The maximum distance is between the third and the sixth node. maxDistance = 6 - 3 = 3.
    

**Example 3:**

![](./images/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical_img3.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints.java`](./Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

A $critical~point$ depends only on three $consecutive~nodes$:

{:align=center}

The $current~node$ is a critical point if it is either a:

* $Local~maximum$ — strictly greater than both of its neighbors.
* $Local~minimum$ — strictly smaller than both of its neighbors.

{:align=center}

---

**Approach**

If the $current$ node is a critical point, we record its index.

Suppose the critical points occur at indices:

{:align=center}

The $distance$ between two critical points is the $difference$ between their indices.
**Minimum Distance**

We only need to find the $difference$ between consecutive critical points.

{:align=center}

The $global~minimum$ is the smallest among these differences.

{:align=center}

---

**Maximum Distance**

For the $global~maximum$, we only need the $first$ and $last$ critical points, because they have the largest index difference among all pairs.

{:align=center}

---

**Algorithm**

To avoid using an $auxiliary~array$, while traversing the list, we only keep track of the $first$ and $previous$ critical point indices.

IF a critical point is found:

-  For the first critical point, store its index $first~crit$.
-  For every subsequent critical point, calculate the distance from the previous critical point and update the $min~distace$.
- Update $prev~crit$ to the current critical point index.

After the traversal, the difference between $prev~crit$ and $first~crit$ gives the maximum distance.

---

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-and-maximum-number-of-nodes-between-critical-points/solutions/8492257/)_

```java
import java.util.*;

public class Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints {

    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] result = { -1, -1 };

        // Initialize minimum distance to the maximum possible value
        int minDistance = Integer.MAX_VALUE;

        // Pointers to track the previous node, current node, and indices
        ListNode previousNode = head;
        ListNode currentNode = head.next;
        int currentIndex = 1;
        int previousCriticalIndex = 0;
        int firstCriticalIndex = 0;

        while (currentNode.next != null) {
            // Check if the current node is a local maxima or minima
            if (
                (currentNode.val < previousNode.val &&
                    currentNode.val < currentNode.next.val) ||
                (currentNode.val > previousNode.val &&
                    currentNode.val > currentNode.next.val)
            ) {
                // If this is the first critical point found
                if (previousCriticalIndex == 0) {
                    previousCriticalIndex = currentIndex;
                    firstCriticalIndex = currentIndex;
                } else {
                    // Calculate the minimum distance between critical points
                    minDistance = Math.min(
                        minDistance,
                        currentIndex - previousCriticalIndex
                    );
                    previousCriticalIndex = currentIndex;
                }
            }

            // Move to the next node and update indices
            currentIndex++;
            previousNode = currentNode;
            currentNode = currentNode.next;
        }

        // If at least two critical points were found
        if (minDistance != Integer.MAX_VALUE) {
            int maxDistance = previousCriticalIndex - firstCriticalIndex;
            result = new int[] { minDistance, maxDistance };
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPointsTest.java`](../../../../../../test/java/leetcode/linked_list/lc_2058_find_the_minimum_and_maximum_number_of_nodes_between_critical/java/Solution2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPointsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
