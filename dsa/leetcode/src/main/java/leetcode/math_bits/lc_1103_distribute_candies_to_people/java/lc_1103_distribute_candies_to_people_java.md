<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1103 — Distribute Candies to People

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1103** | 🟢 Easy | Math, Simulation | [`Solution1103_DistributeCandiesToPeople.java`](./Solution1103_DistributeCandiesToPeople.java) | [Open Problem](https://leetcode.com/problems/distribute-candies-to-people/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We distribute some number of `candies`, to a row of **`n = num_people`** people in the following way:

We then give 1 candy to the first person, 2 candies to the second person, and so on until we give `n` candies to the last person.

Then, we go back to the start of the row, giving `n + 1` candies to the first person, `n + 2` candies to the second person, and so on until we give `2 * n` candies to the last person.

This process repeats (with us giving one more candy each time, and moving to the start of the row after we reach the end) until we run out of candies. The last person will receive all of our remaining candies (not necessarily one more than the previous gift).

Return an array (of length `num_people` and sum `candies`) that represents the final distribution of candies.

**Example 1:**
    
    
    **Input:** candies = 7, num_people = 4
    **Output:** [1,2,3,1]
    **Explanation:**
    On the first turn, ans[0] += 1, and the array is [1,0,0,0].
    On the second turn, ans[1] += 2, and the array is [1,2,0,0].
    On the third turn, ans[2] += 3, and the array is [1,2,3,0].
    On the fourth turn, ans[3] += 1 (because there is only one candy left), and the final array is [1,2,3,1].
    

**Example 2:**
    
    
    **Input:** candies = 10, num_people = 3
    **Output:** [5,2,3]
    **Explanation:**
    On the first turn, ans[0] += 1, and the array is [1,0,0].
    On the second turn, ans[1] += 2, and the array is [1,2,0].
    On the third turn, ans[2] += 3, and the array is [1,2,3].
    On the fourth turn, ans[0] += 4, and the final array is [5,2,3].
    

**Constraints:**

  * 1 <= candies <= 10^9
  * 1 <= num_people <= 1000

---

## ☕ Java Solutions

### 💡 Approach 1: Optimized Solution✅| JAVA//C++/Python/JS | Easy and Beginner's Friendly  — [`Solution1103_DistributeCandiesToPeople.java`](./Solution1103_DistributeCandiesToPeople.java)

#### 📝 Explanation

**🧠 Intuition**

We distribute candies in an increasing order (1, 2, 3, ...).
Each person gets candies in a cyclic manner.
Instead of tracking total sum separately, we can directly reduce the remaining candies after each distribution.
If the remaining candies are less than the required amount, we give whatever is left.

---

**⚙️ Approach**

1. Initialize an array `res` of size `num_people` to store candies for each person.
2. Use a variable `give` starting from 1 (number of candies to give).
3. Use index `i` to track the current person:
   - Use `i % num_people` to distribute in a circular manner.
4. In each step:
   - Add `min(give, candies)` to the current person.
   - Subtract `give` from `candies`.
   - Increment `give` and move to next person.
5. Continue until `candies` becomes 0.

✅ Ensures fair cyclic distribution
✅ Handles last partial distribution automatically

---

**⏱️ Complexity**

- Time complexity: $$O(√candies)$$
  - Number of steps grows until sum of sequence (1 + 2 + ... + k) ≥ candies

- Space complexity: $$O(n) $$
  - Result array of size `num_people`

_Explanation source: [original post](https://leetcode.com/problems/distribute-candies-to-people/solutions/7744024/)_

```java
import java.util.*;

public class Solution1103_DistributeCandiesToPeople {
    public int[] distributeCandies(int candies, int num_people) {
        int n = num_people;
        int x = 1, sum = 0, i = 0;
        int[] res = new int[n];

        while(sum < candies){
            if(i == n){
                i = 0;
            }
            if(x <= candies-sum){
                res[i] = res[i] + x;
                sum = sum + x;
                i++;
                x++;
            }
            else{
                res[i] = res[i] + candies - sum;
                sum = sum + candies - sum;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1103_DistributeCandiesToPeopleTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1103_distribute_candies_to_people/java/Solution1103_DistributeCandiesToPeopleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
