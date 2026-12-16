<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3457 — Eat Pizzas!

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3457** | 🟡 Medium | Array, Greedy, Sorting | [`Solution3457_EatPizzas_Approach1.java`](./Solution3457_EatPizzas_Approach1.java) · [`Solution3457_EatPizzas_Approach2.java`](./Solution3457_EatPizzas_Approach2.java) · [`Solution3457_EatPizzas_Approach3.java`](./Solution3457_EatPizzas_Approach3.java) | [Open Problem](https://leetcode.com/problems/eat-pizzas/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `pizzas` of size `n`, where `pizzas[i]` represents the weight of the `i^th` pizza. Every day, you eat **exactly** 4 pizzas. Due to your incredible metabolism, when you eat pizzas of weights `W`, `X`, `Y`, and `Z`, where `W <= X <= Y <= Z`, you gain the weight of only 1 pizza!

  * On **odd-numbered** days **(1-indexed)** , you gain a weight of `Z`.
  * On **even-numbered** days, you gain a weight of `Y`.



Find the **maximum** total weight you can gain by eating **all** pizzas optimally.

**Note** : It is guaranteed that `n` is a multiple of 4, and each pizza can be eaten only once.

**Example 1:**

**Input:** pizzas = [1,2,3,4,5,6,7,8]

**Output:** 14

**Explanation:**

  * On day 1, you eat pizzas at indices `[1, 2, 4, 7] = [2, 3, 5, 8]`. You gain a weight of 8.
  * On day 2, you eat pizzas at indices `[0, 3, 5, 6] = [1, 4, 6, 7]`. You gain a weight of 6.



The total weight gained after eating all the pizzas is `8 + 6 = 14`.

**Example 2:**

**Input:** pizzas = [2,1,1,1,1,1,1,1]

**Output:** 3

**Explanation:**

  * On day 1, you eat pizzas at indices `[4, 5, 6, 0] = [1, 1, 1, 2]`. You gain a weight of 2.
  * On day 2, you eat pizzas at indices `[1, 2, 3, 7] = [1, 1, 1, 1]`. You gain a weight of 1.



The total weight gained after eating all the pizzas is `2 + 1 = 3.`

**Constraints:**

  * `4 <= n == pizzas.length <= 2 * 10^5`
  * `1 <= pizzas[i] <= 10^5`
  * `n` is a multiple of 4.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Sort + Greedy — [`Solution3457_EatPizzas_Approach1.java`](./Solution3457_EatPizzas_Approach1.java)

#### 📝 Explanation

**Intuition**

Sort the input `A` and takes the biggest.

**Explanation**

Sort `A`

We eat pizzas for `m = n / 4`,
then we have `z = (m + 1) / 2` odd-days,
and we have `y = m / 2` even-days.

We take `z` biggest,
and take `y` second-biggest of every two elements.

**Complexity**

Time `O(sort)`
Space `O(sort)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/eat-pizzas/solutions/6427809/)_

```java
import java.util.*;

public class Solution3457_EatPizzas_Approach1 {
    public long maxWeight(int[] A) {
            int n = A.length, m = n / 4, z = (m + 1) / 2, y = m / 2, j = 0;
            Arrays.sort(A);
            long res = 0;
            for (int i = 0; i < z; ++i) {
                res += A[n - 1 - j];
                j += 1;
            }
            for (int i = 0; i < y; ++i) {
                res += A[n - 1 - j - 1];
                j += 2;
            }
            return res;
        }
}
```

### 💡 Approach 2: [Beats 100%🔥] Easy Beginner Friendly Approach 🚀 — [`Solution3457_EatPizzas_Approach2.java`](./Solution3457_EatPizzas_Approach2.java)

#### 📝 Explanation

**Intuition**

To maximize the total weight gained, we need to strategically select pizzas such that on odd-numbered days, we get the heaviest available pizza (Z), and on even-numbered days, we get the second-heaviest available pizza (Y). Sorting the pizzas allows us to efficiently pick the optimal weights.

**Approach**

1. **Sort the pizzas** in ascending order so that the heaviest pizzas are at the end.
2. **Determine the number of days:** Since 4 pizzas are eaten per day, the total number of days is `n / 4`.
3. **Split days into odd and even:**
   - Odd-numbered days: `(days / 2) + (days % 2)` (to account for any extra odd day if `days` is odd).
   - Even-numbered days: The remaining days.
4. **Select pizzas for odd days:**
   - Pick the heaviest pizza available from the end of the sorted list.
5. **Select pizzas for even days:**
   - Pick the second-largest pizza from the remaining set.
6. **Accumulate the total weight gained** and return the final result.

**Complexity**

- **Time complexity:** $$O(n \log n)$$ – Sorting the pizzas takes the most time.
- **Space complexity:** $$O(1)$$ – Only a few extra variables are used.

_Explanation source: [original post](https://leetcode.com/problems/eat-pizzas/solutions/6427692/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3457_EatPizzas_Approach2 {
    public long maxWeight(int[] pizzas) {
        int length = pizzas.length;
        
        // Sort pizzas in ascending order to easily pick heaviest ones
        Arrays.sort(pizzas);
        
        long weight = 0;
        int days = length / 4; // Total number of days
        int oddDays = days / 2 + days % 2; // Number of odd-numbered days
        int evenDays = days - oddDays; // Remaining are even-numbered days

        // Select heaviest pizzas for odd days
        for (int i = 0; i < oddDays; i++) {
            weight += pizzas[length - i - 1];
        }

        // Select second-heaviest pizzas for even days
        for (int j = 0; j < evenDays; j++) {
            weight += pizzas[length - oddDays - 2 - j * 2];
        }

        return weight;
    }
}
```

### 💡 Approach 3: 🔥 Beats 100% 🔥 | 🌟 Proof 🌟 | ✔️ O(N * Log(N)) ✔️ | Two Pointer + Greedy | 2 Solution — [`Solution3457_EatPizzas_Approach3.java`](./Solution3457_EatPizzas_Approach3.java)

#### 📝 Explanation

---

---

**Intuition**

The problem requires us to **maximize the sum of selected elements based on a specific pattern**. To achieve this, we first `sort` the array in **descending order** to **prioritize larger values**. We then pick a certain number of elements from the `start` and a few from specific `even-indexed` positions deeper in the `array`. This selection strategy ensures that we **maximize the sum while following the given constraints**.

**Approach**

`Step 1` **Sort the Array**
- Arrange elements in **ascending order** and then `reverse` it to get **descending order**.

`Step 2` **Determine Selections**
- Compute the number of elements to be taken from the beginning `oddMeals` and from deeper positions `evenMeals`.

`Step 3` **Sum the Maximum Elements**
- Pick the first `oddMeals` elements directly.
- Pick the **next set of elements** based on an offset pattern `evenMeals`.

`Step 4` **Return the Maximum Sum**
- Compute and return the `sum` as the **final answer**.

**Complexity**

- Time complexity : $$O(n * log(n))$$
- Space complexity : $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/eat-pizzas/solutions/6427964/)_

```java
import java.util.*;

public class Solution3457_EatPizzas_Approach3 
{
    public long maxWeight(int[] arr) 
    {
        // Step 1: Sort the array in ascending order
        Arrays.sort(arr);

        // Step 2: Reverse the array to get descending order
        flipArray(arr);

        // Step 3: Compute the maximum possible sum using the given selection pattern
        return computeMaxGain(arr, (arr.length / 4 + 1) / 2);
    }

    private long computeMaxGain(int[] slices, int oddMeals) 
    {
        long totalGain = 0;
        int indexA = 0;
        
        // Step 4: Pick the first 'oddMeals' elements
        while (indexA < oddMeals) 
        {
            totalGain += slices[indexA++];
        }
        
        int evenMeals = slices.length / 4 - oddMeals, indexB = 0;

        // Step 5: Pick elements from deeper positions using a specific offset pattern
        while (indexB < evenMeals) 
        {
            totalGain += slices[oddMeals + 2 * indexB++ + 1];
        }
        
        return totalGain;
    }

    private void flipArray(int[] arr) 
    {
        // Step 6: Reverse the array (In-place reversal)
        int leftIdx = 0;
        int rightIdx = arr.length - 1;

        while (leftIdx < rightIdx) 
        {
            int tempVal = arr[leftIdx];
            arr[leftIdx] = arr[rightIdx];
            arr[rightIdx] = tempVal;
        
            leftIdx++;
            rightIdx--;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3457_EatPizzas_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3457_eat_pizzas/java/Solution3457_EatPizzas_Approach1Test.java)
- [`Solution3457_EatPizzas_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3457_eat_pizzas/java/Solution3457_EatPizzas_Approach2Test.java)
- [`Solution3457_EatPizzas_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3457_eat_pizzas/java/Solution3457_EatPizzas_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
