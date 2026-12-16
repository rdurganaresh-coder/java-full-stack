<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1298 — Maximum Candies You Can Get from Boxes

### *Arrays, Hashing & Greedy · Array, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1298** | 🔴 Hard | Array, Breadth-First Search, Graph Theory | [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1.java`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1.java) · [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2.java`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2.java) · [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3.java`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` boxes labeled from `0` to `n - 1`. You are given four arrays: `status`, `candies`, `keys`, and `containedBoxes` where:

  * `status[i]` is `1` if the `i^th` box is open and `0` if the `i^th` box is closed,
  * `candies[i]` is the number of candies in the `i^th` box,
  * `keys[i]` is a list of the labels of the boxes you can open after opening the `i^th` box.
  * `containedBoxes[i]` is a list of the boxes you found inside the `i^th` box.



You are given an integer array `initialBoxes` that contains the labels of the boxes you initially have. You can take all the candies in **any open box** and you can use the keys in it to open new boxes and you also can use the boxes you find in it.

Return _the maximum number of candies you can get following the rules above_.

**Example 1:**
    
    
    **Input:** status = [1,0,1,0], candies = [7,5,4,100], keys = [[],[],[1],[]], containedBoxes = [[1,2],[3],[],[]], initialBoxes = [0]
    **Output:** 16
    **Explanation:** You will be initially given box 0. You will find 7 candies in it and boxes 1 and 2.
    Box 1 is closed and you do not have a key for it so you will open box 2. You will find 4 candies and a key to box 1 in box 2.
    In box 1, you will find 5 candies and box 3 but you will not find a key to box 3 so box 3 will remain closed.
    Total number of candies collected = 7 + 4 + 5 = 16 candy.
    

**Example 2:**
    
    
    **Input:** status = [1,0,0,0,0,0], candies = [1,1,1,1,1,1], keys = [[1,2,3,4,5],[],[],[],[],[]], containedBoxes = [[1,2,3,4,5],[],[],[],[],[]], initialBoxes = [0]
    **Output:** 6
    **Explanation:** You have initially box 0. Opening it you can find boxes 1,2,3,4 and 5 and their keys.
    The total number of candies will be 6.
    

**Constraints:**

  * `n == status.length == candies.length == keys.length == containedBoxes.length`
  * `1 <= n <= 1000`
  * `status[i]` is either `0` or `1`.
  * `1 <= candies[i] <= 1000`
  * `0 <= keys[i].length <= n`
  * `0 <= keys[i][j] < n`
  * All values of `keys[i]` are **unique**.
  * `0 <= containedBoxes[i].length <= n`
  * `0 <= containedBoxes[i][j] < n`
  * All values of `containedBoxes[i]` are unique.
  * Each box is contained in one box at most.
  * `0 <= initialBoxes.length <= n`
  * `0 <= initialBoxes[i] < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1.java`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1.java)

```java
import java.util.*;

public class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1 {

    public int maxCandies(
        int[] status,
        int[] candies,
        int[][] keys,
        int[][] containedBoxes,
        int[] initialBoxes
    ) {
        int n = status.length;
        boolean[] canOpen = new boolean[n];
        boolean[] hasBox = new boolean[n];
        boolean[] used = new boolean[n];

        for (int i = 0; i < n; ++i) {
            canOpen[i] = (status[i] == 1);
        }

        Queue<Integer> q = new LinkedList<>();
        int ans = 0;
        for (int box : initialBoxes) {
            hasBox[box] = true;
            if (canOpen[box]) {
                q.offer(box);
                used[box] = true;
                ans += candies[box];
            }
        }

        while (!q.isEmpty()) {
            int bigBox = q.poll();
            for (int key : keys[bigBox]) {
                canOpen[key] = true;
                if (!used[key] && hasBox[key]) {
                    q.offer(key);
                    used[key] = true;
                    ans += candies[key];
                }
            }
            for (int box : containedBoxes[bigBox]) {
                hasBox[box] = true;
                if (!used[box] && canOpen[box]) {
                    q.offer(box);
                    used[box] = true;
                    ans += candies[box];
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Using BFS |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2.java`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2.java)

#### 📝 Explanation

**🚀 Using BFS**

- Let's understand this approach in **3 Simple Steps**
**1️⃣ Step 1 → Initialization**

- `foundOpenable` **:** Is used to track whether we were able to open a box in the last traversal.
- `total candies` : Accumulates candies collected

---
**2️⃣ Step 2 → Processing Boxes Layer-wise**

- We keep looping using a while loop until there are no boxes left and we had opened atleast one box in the previous pass.
- During every iteration we reset `foundOpenable` and prepare an array `nextBoxes` to collect boxes we can't open right now or boxes we have found recently.
- The `if (vis[boxId])` is used to check whether the current box is locked or unlocked?
    - If its locked we simply push it in `nextBoxes` for later and move ahead with our traversal.
    - Else we set `foundOpenable` to true and append all the boxes inside `containedBoxes[boxId]` into `nextBoxes`.
    - Loop through each `keyId` in `keys[boxId]` and do `vis[keyId] = 1` to mark those newly discovered boxes as unlocked.
    - And add `candies[boxId]` to `totalCandies` at the end.

---
**3️⃣ Step 3 → Return Result**

- Once no more boxes can be opened we simply return the count of the candies that we've accumulated.

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/solutions/6806014/)_

```java
import java.util.*;

public class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2 {
    public int maxCandies(int[] vis, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        boolean foundOpenable = true;
        int totalCandies = 0;
        List<Integer> boxes = new ArrayList<>();
        for (int b : initialBoxes) boxes.add(b);
        while (!boxes.isEmpty() && foundOpenable) {
            foundOpenable = false;
            List<Integer> nextBoxes = new ArrayList<>();
            for (int boxId : boxes) {
                if (vis[boxId] == 1) {
                    foundOpenable = true;
                    for (int k : containedBoxes[boxId]) nextBoxes.add(k);
                    for (int keyId : keys[boxId]) vis[keyId] = 1;
                    totalCandies += candies[boxId];
                } else {
                    nextBoxes.add(boxId);
                }
            }
            boxes = nextBoxes;
        }
        return totalCandies;
    }
}
```

### 💡 Approach 3: 🔙Using Deque lets solve this One || Easy Beginner Explanation || Beats100% — [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3.java`](./Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3.java)

#### 📝 Explanation

**Video Explanation**

**Image Notes**

**Intuition & Approach**

**🚩 Step 1: Add Initial Boxes to Deque**

1. Loops through the initial boxes.
2. If the box is locked, put it at the back of the deque.
3. If it’s unlocked, put it at the front so it gets processed earlier.

**🎯 Step 2: Initialize Candy Counter**

- ans stores the total candies collected.

**🔁 Step 3: Process All Boxes in Deque**

As long as the deque isn’t empty:
Get the front box (ind).
If it’s locked, stop

**🍬 Step 4: If the Box is Unlocked, Collect Candies**

- Add the candies inside the box.
- Collect new keys and mark the boxes they unlock as stat[x] = 1.

**📦 Step 5: Add Contained Boxes to the Deque**

- Add all boxes found inside the current box to the deque
- Process unlocked boxes first (front)
- Process locked boxes later (back)

**✅ Step 6: Return Total Candies**

**Complexity**

- Time complexity: O(n)
- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/solutions/6805872/)_

```java
import java.util.*;

public class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3 {
    public int maxCandies(int[] stat, int[] choco, List<List<Integer>> keys, List<List<Integer>> containedBoxes, int[] curBoxes) {
        Deque<Integer> dq = new ArrayDeque<>();
        
        for (int i = 0; i < curBoxes.length; i++) {
            int box_ind = curBoxes[i];
            for (int key : keys.get(box_ind)) {
                stat[key] = 1;
            }
            if (stat[box_ind] == 0) dq.addLast(box_ind);
            else dq.addFirst(box_ind);
        }

        int ans = 0;
        
        while (!dq.isEmpty()) {
            int ind = dq.pollFirst();

            if (stat[ind] == 0) {
                break;
            } else if (stat[ind] == 1) {
                ans += choco[ind];
                for (int key : keys.get(ind)) {
                    stat[key] = 1;
                }
            }

            for (int new_box_ind : containedBoxes.get(ind)) {
                if (stat[new_box_ind] == 0) dq.addLast(new_box_ind);
                else dq.addFirst(new_box_ind);
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1298_maximum_candies_you_can_get_from_boxes/java/Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1Test.java)
- [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1298_maximum_candies_you_can_get_from_boxes/java/Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach2Test.java)
- [`Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1298_maximum_candies_you_can_get_from_boxes/java/Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
