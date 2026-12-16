<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #473 — Matchsticks to Square

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#473** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask | [`Solution0473_MatchsticksToSquare_Approach1.java`](./Solution0473_MatchsticksToSquare_Approach1.java) · [`Solution0473_MatchsticksToSquare_Approach2.java`](./Solution0473_MatchsticksToSquare_Approach2.java) · [`Solution0473_MatchsticksToSquare_Approach3.java`](./Solution0473_MatchsticksToSquare_Approach3.java) | [Open Problem](https://leetcode.com/problems/matchsticks-to-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `matchsticks` where `matchsticks[i]` is the length of the `i^th` matchstick. You want to use **all the matchsticks** to make one square. You **should not break** any stick, but you can link them up, and each matchstick must be used **exactly one time**.

Return `true` if you can make this square and `false` otherwise.

**Example 1:**

![](./images/lc_0473_matchsticks_to_square_img1.jpg)
    
    
    **Input:** matchsticks = [1,1,2,2,2]
    **Output:** true
    **Explanation:** You can form a square with length 2, one side of the square came two sticks with length 1.
    

**Example 2:**
    
    
    **Input:** matchsticks = [3,3,3,3,4]
    **Output:** false
    **Explanation:** You cannot find a way to form a square with all the matchsticks.
    

**Constraints:**

  * `1 <= matchsticks.length <= 15`
  * `1 <= matchsticks[i] <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0473_MatchsticksToSquare_Approach1.java`](./Solution0473_MatchsticksToSquare_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

_(**Edit**: The code has been slightly reworked to be a more straightforward backtracking solution.)_

At first glance, this problem seems rather straightforward: find the total length of the matchsticks in **M**, figure out how long each **side** of the square must be, then find every combination of matchsticks that can add up to **side**. If four unique sets of matchsticks each add up to **side**, then we can **return true**.

The fact that the constraint upon the only imput is so low would seem to suggest that an **O(2^N)** solution is appropriate. There are, however, a few things we can do to optimize this process. The first key realization is that we _can_, in fact, use a **greedy** approach.

Consider the case of **M = [1,1,1,2,2,2,3]**. In this case, we can easily see that the total is **12** and thus side = **3**. If we were to start iterating through **M** to find multiples of **3**, we\'d first group together the first three elements and then also find the last element, but be unable to make two more **3**s from the middle elements of **M**. This would perhaps suggest that a greedy approach will not work, because it\'s readily apparent that we need to save the **1**s to pair up with the **2**s to make three of the four sides.

But that also suggests the solution, which is that we can use a greedy approach _if_ we iterate through **M** in descending order. That way, each **2** will naturally seek out its matching **1** before we could ever attempt to match the **1**s together in a less efficient manner.

That means that we can just use a **recursive** **backtracking** helper (**btrack**) to help find the side groups in **M**. But first, we can take care of some edge cases: If the total sum of **M** is not divisble by **4**, or if any single matchstick in **M** is longer than the calculated **side**, then a solution is impossible and we should **return false**.

As for our recursive helper, it will need to iterate through the sorted **M** multiple times, attempting to build up groups that match **side**. We\'ll also keep track of how many groups we\'ve found (**done**), and whenever we find a match, start **btrack** back at the beginning with **done** incremented.

_(**Note**: When incrementing done and starting the recursive helper over, we can start at index **1** instead of index **0** because **M[0]** will_ always _be a part of the first grouping.)_

Once we\'ve finished **3** groups, we can go ahead and **return true**, because we know that the remaining pieces must add up to **side**. If at any point we reach the end of **M** without finishing the current group, however, we should **return false**.

When attempting to add a piece to the current group, we can obviously skip pieces that are larger than the remaining **space**, as well as pieces that have already been used. Normally, this would require some kind of additional array or set to keep track of the used pieces, but we can use an **in-place** approach with **M** and just replace the used values with a value larger than **side**. This will simplify the check to skip elements to just one conditional.

_(**Note**: If you don\'t want to modify the input, you_ could _use a single integer and **bit manipulation** to achieve the same result in **O(1) space**. Sorting **M** will still take **O(N) space** if you don\'t want to modify **M**, however, and in any case, we\'ll be using **O(N) space** for the recursion stack.)_

If an attempted piece turns out to be unsuccessfully and we\'re returned back up the recursion stack, we should remember to backtrack the current index (**i**) of **M** to its previous value (**num**).

 - _**Time Complexity: O(2^N)** where **N** is the length of **M** for the attempted combinations of elements in **M**_
 - _**Space Complexity: O(N)** for the recursion stack_

---

**Implementation**

Java makes it more complicated to reverse sort a primitive array, so we can just use a simple sort and then iterate through **M** backwards instead.

---

**Javascript Code**

The best result for the code below is **64ms / 39.9MB** (beats 100% / 31%).

---

**Python Code**

The best result for the code below is **40ms / 14.0MB** (beats 97% / 100%).

---

**Java Code**

The best result for the code below is **1ms / 36.1MB** (beats 99% / 94%).

---

**C++ Code**

The best result for the code below is **0ms / 9.5MB** (beats 100% / 99%).

_Explanation source: [original post](https://leetcode.com/problems/matchsticks-to-square/solutions/1275625/)_

```java
import java.util.*;

import java.util.HashMap;
import java.util.Collections;

public class Solution0473_MatchsticksToSquare_Approach1 {
    public List<Integer> nums;
    public int[] sums;
    public int possibleSquareSide;

    public Solution0473_MatchsticksToSquare_Approach1() {
        this.sums = new int[4];
    }

    // Depth First Search function.
    public boolean dfs(int index) {

        // If we have exhausted all our matchsticks, check if all sides of the square are of equal length
        if (index == this.nums.size()) {
            return sums[0] == sums[1] && sums[1] == sums[2] && sums[2] == sums[3];
        }

        // Get current matchstick.
        int element = this.nums.get(index);

        // Try adding it to each of the 4 sides (if possible)
        for(int i = 0; i < 4; i++) {
            if (this.sums[i] + element <= this.possibleSquareSide) {
                this.sums[i] += element;
                if (this.dfs(index + 1)) {
                    return true;
                }
                this.sums[i] -= element;
            }
        }

        return false;
    }

    public boolean makesquare(int[] nums) {
        // Empty matchsticks.
        if (nums == null || nums.length == 0) {
            return false;
        }

        // Find the perimeter of the square (if at all possible)
        int L = nums.length;
        int perimeter = 0;
        for(int i = 0; i < L; i++) {
            perimeter += nums[i];
        }

        this.possibleSquareSide =  perimeter / 4;
        if (this.possibleSquareSide * 4 != perimeter) {
            return false;
        }

        // Convert the array of primitive int to ArrayList (for sorting).
        this.nums = Arrays.stream(nums).boxed().collect(Collectors.toList());
        Collections.sort(this.nums, Collections.reverseOrder());
        return this.dfs(0);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0473_MatchsticksToSquare_Approach2.java`](./Solution0473_MatchsticksToSquare_Approach2.java)

```java
import java.util.*;

import java.util.HashMap;

public class Solution0473_MatchsticksToSquare_Approach2 {

    // The memoization cache to be used during recursion.
    public HashMap<Pair<Integer, Integer>, Boolean> memo;

    // Array containing our matchsticks.
    public int[] nums;

    // Possible side of our square depending on the total sum of all the matchsticks. 
    public int possibleSquareSide;

    // Default constructor to initialise our memo cache.
    public Solution0473_MatchsticksToSquare_Approach2() {
        this.memo = new HashMap<Pair<Integer, Integer>, Boolean>();
    }

    // Main DP function.
    public boolean recurse(Integer mask, Integer sidesDone) {
        int total = 0;
        int L = this.nums.length;

        // The memo key for this recursion
        Pair<Integer, Integer> memoKey = new Pair(mask, sidesDone);

        // Find out the sum of matchsticks used till now.
        for(int i = L - 1; i >= 0; i--) {
            if ((mask&(1 << i)) == 0) {
                total += this.nums[L - 1 - i];
            }
        }

        // If the sum if divisible by our square's side, then we increment our number of complete sides formed variable.
        if (total > 0 && total % this.possibleSquareSide == 0) {
            sidesDone++;
        }

        // Base case.
        if (sidesDone == 3) {
            return true;
        }


        // Return precomputed results
        if (this.memo.containsKey(memoKey)) {
            return this.memo.get(memoKey);
        }

        boolean ans = false;
        int c = total / this.possibleSquareSide;

        // Remaining vlength in the current partially formed side.
        int rem = this.possibleSquareSide * (c + 1) - total;

        // Try out all remaining options (that are valid)
        for(int i = L - 1; i >= 0; i--) {
            if (this.nums[L - 1 - i] <= rem && (mask&(1 << i)) > 0) {
                if (this.recurse(mask ^ (1 << i), sidesDone)) {
                    ans = true;
                    break;
                }
            }
        }

        // Cache the computed results.
        this.memo.put(memoKey, ans);
        return ans;
    }

    public boolean makesquare(int[] nums) {

        // Empty matchsticks.
        if (nums == null || nums.length == 0) {
            return false;
        }

        // Find the perimeter of the square (if at all possible)
        int L = nums.length;
        int perimeter = 0;
        for(int i = 0; i < L; i++) {
            perimeter += nums[i];
        }

        int possibleSquareSide =  perimeter / 4;
        if (possibleSquareSide * 4 != perimeter) {
            return false;
        }

        this.nums = nums;
        this.possibleSquareSide = possibleSquareSide;
        return this.recurse((1 << L) - 1, 0);
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0473_MatchsticksToSquare_Approach3.java`](./Solution0473_MatchsticksToSquare_Approach3.java)

```java
import java.util.*;

public class Solution0473_MatchsticksToSquare_Approach3 {
    boolean[] used;
    public boolean makesquare(int[] matchsticks) {
        used = new boolean[matchsticks.length];
        int total = 0;
        for (int n : matchsticks) {
            total += n;
        }
        //Check if total of all the sides is divisible by 4 or not
        if (total % 4 != 0) return false;
        int side = total / 4;

        return helper(matchsticks, side, 0, 0, 4);
    }

    boolean helper(int[] matchsticks, int targetSide, int currentSum, int index, int sides) {
        //if all the sides are matching the target side length then we found a solution
        if (sides == 0)
            return true;
        //Check if current side is equal to targetSide , that means we found another side
        if (currentSum == targetSide) {
            return helper(matchsticks, targetSide, 0, 0, sides - 1);
        }

        for (int i = index; i < matchsticks.length; i++) {
            //Only use matchsticks which are not used and which doesn't increase the current side more than target side
            if (!used[i] && currentSum + matchsticks[i] <= targetSide) {
                used[i] = true;
                boolean found = helper(matchsticks, targetSide, currentSum + matchsticks[i], i + 1, sides);
                if (found) {
                    return true;
                }
                used[i] = false;
            }
        }
        return false;
    }


}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0473_MatchsticksToSquare_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0473_matchsticks_to_square/java/Solution0473_MatchsticksToSquare_Approach1Test.java)
- [`Solution0473_MatchsticksToSquare_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0473_matchsticks_to_square/java/Solution0473_MatchsticksToSquare_Approach2Test.java)
- [`Solution0473_MatchsticksToSquare_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0473_matchsticks_to_square/java/Solution0473_MatchsticksToSquare_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
