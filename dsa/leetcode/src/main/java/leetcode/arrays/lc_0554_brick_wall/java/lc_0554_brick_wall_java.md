<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #554 — Brick Wall

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#554** | 🟡 Medium | Array, Hash Table | [`Solution0554_BrickWall.java`](./Solution0554_BrickWall.java) | [Open Problem](https://leetcode.com/problems/brick-wall/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a rectangular brick wall in front of you with `n` rows of bricks. The `i^th` row has some number of bricks each of the same height (i.e., one unit) but they can be of different widths. The total width of each row is the same.

Draw a vertical line from the top to the bottom and cross the least bricks. If your line goes through the edge of a brick, then the brick is not considered as crossed. You cannot draw a line just along one of the two vertical edges of the wall, in which case the line will obviously cross no bricks.

Given the 2D array `wall` that contains the information about the wall, return _the minimum number of crossed bricks after drawing such a vertical line_.

**Example 1:**

![](./images/lc_0554_brick_wall_img1.png)
    
    
    **Input:** wall = [[1,2,2,1],[3,1,2],[1,3,2],[2,4],[3,1,2],[1,3,1,1]]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** wall = [[1],[1],[1]]
    **Output:** 3
    

**Constraints:**

  * `n == wall.length`
  * `1 <= n <= 10^4`
  * `1 <= wall[i].length <= 10^4`
  * `1 <= sum(wall[i].length) <= 2 * 10^4`
  * `sum(wall[i])` is the same for each row `i`.
  * `1 <= wall[i][j] <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0554_BrickWall.java`](./Solution0554_BrickWall.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

***Intuition:-***
The above wall is represented in a 2D Array where each element is the **size** of the respective brick :
[[1,2,2,1],
[3,1,2],
[1,3,2],
[2,4],
[3,1,2],
[1,3,1,1]]

Note : Size of each brick is at least 1 unit.

So to mininize the number of bricks crossed by line, we want the line to pass through as many edges as possible.
For this approach the edge postion will be defined with respect to the leftmost edge.

In the above picture, the leftmost edge is conscidered to be at *0th* postion. Hence the optimal line crosses from the edge "**4**".

But how do we figure out that the line which passes from the edge 4 is optimal ?
We can do that by storing each brick\'s edge & looking out for common edges through which the line can pass.

Any edge position can be calculated by the sum of the lenghts of bricks observed till that edge.
Like in the above diagram :
Edge Position = Length of 1st Brick + Length of 2nd Brick
=> Edge Position = 1 + 2
=> Edge Position = 3

NOTE: ***You cannot draw a line just along one of the two vertical edges of the wall, in which case the line will obviously cross no bricks.***
Because of this note we won\'t consider the ***edge 0*** & ***edge 6*** to solve the question.

One interesting observation is that for calculating next edge position, we don\'t have to start adding the lengths from the very first brick of the row. Instead, we can add the "Sum of lengths of bricks obervered till the previous edge" + current brick\'s length.
So,
Next Edge Position = (Sum of lengths of bricks observered till the previous edge) + Current Brick\'s Length.
=> **Next Edge Position = Previous Edge Position + Current Brick\'s Length**

Using the same logic, we can calculate every edge\'s position in the wall

**The edge which happens to be in multiple rows will contribute to the optimal solution as the line passing through that common edge will result in minimun crossing/cutting of bricks.**
Hence we wanna find the edge that has higest frequency in the wall.

Now comes an important question, which data structure should we use and why?
**Suggestion :**
*How about using a data-structure that stores the 2-dimentional grid information via which we can access any position\'s info (whether its a brick or an edge) in a constant time?*
**Analysis of Suggestion :**
*The problem of using a 2D grid is that we will be storing the edge\'s positions as well as the brick\'s positions. So we are wasting space in storing all the brick\'s coordinates.*
**Optimizing the Suggestion :**
*So if we look into our requirement, we are only concerned with the pair of "position of the edge" & "its frequency in the wall". We don\'t care about the brick\'s position. HashMap seems like a perfect data structure to store the pair*

Hence we will store every calculated edge in a HashMap.
Structure of the HashMap :
**Key of HashMap = Edge Position**
**Value of HashMap = Frequency of Edge in the Entire Wall**

From the hashmap we can clearly see that **edge 4** is the edge having maximum frequency.

Now we are sure that the line passing from edge 4 will result in minimum crossing of bricks.
But we need to return the number of crossing the line makes.
In the above diagram,
*Red Box = Line passing through an edge*
*Blue Box = Line crossing through a brick*

Hence a fomulae can be derived:
Number of Blue Boxes+ Number of Red Boxes = Number of Rows in Wall
=> Number of Blue Boxes + (Frequency of Most Occuring Edge) = Number of Rows in Wall
=> (Number of Bricks Crossed by Line) + (Frequency of Most Occuring Edge) = Number of Rows in Wall
=> (Number of Bricks Crossed by Line) = Number of Rows in Wall - (Frequency of Most Occuring Edge)

***Number of Bricks Crossed by Line* = *Number of Rows in Wall* - *Frequency of Most Occuring Edge***

Hence
Number of Bricks Crossed by Line = Number of Rows in Wall - Frequency of Most Occuring Edge
=> Number of Bricks Crossed by Line = 6 - 4
=> Number of Bricks Crossed by Line = **2** (We return this answer)

Code in **C++/Java/Python** with comments:

**Time Complexity : O(N * M)**,
*where N = hieght of the wall OR number of rows in wall
where M = approx width of each row OR approx number of bricks in each row
where N * M = Total number of bricks in the wall*
[Since we iterated through each brick once to calucluate the edge postion hence the time complexity would be equal to the total number of bricks.]

**Space Complexity :  O(M)**,
*where M = Total number of possible edges in a row*
[Since each edge corresponds to a key-value entry in the map, the size of hashmap will be proportional to the total number of possible edges in the brick wall. And because we are using a HashMap to store the number frequency of each edge postion, the space complexity would be equal to the maximum number of edges possible in the wall.
Note that the number of bricks in each row doesn\'t relate to the space complexity, the number of possible edges does.]

**Edge Case 1 : wall = [ [1], [1], [1] ]**
**Expected Output : 3**

Since we can\'t cross the walls via *purple* lines (i.e. We can\'t cross via the leftmost & the rightmost edge).
The only option left is to cross via the *blue* line (i.e. Cross the wall by cutting through each brick).
Hence the number of bricks crossed is 3. (Encircled by Red Box)
In our code the second "for" loop won\'t run, due to which the maximum frequency remains zero.
Hence we
return "wall.size() - max_frequency"
=> return "wall.size() - 0"
=> return "3 - 0"
That is "3" is returned as the answer.

**Edge Case 2 : wall = [ [1,1,1,1], [1,1,1,1], [1,1,1,1], [1,1,1,1] ]**
**Expected Output : 0**

Just like the previous edge case, we can\'t cross the walls via *red* lines (i.e. We can\'t cross via the leftmost & the rightmost edge).
In this case, we do find some edges (Enrciled in yellow/purple/brown boxes), hence we don\'t need to cut through the bricks like we did in the previous edge case. Note that the occurence of each edge is equal to the number of rows. (Its visible in the hashmap)
But since there are multiple maximum frequency present in the hashmap (Three 4s), hence we can select any one of the edges.
Which gives us 3 possible lines to draw (blue lines in the diagram)
So "edge frequency = number of rows" means that there exists an edge that is aligned in each row from top to bottom such that the line can pass without cutting any brick. Hence the number of bricks cutted is 0. (Clearly visible in the diagram)
In our code, the maximum frequency will be setted to "4" (Which is retrived via hashmap)
Hence we
return "wall.size() - max_frequency"
=> return "wall.size() - 4"
=> return "4 - 4"
That is "0" is returned as the answer.

****************************************** THE END ******************************************

**Doubt (by @astroash):**
I think that the space complexity will be O(mn) and not O(m). You mentioned "the space complexity would be equal to the maximum number of edges possible in the wall". In the worst case (staggered arrangement of bricks), this value will be equal to the total number of bricks in the wall which is mn. You assumed that this value will be equal to the maximum number of bricks in a single row, but all the bricks might account for a new edge distance too.

**Clarification of space complexity analysis confusion:**
\tI understand your confusion. Let me elaborate on the same. The worst-case scenario (staggered arrangement of bricks) is covered in **Edge Case 2**.

**1st Doubt:** "*You assumed that this value will be equal to the maximum number of bricks in a single row*"
**My Response:** As per your understanding, I\'m assuming that space complexity will be equal to the maximum number of bricks in a SINGLE row. That is incorrect, I\'m looking for DIFFERENT TYPES of edges in the ENTIRE wall. So doesn\'t matter which row I look into.

**2nd Doubt:** "*but all the bricks might account for a new edge distance too.*"
**My Response:** Does it really account for a new edge distance? And only because the bricks are in a different row?

Imagine every row in the wall has an edge distance of 1 unit only. And total rows are 3.
\t\t1) So the hashmap <edge, frequency> will have an entry as <(1,3)>. Meaning the ENTIRE wall has only an edge distance of 1 and that occurred 3 times. Now Add a 4th row, with an edge distance of 1 in it.
\t\t2) Hashmap <edge, frequency> will now look something like <(1,4)>. Meaning the ENTIRE wall has only an edge distance of 1 and that occurred 4 times. Now Add a 5th row, with an edge distance of 2 in it.
\t\t3) Hashmap <edge, frequency> will now look something like <(1,4), (2,1)>. Meaning the ENTIRE wall has an edge distance of 1 that occurred 4 times & an edge distance of 2 that occurred 1 time.

So what increased the size of the hashmap? Adding the 4th row or the 5th row?
5th row, right? It was because the 5th row came along with a NEW edge distance that resulted in a new key-value pair in the hashmap.

Now coming back to your question, "won\'t the same edge in a different row account for a new edge distance?"
Look at what happened when you added the 4th row in the example, the hashmap went from <(1,3)> to <(1,4)>. The edge in the new row was the same as that in all the other rows. Because of which the value of an EXISTING pair in the hashmap changed from 3 to 4 and no new pair was added to the hashmap.

So m * n will result in counting the same edge multiple times and that is not the actual size of the hashmap. The size of the hashmap is determined by the number of different key-value pairs in it. The MAGNITUDE of the value has NOTHING to do with the space complexity. I hope this answers your question.

_Explanation source: [original post](https://leetcode.com/problems/brick-wall/solutions/888577/)_

```java
import java.util.*;

public class Solution0554_BrickWall {
    public int leastBricks(List<List<Integer>> wall) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxGaps = 0;

        for(List<Integer> row : wall) {
            int pos = 0;
            for(int i=0; i<row.size()-1; i++) {
                pos += row.get(i);
                map.put(pos, map.getOrDefault(pos, 0)+1);
                maxGaps = Math.max(maxGaps, map.get(pos));
            }
        }

        return wall.size() - maxGaps;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0554_BrickWallTest.java`](../../../../../../test/java/leetcode/arrays/lc_0554_brick_wall/java/Solution0554_BrickWallTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
