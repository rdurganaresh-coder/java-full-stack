<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2293 — Min Max Game

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2293** | 🟢 Easy | Array, Simulation | [`Solution2293_MinMaxGame.java`](./Solution2293_MinMaxGame.java) | [Open Problem](https://leetcode.com/problems/min-max-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` whose length is a power of `2`.

Apply the following algorithm on `nums`:

  1. Let `n` be the length of `nums`. If `n == 1`, **end** the process. Otherwise, **create** a new **0-indexed** integer array `newNums` of length `n / 2`.
  2. For every **even** index `i` where `0 <= i < n / 2`, **assign** the value of `newNums[i]` as `min(nums[2 * i], nums[2 * i + 1])`.
  3. For every **odd** index `i` where `0 <= i < n / 2`, **assign** the value of `newNums[i]` as `max(nums[2 * i], nums[2 * i + 1])`.
  4. **Replace** the array `nums` with `newNums`.
  5. **Repeat** the entire process starting from step 1.



Return _the last number that remains in_`nums` _after applying the algorithm._

**Example 1:**

![](./images/lc_2293_min_max_game_img1.png)
    
    
    **Input:** nums = [1,3,5,2,4,8,2,2]
    **Output:** 1
    **Explanation:** The following arrays are the results of applying the algorithm repeatedly.
    First: nums = [1,5,4,2]
    Second: nums = [1,4]
    Third: nums = [1]
    1 is the last remaining number, so we return 1.
    

**Example 2:**
    
    
    **Input:** nums = [3]
    **Output:** 3
    **Explanation:** 3 is already the last remaining number, so we return 3.
    

**Constraints:**

  * `1 <= nums.length <= 1024`
  * `1 <= nums[i] <= 10^9`
  * `nums.length` is a power of `2`.

---

## ☕ Java Solutions

### 💡 Approach 1: Min-Max Game Simplified! 🚀 Beats 100% | Two-Pointer + Clean Recursive Code  — [`Solution2293_MinMaxGame.java`](./Solution2293_MinMaxGame.java)

#### 📝 Explanation

**Intuition**

1. We are given an array nums whose length is always a power of 2.

2. The **Min-Max Game works** in rounds:

    - We take pairs of two numbers `(nums[i], nums[j])` from left to  right.

    - On the 1st Pair, we always take the **minimum**.

    - On the 2nd pair, we take the **maximum**.

    - On the 3rd pair, again take the minimum, and so on…

3. To decide whether to take min or max, we use the **pair's index**:

    - So for this we keep the `(index%2==0)` or `(index%2==1)` check to find out what operation (min or max) do we need to perform on the current pair.

    - If the output of this is `0` - It's an Even Pair - `Min Operation`.

    - If the output of this is `1` - It's an Odd Pair - `Max Operation`.

    And because of this, the operation on the first pair is always going to `min`, which satisfies the **Min-Max Game Rule**.

4. After processing all pairs, we store the results in a new array of half the size of the original array.

5. We repeat the same process (recursively) on the new array until only one number remains.

6. The final number is our answer.

**Approach**

1. Base Case + Recursive Call : (Handled in the return statement)

    - If the length of the array is just 1, return that number immediately.

    - And once the new array is ready, call the same function on `newNums`.
    - This keep **shrinking** the array **until only one number** is left.

2. Process Pairs :

    - Create a **new array** `newNums` of size `n/2` (because each round reduces the array size by half).

    - Use **Two-Pointer Approach**, `i` and `j` to move in steps of 2.

    - `i` points to the **first element** of the pair and `j` points to the **second element** of the pair.

3. For each pair :

    - If index of new array is **even**, perform Min Operation.

    - If index is **odd**, perform Max Operation.

    - Lastly, fill `newNums` using the **recusive call**.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/min-max-game/solutions/7023789/)_

```java
import java.util.*;

public class Solution2293_MinMaxGame {
    public int minMaxGame(int[] nums) {
        int n=nums.length;
        //Keeping Two-Pointers "i" and "j" for having consecutive pairs
        int i=0;
        int j=1;
        //NewNums array of half the original length
        int[] newNums = new int[n/2];
        int index=0;
        while(j<n){
            //Check which operation to be performed
            if(index%2==0){
                newNums[index] = Math.min(nums[i],nums[j]);
            }else{
                newNums[index] = Math.max(nums[i],nums[j]);
            }
            index++;
            i=i+2;
            j=j+2;
        }
        //Recusive call on the new reduced array.
        //Base case check : If only one element is left, return it.
        return n==1 ? nums[0] : minMaxGame(newNums);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2293_MinMaxGameTest.java`](../../../../../../test/java/leetcode/arrays/lc_2293_min_max_game/java/Solution2293_MinMaxGameTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
