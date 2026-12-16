<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2212 — Maximum Points in an Archery Competition

### *Backtracking · Array, Backtracking, Bit Manipulation, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2212** | 🟡 Medium | Array, Backtracking, Bit Manipulation, Enumeration | [`Solution2212_MaximumPointsInAnArcheryCompetition.java`](./Solution2212_MaximumPointsInAnArcheryCompetition.java) | [Open Problem](https://leetcode.com/problems/maximum-points-in-an-archery-competition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob are opponents in an archery competition. The competition has set the following rules:

  1. Alice first shoots `numArrows` arrows and then Bob shoots `numArrows` arrows.
  2. The points are then calculated as follows: 
     1. The target has integer scoring sections ranging from `0` to `11` **inclusive**.
     2. For **each** section of the target with score `k` (in between `0` to `11`), say Alice and Bob have shot `a_k` and `b_k` arrows on that section respectively. If `a_k >= b_k`, then Alice takes `k` points. If `a_k < b_k`, then Bob takes `k` points.
     3. However, if `a_k == b_k == 0`, then **nobody** takes `k` points.


  * For example, if Alice and Bob both shot `2` arrows on the section with score `11`, then Alice takes `11` points. On the other hand, if Alice shot `0` arrows on the section with score `11` and Bob shot `2` arrows on that same section, then Bob takes `11` points.




You are given the integer `numArrows` and an integer array `aliceArrows` of size `12`, which represents the number of arrows Alice shot on each scoring section from `0` to `11`. Now, Bob wants to **maximize** the total number of points he can obtain.

Return _the array_`bobArrows` _which represents the number of arrows Bob shot on**each** scoring section from _`0` _to_`11`. The sum of the values in `bobArrows` should equal `numArrows`.

If there are multiple ways for Bob to earn the maximum total points, return **any** one of them.

**Example 1:**

![](./images/lc_2212_maximum_points_in_an_archery_competition_img1.jpg)
    
    
    **Input:** numArrows = 9, aliceArrows = [1,1,0,1,0,0,2,1,0,1,2,0]
    **Output:** [0,0,0,0,1,1,0,0,1,2,3,1]
    **Explanation:** The table above shows how the competition is scored. 
    Bob earns a total point of 4 + 5 + 8 + 9 + 10 + 11 = 47.
    It can be shown that Bob cannot obtain a score higher than 47 points.
    

**Example 2:**

![](./images/lc_2212_maximum_points_in_an_archery_competition_img2.jpg)
    
    
    **Input:** numArrows = 3, aliceArrows = [0,0,1,0,0,0,0,0,0,0,0,2]
    **Output:** [0,0,0,0,0,0,0,0,1,1,1,0]
    **Explanation:** The table above shows how the competition is scored.
    Bob earns a total point of 8 + 9 + 10 = 27.
    It can be shown that Bob cannot obtain a score higher than 27 points.
    

**Constraints:**

  * `1 <= numArrows <= 10^5`
  * `aliceArrows.length == bobArrows.length == 12`
  * `0 <= aliceArrows[i], bobArrows[i] <= numArrows`
  * `sum(aliceArrows[i]) == numArrows`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2212_MaximumPointsInAnArcheryCompetition.java`](./Solution2212_MaximumPointsInAnArcheryCompetition.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Your goal is to get the maximum points.
So, at each point, you have 2 choices
1. Fire more arrow than Alice. 1 arrow more than Alice\'s arrows is enough.  OR
2. Don\'t use any arrow on this point so, we can later utilize it for better points.

**While this problem can have multiple solutions, the maximum points Bob can get is always unique.**

e.g.
You have 2 arrows.
Alice fired 1 arrow on point 1 and 1 arrow on point 11.  Total point: 12.
Now, you can fire 2 arrows on point 11 to gain 11 points and win the game because it will make Alice\'s point to 1 and Bob\'s point to 11. But **remember Your goal is not to reduce Alice\'s point but to maximize your points.**

So, instead of using your 2 arrows on point 11, you should have used it for point 10 and 9, total points = 19.

**Solution:**
Let\'s start with the max point = 11, and apply the above two conditions. Move to the next point with the remaining arrow and use the same process untill either you reached to the end or you don\'t have any more arrows left.  If you have reached to the end and still have arrows left, they are useless because you couldn\'t gain more points. You can add those arrows to any point. I\'m adding them to 0 point.

\t   class Solution {
\t\t\tint bobPoint = 0;
\t\t\tint[] maxbob = new int[12];
\t\t\tpublic int[] maximumBobPoints(int numArrows, int[] aliceArrows) {
\t\t\t\tint[] bob = new int[12];
\t\t\t\tcalculate(aliceArrows, bob, 11, numArrows, 0);  //Start with max point that is 11
\t\t\t\treturn maxbob;
\t\t\t}
\t\t\tpublic void calculate(int[] alice, int[] bob, int index, int remainArr, int point) {
\t\t\t\tif(index < 0 || remainArr <= 0) {
\t\t\t\t\tif(remainArr > 0)
\t\t\t\t\t\tbob[0] += remainArr;
\t\t\t\t\tif(point > bobPoint) { // Update the max points and result output
\t\t\t\t\t\tbobPoint = point;
\t\t\t\t\t\tmaxbob = bob.clone();
\t\t\t\t\t}
\t\t\t\t\treturn;
\t\t\t\t}
\t\t\t\t//part 1: assign 1 more arrow than alice
\t\t\t\tif(remainArr >= alice[index]+1) {
\t\t\t\t\tbob[index] = alice[index] + 1;
\t\t\t\t\tcalculate(alice, bob, index-1, remainArr-(alice[index]+1), point + index);
\t\t\t\t\tbob[index] = 0;
\t\t\t\t}
\t\t\t\t//part 2: assign no arrow and move to next point
\t\t\t\tcalculate(alice, bob, index-1, remainArr, point);
\t\t\t\tbob[index] = 0;
\t\t\t}
\t\t}

Since we have 12 states and at each state we make 2 decisions. So, total Time complexity will be **O(2^12)**.

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-in-an-archery-competition/solutions/1865823/)_

```java
import java.util.*;

public class Solution2212_MaximumPointsInAnArcheryCompetition {
    public int[] maximumBobPoints(int numArrows, int[] aliceArrows) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2212_MaximumPointsInAnArcheryCompetitionTest.java`](../../../../../../test/java/leetcode/backtracking/lc_2212_maximum_points_in_an_archery_competition/java/Solution2212_MaximumPointsInAnArcheryCompetitionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
