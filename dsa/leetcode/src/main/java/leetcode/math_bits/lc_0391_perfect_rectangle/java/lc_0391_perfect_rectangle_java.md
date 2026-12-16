<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #391 — Perfect Rectangle

### *Bit Manipulation & Math · Array, Hash Table, Math, Geometry, Sweep Line*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#391** | 🔴 Hard | Array, Hash Table, Math, Geometry, Sweep Line | [`Solution0391_PerfectRectangle_Approach1.java`](./Solution0391_PerfectRectangle_Approach1.java) · [`Solution0391_PerfectRectangle_Approach2.java`](./Solution0391_PerfectRectangle_Approach2.java) · [`Solution0391_PerfectRectangle_Approach3.java`](./Solution0391_PerfectRectangle_Approach3.java) | [Open Problem](https://leetcode.com/problems/perfect-rectangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `rectangles` where `rectangles[i] = [x_i, y_i, a_i, b_i]` represents an axis-aligned rectangle. The bottom-left point of the rectangle is `(x_i, y_i)` and the top-right point of it is `(a_i, b_i)`.

Return `true` _if all the rectangles together form an exact cover of a rectangular region_.

**Example 1:**

![](./images/lc_0391_perfect_rectangle_img1.jpg)
    
    
    **Input:** rectangles = [[1,1,3,3],[3,1,4,2],[3,2,4,4],[1,3,2,4],[2,3,3,4]]
    **Output:** true
    **Explanation:** All 5 rectangles together form an exact cover of a rectangular region.
    

**Example 2:**

![](./images/lc_0391_perfect_rectangle_img2.jpg)
    
    
    **Input:** rectangles = [[1,1,2,3],[1,3,2,4],[3,1,4,2],[3,2,4,4]]
    **Output:** false
    **Explanation:** Because there is a gap between the two rectangular regions.
    

**Example 3:**

![](./images/lc_0391_perfect_rectangle_img3.jpg)
    
    
    **Input:** rectangles = [[1,1,3,3],[3,1,4,2],[1,3,2,4],[2,2,4,4]]
    **Output:** false
    **Explanation:** Because two of the rectangles overlap with each other.
    

**Constraints:**

  * `1 <= rectangles.length <= 2 * 10^4`
  * `rectangles[i].length == 4`
  * `-10^5 <= x_i < a_i <= 10^5`
  * `-10^5 <= y_i < b_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Verify Perfect Rectangle Cover Using Area and Corner Validation — [`Solution0391_PerfectRectangle_Approach1.java`](./Solution0391_PerfectRectangle_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem can be solved by checking if the union of all rectangles forms a perfect rectangle without overlaps or gaps:
Ensure the sum of individual areas matches the area of the bounding rectangle.
Track corners to detect overlaps and ensure the result has exactly four unique bounding corners.

**Approach**

Bounding Rectangle: Compute the minimum and maximum x and  y values to define the bounding rectangle.
Total Area: Calculate the sum of all rectangle areas and compare it with the bounding rectangle's area.
Corner Tracking: Use a HashSet to manage corners. Each corner is added/removed based on its presence to detect overlaps or missing areas

**Complexity**

- Time complexity:
O(n) , Each rectangle is processed once, with constant-time operations for area calculation and corner management.

- Space complexity:
O(n) , The HashSet tracks up to 4× rectangles.length corners.

_Explanation source: [original post](https://leetcode.com/problems/perfect-rectangle/solutions/6227365/)_

```java
import java.util.*;

import java.util.HashSet;

public class Solution0391_PerfectRectangle_Approach1 {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        long totalArea = 0;

        HashSet<String> cornerSet = new HashSet<>();

        for (int[] rect : rectangles) {
            int x1 = rect[0], y1 = rect[1];
            int x2 = rect[2], y2 = rect[3];
            minX = Math.min(minX, x1);
            minY = Math.min(minY, y1);
            maxX = Math.max(maxX, x2);
            maxY = Math.max(maxY, y2);
            totalArea += (long) (x2 - x1) * (y2 - y1);
            String[] corners = {
                x1 + "," + y1, x1 + "," + y2,
                x2 + "," + y1, x2 + "," + y2
            };

            for (String corner : corners) {
                if (!cornerSet.add(corner)) {
                    cornerSet.remove(corner);
                }
            }
        }
        long boundingArea = (long) (maxX - minX) * (maxY - minY);
        if (totalArea != boundingArea) return false;

        if (cornerSet.size() != 4 || 
            !cornerSet.contains(minX + "," + minY) ||
            !cornerSet.contains(minX + "," + maxY) ||
            !cornerSet.contains(maxX + "," + minY) ||
            !cornerSet.contains(maxX + "," + maxY)) {
            return false;
        }

        return true;
    }
}
```

### 💡 Approach 2: Java Best Solution — [`Solution0391_PerfectRectangle_Approach2.java`](./Solution0391_PerfectRectangle_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

To determine if a set of small rectangles exactly forms a single large rectangle without overlaps or gaps, we can compare:

- The sum of the areas of all small rectangles.

- The area of the bounding rectangle formed by the outermost edges.

If the total area matches and there are no overlaps, then the rectangles perfectly cover the larger rectangle.

**Approach**

<!-- Describe your approach to solving the problem. -->

1. Track the bounding rectangle:

- Find the minimum x and y (bottom-left corner).

- Find the maximum x and y (top-right corner).

- These define the coordinates of the overall rectangle.

2. Calculate total area:

- For each rectangle, compute and sum up its area:

- area = (x2 - x1).(y2-y1)
3. Detect overlaps using a TreeSet:

- Use a custom comparator in a TreeSet to avoid adding overlapping rectangles.

- Rectangles that overlap will not be added due to the comparator logic returning 0 in case of overlap.

- If set.add(i) fails (meaning an overlap exists), return false.
4. Final check:
- Ensure the sum of all small rectangles’ areas equals the area of the bounding rectangle:

totalArea==(maxA−minX)⋅(maxB−minY)
**Complexity**

- Time complexity:O(nlogn)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/perfect-rectangle/solutions/6702692/)_

```java
import java.util.*;

public class Solution0391_PerfectRectangle_Approach2 {
    public boolean isRectangleCover(int[][] rectangles) {
        TreeSet<int[]> set = new TreeSet<int[]>((a, b) -> {
            if (a[3] <= b[1]) return -1;
            else if (a[1] >= b[3]) return 1;
            else if (a[2] <= b[0]) return -1;
            else if (a[0] >= b[2]) return 1;
            else return 0;
        });
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxA = Integer.MIN_VALUE, maxB = Integer.MIN_VALUE;
        int totalArea = 0;
        for (int[] i : rectangles) {
            if (i[0] < minX) {
                minX = i[0];
            } if (i[1] < minY) {
                minY = i[1];
            } if (i[2] > maxA) {
                maxA = i[2];
            } if (i[3] > maxB) {
                maxB = i[3];
            }
            totalArea += (i[2] - i[0]) * (i[3] - i[1]);
            if (!set.add(i)) return false;
        }
        return totalArea == (maxA - minX) * (maxB - minY);
    }
}
```

### 💡 Approach 3: Java | Line Sweep | Beats 82% — [`Solution0391_PerfectRectangle_Approach3.java`](./Solution0391_PerfectRectangle_Approach3.java)

#### 📝 Explanation

**Intuition & Approach**

- Imagine moving upwards y=0 to y=max_y, so for a perfect range 'x_range' i.e. {x_start, x_end} should remain same
- There would be 2 type of events, addition to 'x_range' (start of new rectangle) & deletion (end of rectangle)
- These summarizes to:
    - For y_start & y_end, x_range should be covered in one range
    - For other y (as per events) x_ranges of addition & deletion should be same with no overlaps

**Complexity**

- Time complexity: $$O(n*log(n))$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/perfect-rectangle/solutions/8100472/)_

```java
import java.util.*;

public class Solution0391_PerfectRectangle_Approach3 {
    private int lineSweep(int n, int[][] arr, int idx, List<List<Integer>> ranges){
        int curr_y = arr[idx][0], tmp[] = new int[]{arr[idx][1], arr[idx][2]};
        idx++;
        for(; idx < n && curr_y == arr[idx][0]; idx++){
            if(arr[idx][1] < tmp[1]) return -1;
            if(tmp[1] == arr[idx][1]) {
                tmp[1] = arr[idx][2];
                continue;
            } else {
                ranges.add(List.of(tmp[0], tmp[1]));
                tmp = new int[]{arr[idx][1], arr[idx][2]};
            }
        }

        ranges.add(List.of(tmp[0], tmp[1]));
        return idx;
    }
    public boolean isRectangleCover(int[][] A) {
        int n = A.length, idx = 0, start[][] = new int[n][], end[][] = new int[n][];
        for(int[] a: A){
            start[idx] = new int[]{a[1], a[0], a[2]};
            end[idx++] = new int[]{a[3], a[0], a[2]};
        }

        Comparator<int[]> sortComparator = 
            (a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]);
        Arrays.sort(start, sortComparator);
        Arrays.sort(end, sortComparator);

        int stIdx = 0, enIdx = 0;
        List<List<Integer>> stRanges = new ArrayList<>(), enRanges = new ArrayList<>();

        stIdx = lineSweep(n, start, stIdx, stRanges);
        if(stIdx == -1 || stRanges.size() > 1) return false;

        while(stIdx < n){
            int curr_y = start[stIdx][0];
            stRanges.clear();
            stIdx = lineSweep(n, start, stIdx, stRanges);
            if(stIdx == -1) return false;
            
            if(curr_y != end[enIdx][0]) return false;
            enRanges.clear();
            enIdx = lineSweep(n, end, enIdx, enRanges);
            if(enIdx == -1) return false;

            if(!stRanges.equals(enRanges)) return false;
        }

        enRanges.clear();
        enIdx = lineSweep(n, end, enIdx, enRanges);
        if(enIdx == -1 || enRanges.size() > 1 || enIdx != n) return false;
        
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0391_PerfectRectangle_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0391_perfect_rectangle/java/Solution0391_PerfectRectangle_Approach1Test.java)
- [`Solution0391_PerfectRectangle_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0391_perfect_rectangle/java/Solution0391_PerfectRectangle_Approach2Test.java)
- [`Solution0391_PerfectRectangle_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0391_perfect_rectangle/java/Solution0391_PerfectRectangle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
