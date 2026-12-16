<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1040 — Moving Stones Until Consecutive II

### *Sliding Window & Two Pointers · Array, Math, Sliding Window, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1040** | 🟡 Medium | Array, Math, Sliding Window, Sorting | [`Solution1040_MovingStonesUntilConsecutiveIi_Approach1.java`](./Solution1040_MovingStonesUntilConsecutiveIi_Approach1.java) · [`Solution1040_MovingStonesUntilConsecutiveIi_Approach2.java`](./Solution1040_MovingStonesUntilConsecutiveIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/moving-stones-until-consecutive-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are some stones in different positions on the X-axis. You are given an integer array `stones`, the positions of the stones.

Call a stone an **endpoint stone** if it has the smallest or largest position. In one move, you pick up an **endpoint stone** and move it to an unoccupied position so that it is no longer an **endpoint stone**.

  * In particular, if the stones are at say, `stones = [1,2,5]`, you cannot move the endpoint stone at position `5`, since moving it to any position (such as `0`, or `3`) will still keep that stone as an endpoint stone.



The game ends when you cannot make any more moves (i.e., the stones are in three consecutive positions).

Return _an integer array_`answer` _of length_`2` _where_ :

  * `answer[0]` _is the minimum number of moves you can play, and_
  * `answer[1]` _is the maximum number of moves you can play_.



**Example 1:**
    
    
    **Input:** stones = [7,4,9]
    **Output:** [1,2]
    **Explanation:** We can move 4 -> 8 for one move to finish the game.
    Or, we can move 9 -> 5, 4 -> 6 for two moves to finish the game.
    

**Example 2:**
    
    
    **Input:** stones = [6,5,4,3,10]
    **Output:** [2,3]
    **Explanation:** We can move 3 -> 8 then 10 -> 7 to finish the game.
    Or, we can move 3 -> 7, 4 -> 8, 5 -> 9 to finish the game.
    Notice we cannot move 10 -> 2 to finish the game, because that would be an illegal move.
    

**Constraints:**

  * `3 <= stones.length <= 10^4`
  * `1 <= stones[i] <= 10^9`
  * All the values of `stones` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Java Solution || Easy To Understand — [`Solution1040_MovingStonesUntilConsecutiveIi_Approach1.java`](./Solution1040_MovingStonesUntilConsecutiveIi_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/moving-stones-until-consecutive-ii/solutions/6948304/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution1040_MovingStonesUntilConsecutiveIi_Approach1 {
    public int[] numMovesStonesII(int[] stones) {
        Arrays.sort(stones);
        int n = stones.length;
        int maxMove = Math.max(stones[n - 1] - stones[1] + 1 - (n - 1),
                               stones[n - 2] - stones[0] + 1 - (n - 1));

        int minMove = n;
        int i = 0;

        for (int j = 0; j < n; ++j) {
            // Expand window [i, j]
            while (stones[j] - stones[i] + 1 > n) i++;
            int alreadyPlaced = j - i + 1;

            // Special case: one gap (like [1,2,3,4,6])
            if (alreadyPlaced == n - 1 && stones[j] - stones[i] + 1 == n - 1)
                minMove = Math.min(minMove, 2);
            else
                minMove = Math.min(minMove, n - alreadyPlaced);
        }

        return new int[]{minMove, maxMove};
    }
}
```

### 💡 Approach 2: Easy explanation JAVA code — [`Solution1040_MovingStonesUntilConsecutiveIi_Approach2.java`](./Solution1040_MovingStonesUntilConsecutiveIi_Approach2.java)

#### 📝 Explanation

Don't feel demotivated, it is literally hard question

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/moving-stones-until-consecutive-ii/solutions/7652743/)_

```java
import java.util.*;

public class Solution1040_MovingStonesUntilConsecutiveIi_Approach2 {
    public int[] numMovesStonesII(int[] stones) {
        int n = stones.length;
        Arrays.sort(stones);
        //To find max_moves:
       //move either starting endstone, or end endstone : this consumes one Move
       //after this we calculate the number of free spaces now available, and we will now go through all these 
       //spaces one by one. 
       //Number of spaces available after moving first stone : A[n-1] - A[1] + 1,
       //Number of spaces available after moving last stone : A[n-2] - A[0] + 1
       // + 1, for the initial move we made 

        // for e.g [3,4,5,6,10]
        // we have to lose one gap, so we lose smaller gap, means we always prefer slow inward move so we find spaces first to and stones one by one slowly to make all stones consecutive
        // [3,4] = 4-3=1
        // [10,6] = 10-6=4
        // here we can see for max move we should go to 4-10 range or fill the gaps between 6,10
        // [4,10] 10-4 = 6, total 6+1=7 gaps exist but 4 stones are fixed, so only remaining gaps/space is 7-4=3 gaps/moves

        int maxMoves = Math.max(stones[n-1]-stones[1]+1-(n-1), stones[n-2]-stones[0]+1-(n-1));


        //To find min_moves we'll use Sliding Window approach:
       //We will consider a sliding a window of size <=n, which has maximum number of stones init.
       //minimum_moves will be then equal to n - number of stones already in max_sliding window
       //Corner case : sliding window size : n-1 and number of stones : n-1,
       //then minimum number of moves will be atleast 2,consider cases :  {1,2,3,4,10} --> 2 move, {1,2,3,4,6} --> 1 move
       //
       //window_size = A[end] - A[start] + 1,  stone_count = start - end + 1
        int start = 0, end = 0, minMoves = n;
        while(end < n)  {
            int windowSize = stones[end]-stones[start]+1;
            int stoneCnt = end-start+1;
            if(windowSize > n) {
                start++;
                continue;
            }
            if(windowSize == n-1 && stoneCnt == n-1) {
                minMoves = Math.min(2, minMoves);
            }else{
                minMoves = Math.min(minMoves, n-stoneCnt);
            }
            end++;
            
        }
        int ans[] = {minMoves, maxMoves};
        return ans;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1040_MovingStonesUntilConsecutiveIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1040_moving_stones_until_consecutive_ii/java/Solution1040_MovingStonesUntilConsecutiveIi_Approach1Test.java)
- [`Solution1040_MovingStonesUntilConsecutiveIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1040_moving_stones_until_consecutive_ii/java/Solution1040_MovingStonesUntilConsecutiveIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
