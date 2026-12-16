<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #453 — Minimum Moves to Equal Array Elements

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#453** | 🟡 Medium | Array, Math | [`Solution0453_MinimumMovesToEqualArrayElements_Approach1.java`](./Solution0453_MinimumMovesToEqualArrayElements_Approach1.java) · [`Solution0453_MinimumMovesToEqualArrayElements_Approach2.java`](./Solution0453_MinimumMovesToEqualArrayElements_Approach2.java) · [`Solution0453_MinimumMovesToEqualArrayElements_Approach3.java`](./Solution0453_MinimumMovesToEqualArrayElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of size `n`.

Return the **minimum** number of moves required to make all array elements **equal**.

In one move, you must increment `n - 1` elements of the array by 1.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 3
    **Explanation:** Only three moves are needed (remember each move increments two elements):
    [1,2,3]  =>  [2,3,3]  =>  [3,4,3]  =>  [4,4,4]
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 0
    

**Constraints:**

  * `n == nums.length`
  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * The answer is guaranteed to fit in a **32-bit** integer.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Don’t Simulate, Solve min · n = sum | Closed Form | Beats 100% — [`Solution0453_MinimumMovesToEqualArrayElements_Approach1.java`](./Solution0453_MinimumMovesToEqualArrayElements_Approach1.java)

#### 📝 Explanation

**Leave out the .** Every move raises  of the  elements. To make them equal we have to close the gap between  and , and raising the  never shrinks it. So each move raises everything except the , and the  goes up by  every time.

**Equal means .** In any array , and the two are equal only when every element equals the . So we stop at the first move where .

**Track  and .** Let  and . Each move adds  to the  and  to the :

After  moves all elements same and we can solve  for :

Example 1: .

**Approach: add up the gaps**

 can reach , far beyond a 32-bit . But  is just the sum of the gaps , so the running total never exceeds the answer, which is guaranteed to fit in 32 bits. Python's integers never overflow.

**Complexity**

- Time: $$O(n)$$
- Space: $$O(1)$$

**Next Parts**

[Part II](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/solutions/8598028/all-you-need-is-the-median-proof-sort-on-a7a3/)
[Part III](https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/solutions/8599506/last-stop-max-max-n-sum-closed-form-beat-icvs/)

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/solutions/8596552/)_

```java
import java.util.*;

public class Solution0453_MinimumMovesToEqualArrayElements_Approach1 {
    public int minMoves(int[] nums) {
        int lo = Arrays.stream(nums).min().getAsInt(), moves = 0;
        for (int x : nums) moves += x - lo;
        return moves;
    }
}
```

### 💡 Approach 2: *NO AI SLOP* EZ IF THE MATH CLICKS! (BONUS : FENWICK TREE OVERKILL) — [`Solution0453_MinimumMovesToEqualArrayElements_Approach2.java`](./Solution0453_MinimumMovesToEqualArrayElements_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The intuition was to derive necessary mathematical equations first through observations which eventually (*hopefully ദ്ദി( ╥ ᴗ ╥)) lead us to the answer. Yeah thats pretty much was my thought on seeing this.
**Approach**

<!-- Describe your approach to solving the problem. -->
Lets first look at everthing we got,
1. Every element present in `nums` at the end will all turn equal to a common value `X`
`[nums[0],nums[1],nums[2],nums[3]...nums[n-1]]` => `[X, X, X, X...X]`

2. Having an array of elements to deal with and figure out 'How many steps does it takes to do this?' phew.. sounds tiring, so its better we first consider to plug in reasonable elements and its best to look onto the minimum element first.

3. We do know that array of integers can be sorted (I have a Doctorate in stating the obvious! but thankfully we do not have decimals to deal with 0.99 vs 0.999) and for our observation we can arrange our nums and denote(with respect to `mini`) as
`[mini,mini+x(1),mini+x(2),mini+x(3)...mini+x(n-1)]`
where x(y) are I-just-came-up-with constants to make me sound like a univ math prof.
We can notice that any element present in the array is just of general form `mini` + some constant.

4. Now we have almost everything needed, the observation is that the end value `X` is reached by all the values after some operations `ops` on nums and one thing is assured! **The mini will be incremented `ops` time for sure** , because we tryna find the minimum `ops` here and at no point of time we'd be like - Hey ya , you the `mini`? hold up lemme just increase all other elements and make it harder for you to catch on with `X`! **evil laughs** . You wanna sound like that ? Nah! so now we do know that
`X` = `mini` + `ops`   - > Remember this! Lets call this Mahoraga

5. Okay now another thing we know is that doing an operation on nums will add up +(n-1) everytime, so doing `ops` times will gives us +`ops`* (n-1) to the initial sum of nums therefore:-
`sum(nums) + ops * (n-1) = n * X `
okay now we summon Mahoraga (ref. point 4) on the above equation
sum(nums) + ops * (n-1) = n * (mini + ops)  [After substitution]
ops * (n-1) = n * (mini+ops)-sum(nums) [Taking LHS to RHS]
ops * (n-1) = n * mini + n * ops - sum(nums)  [Multiplying n inside (RHS)]
ops * n - ops = n * mini + n * ops - sum(nums) [Multiplying ops inside (LHS)]
(-ops) = n * mini - sum(nums) [Cancelling ops * n on both sides]
**ops = sum(nums) - n * mini** [multiplying -1 on both the sides]

and thats our answer right there!

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/solutions/8596662/)_

```java
import java.util.*;

public class Solution0453_MinimumMovesToEqualArrayElements_Approach2 {
    public int minMoves(int[] nums) {
        int sum = 0, min = Integer.MAX_VALUE;
        for (int x : nums) {
            sum += x;
            min = Math.min(min, x);
        }
        return sum - nums.length * min;
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0453_MinimumMovesToEqualArrayElements_Approach3.java`](./Solution0453_MinimumMovesToEqualArrayElements_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Find the smallest element in the array.
2. Loop through the array and calculate the difference between each element and the minimum.
3. Add all these differences to get the total number of moves.

The idea is that increasing every element except one is equivalent to decreasing that one element. So, bringing every element down to the minimum gives the fewest moves.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-equal-array-elements/solutions/8596653/)_

```java
import java.util.*;

public class Solution0453_MinimumMovesToEqualArrayElements_Approach3 {
    public int minMoves(int[] nums) {
        int mn = Integer.MAX_VALUE;
        for (int x : nums) if (x < mn) mn = x;
        long moves = 0;
        for (int x : nums) moves += x - mn;
        return (int) moves;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0453_MinimumMovesToEqualArrayElements_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0453_minimum_moves_to_equal_array_elements/java/Solution0453_MinimumMovesToEqualArrayElements_Approach1Test.java)
- [`Solution0453_MinimumMovesToEqualArrayElements_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0453_minimum_moves_to_equal_array_elements/java/Solution0453_MinimumMovesToEqualArrayElements_Approach2Test.java)
- [`Solution0453_MinimumMovesToEqualArrayElements_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0453_minimum_moves_to_equal_array_elements/java/Solution0453_MinimumMovesToEqualArrayElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
