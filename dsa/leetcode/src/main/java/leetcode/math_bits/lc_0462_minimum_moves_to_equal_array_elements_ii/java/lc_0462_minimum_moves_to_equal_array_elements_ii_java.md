<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #462 — Minimum Moves to Equal Array Elements II

### *Bit Manipulation & Math · Array, Math, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#462** | 🟡 Medium | Array, Math, Sorting | [`Solution0462_MinimumMovesToEqualArrayElementsIi_Approach1.java`](./Solution0462_MinimumMovesToEqualArrayElementsIi_Approach1.java) · [`Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2.java`](./Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` of size `n`, return _the minimum number of moves required to make all array elements equal_.

In one move, you can increment or decrement an element of the array by `1`.

Test cases are designed so that the answer will fit in a **32-bit** integer.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 2
    **Explanation:**
    Only two moves are needed (remember each move increments or decrements one element):
    [_1_ ,2,3]  =>  [2,2,_3_]  =>  [2,2,2]
    

**Example 2:**
    
    
    **Input:** nums = [1,10,2,9]
    **Output:** 16
    

**Constraints:**

  * `n == nums.length`
  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ All You Need Is the Median | Proof | Sort → O(n) Quickselect | Beats 100% — [`Solution0462_MinimumMovesToEqualArrayElementsIi_Approach1.java`](./Solution0462_MinimumMovesToEqualArrayElementsIi_Approach1.java)

#### 📝 Explanation

[Part I](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/solutions/8596552/dont-simulate-solve-min-n-sum-closed-for-sdow/)
[Part III](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/solutions/8599506/last-stop-max-max-n-sum-closed-form-beat-icvs/)

**Intuition**

This is the sequel to [yesterday's problem](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/solutions/8596552/dont-simulate-solve-min-n-sum-closed-for-sdow/), but now one move changes a single element by , up or down.

**Every move is one step on the number line.**
Say all values end up equal to . Moving  to  takes  moves, so the whole problem is choosing the  that minimizes
$$\sum_{i=0}^{n-1} |\text{nums}[i] - t|$$

**The answer is the median.**
Watch the cost as  moves. Shifting  one step right puts it  farther from every  and  closer to every . So the cost changes by  ( is the number of elements): it keeps dropping while fewer than half the numbers are  and stops once half are. That point is the median. Example 2, sorted :

The cost stays at  for every  from  to .

If you want formal proof: it's [here](https://math.stackexchange.com/questions/113270/the-median-minimizes-the-sum-of-absolute-deviations-the-ell-1-norm).

**So sort and take the middle.**
For even  the textbook median is the average of the two middle numbers, but every  between them costs the same (the flat  in the table), so the upper middle  works and is always an element of the array.

**Sorting does more work than we need.** It puts all  numbers in order in , but we only read one of them: the element at index . Finding the -th smallest without sorting everything is the selection problem, and quickselect solves it in  on average.

**Approach: quickselect**

**Quickselect finds the -th smallest without sorting.**
It's quicksort that only follows one side. [Wikipedia](https://en.wikipedia.org/wiki/Quickselect) has the full analysis.

**Split around a random pivot .**
 gets elements below ,  the ones above; everything else equals .

**Follow only the side that holds position .**
If , it's in . If  is past  and the copies of  (), it's in , so we subtract the skipped elements from . Otherwise  itself sits at position .
One possible run on Example 2, looking for :

**Complexity**

- Time: $$O(n)$$ expected, $$O(n^2)$$ worst case
- Space: $$O(n)$$ Python (new lists every round), $$O(1)$$ in the other languages (in-place partition)

**Why  on average.**
Each round shrinks the list by a constant fraction on average, so the total work is a geometric series:  for some .

**Worst case is .**
If every pivot is the smallest or the largest element, a round removes only the pivot, and the work becomes . A fixed pivot runs into this easily: with the first element as the pivot, any sorted array does it. That's why the pivot is random: no input can force bad pivots, so the expected time is  for every input. A guaranteed  is possible with [median of medians](https://en.wikipedia.org/wiki/Median_of_medians), see Bonus 1 and 2.

The rest is the same as the sort version: add up the distances to .

**Bonus 1: median of medians**

Thanks to [Aditya_Shankar](https://leetcode.com/u/Aditya_Shankar/) for suggesting it in the comments; below it's the same loop as above with the pivot rule. It removes the  worst case by choosing the pivot instead of rolling it.

**Pick a pivot that can't be extreme.**
Split  into groups of , sort each group and take its middle. The pivot  is the median of these medians, found by the same .

**At most  of the list survives a round.**
Half of the group medians are , and each of them has  more elements of its group below it, so about  of all elements are . The same goes for , so neither  nor  can hold more than about  of the list.

**So the work is  in every case.**
A round costs  plus a quickselect on  medians, then continues on at most  elements: . Since , the total is again a geometric series, now in every run, not just on average.

Only the pivot changes:

The guarantee has a price: every round sorts all the groups and runs a second quickselect on the medians, so in practice the random pivot is faster.

**Bonus 2: introselect**

**Pay for the guarantee only when it's needed.**
Median of medians does its extra work in every round, even when random pivots would have been fine. [Introselect](https://en.wikipedia.org/wiki/Introselect) starts with random pivots and switches to median of medians only when they make too little progress.

**Give random pivots a budget.**
Charge each round . For the median, random pivots spend  in total on average, so a budget of  leaves plenty of room. If it runs out anyway, the pivots have been unlucky, and every round after that takes the median of medians from Bonus 1.

**Still  in the worst case.**
The budget caps the random phase at , and the median-of-medians phase is  as in Bonus 1. The budget rarely runs out, so a normal run is as fast as plain quickselect.

Same loop again, the pivot line just gets an :

**Speed comparison**
Introselect < Quickselect < Median of Medians

**Bonus 3: numpy | Beats 100%**

 does the selection in C with introselect, so it's  even in the worst case. It puts the -th smallest element at index , everything smaller before it and everything larger after it, without sorting the rest.

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/solutions/8598028/)_

```java
import java.util.*;

public class Solution0462_MinimumMovesToEqualArrayElementsIi_Approach1 {
    private static final Random RNG = new Random();

    public int minMoves2(int[] nums) {
        int med = quickselect(nums, nums.length / 2), moves = 0;
        for (int x : nums) moves += Math.abs(x - med);
        return moves;
    }

    private static int quickselect(int[] a, int k) {
        int lo = 0, hi = a.length - 1;
        while (true) {
            int pivot = a[lo + RNG.nextInt(hi - lo + 1)];
            int lt = lo, i = lo, gt = hi;  // a[lo..lt) < pivot, a[lt..i) == pivot, a(gt..hi] > pivot
            while (i <= gt) {
                if (a[i] < pivot) swap(a, lt++, i++);
                else if (a[i] > pivot) swap(a, i, gt--);
                else i++;
            }
            if (k < lt) hi = lt - 1;
            else if (k > gt) lo = gt + 1;
            else return pivot;
        }
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
```

### 💡 Approach 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2.java`](./Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2.java)

#### 📝 Explanation

---

**Approach**

1. Sort the array in ascending order.
2. Pick the middle element as the median. If the length is even, either middle element works.
3. Loop through the array and calculate the absolute difference between each number and the median.
4. Add all the differences to get the minimum number of moves.

The median is the best target because it minimizes the total absolute difference.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/solutions/8598137/)_

```java
import java.util.*;

public class Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2 {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int median = nums[nums.length / 2];
        long moves = 0;
        for (int num : nums) {
            moves += Math.abs(num - median);
        }
        return (int) moves;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0462_MinimumMovesToEqualArrayElementsIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0462_minimum_moves_to_equal_array_elements_ii/java/Solution0462_MinimumMovesToEqualArrayElementsIi_Approach1Test.java)
- [`Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0462_minimum_moves_to_equal_array_elements_ii/java/Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
