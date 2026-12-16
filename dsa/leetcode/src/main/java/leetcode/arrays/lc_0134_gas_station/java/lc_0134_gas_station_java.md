<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #134 — Gas Station

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#134** | 🟡 Medium | Array, Greedy | [`Solution0134_GasStation_Approach1.java`](./Solution0134_GasStation_Approach1.java) · [`Solution0134_GasStation_Approach2.java`](./Solution0134_GasStation_Approach2.java) | [Open Problem](https://leetcode.com/problems/gas-station/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` gas stations along a circular route, where the amount of gas at the `i^th` station is `gas[i]`.

You have a car with an unlimited gas tank and it costs `cost[i]` of gas to travel from the `i^th` station to its next `(i + 1)^th` station. You begin the journey with an empty tank at one of the gas stations.

Given two integer arrays `gas` and `cost`, return _the starting gas station's index if you can travel around the circuit once in the clockwise direction, otherwise return_ `-1`. If there exists a solution, it is **guaranteed** to be **unique**.

**Example 1:**
    
    
    **Input:** gas = [1,2,3,4,5], cost = [3,4,5,1,2]
    **Output:** 3
    **Explanation:**
    Start at station 3 (index 3) and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
    Travel to station 4. Your tank = 4 - 1 + 5 = 8
    Travel to station 0. Your tank = 8 - 2 + 1 = 7
    Travel to station 1. Your tank = 7 - 3 + 2 = 6
    Travel to station 2. Your tank = 6 - 4 + 3 = 5
    Travel to station 3. The cost is 5. Your gas is just enough to travel back to station 3.
    Therefore, return 3 as the starting index.
    

**Example 2:**
    
    
    **Input:** gas = [2,3,4], cost = [3,4,3]
    **Output:** -1
    **Explanation:**
    You can't start at station 0 or 1, as there is not enough gas to travel to the next station.
    Let's start at station 2 and fill up with 4 unit of gas. Your tank = 0 + 4 = 4
    Travel to station 0. Your tank = 4 - 3 + 2 = 3
    Travel to station 1. Your tank = 3 - 3 + 3 = 3
    You cannot travel back to station 2, as it requires 4 unit of gas but you only have 3.
    Therefore, you can't travel around the circuit once no matter where you start.
    

**Constraints:**

  * `n == gas.length == cost.length`
  * `1 <= n <= 10^5`
  * `0 <= gas[i], cost[i] <= 10^4`
  * The input is generated such that the answer is unique.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】2 solutions - O(n) time and O(1) space — [`Solution0134_GasStation_Approach1.java`](./Solution0134_GasStation_Approach1.java)

#### 📝 Explanation

**Intuition**

We need at least enough gas to cover the cost.

---

**Solution Video**

**[⭐️ Gas Station video is available from here](https://youtu.be/XLLZAbtaPOU)**

Thank you for your support!

---

**Approach**

Let's see very simple cases.

In this case,

Let's change costs.

In this case,

That's why we try to start from index `1` instead of index `0`.

Let's see `-1` case.

In this case,

Let's change `-1 case` to `true` case.
We change `3` gas to `4` gas at index `0`.

---

⭐️ Points

The key point in solving this problem is that **if the total amount of gas is greater than or eaqul to costs, then even if gas runs out midway, starting from a different location will allow a full circuit.**

Thus, by selecting a starting point where gas does not run out in the end, we can determine the answer.

---

In this case,

We can definitely travel around the circuit.

Once we know there is a solution, the problem isn’t too difficult since the solution is guaranteed to be unique.

The main logic is to move the starting point to the current index + 1 whenever the gas falls below `0`.

We will start from index `0`.

`Current gas` is `1` but to move to next index, we have to subtract `cost` from `current gas`.

We can't move to index `1` from index `0`, so we should move starting point to index `1`. Don't forget to reset `current gas` to `0`, because when we move the starting point, that is a new start.

I'll speed up.

Now we have enough gas to move to next position, so we don't update the starting point.

We reached end of array with some gas. We are sure that we can travel around the circuit with the `current gas` and `rest of gas`.

If `current gas` becomes negative within the loop, we know that starting from any index up to that point will not allow us to complete the circuit, so we reset `current gas` to `0`, update start to `i + 1`, and attempt to start again from the next index.

`i + 1` will be the answer if we reach end of array from `i + 1`, because we know that gas we have right now and the rest of gas(= `15`) is greater than or euqal to total costs(= `15`).

We go back to index `0` with `6` gas in this case. We know that total gas is equal to total costs in this case(`15` vs `15`). That means we can travel around the circuit once in the clockwise direction with `6` gas, even if we are short of gas from index `0` to index `2`. We can use `+6` gas between index `0` and index `2`.

We can travel around the circuit once in the clockwise direction.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Check if a Solution is Possible**

**Explanation:**
- First, we check if the total gas available is less than the total cost required to complete the circuit.
- `sum(gas)` calculates the total amount of gas at all stations, and `sum(cost)` calculates the total cost to travel between all stations.
- If `sum(gas) < sum(cost)`, then it’s impossible to complete the circuit, so we return `-1` immediately.

**Step 2: Initialize Variables**

**Explanation:**
- `current_gas` will track the current net gas while iterating through the stations. It is initially set to `0`.
- `start` is the index from which we assume we could potentially complete the circuit. We start with the assumption that `start` is `0`.

**Step 3: Iterate Through Each Station**

**Explanation:**
- We iterate over each station using a `for` loop. `i` is the current station index.
- By the end of this loop, we will either find the correct `start` index or confirm that completing the circuit is impossible.

**Step 4: Update Current Gas**

**Explanation:**
- For each station, we update `current_gas` by adding the difference between the gas available (`gas[i]`) and the cost to travel to the next station (`cost[i]`).
- `gas[i] - cost[i]` represents the net gain or loss in gas for traveling from the current station `i`.

**Step 5: Check if Current Gas Falls Below Zero**

**Explanation:**
- If `current_gas` becomes negative, it means starting from the current `start` index won’t allow us to complete the circuit.
- When `current_gas < 0`, we reset `current_gas` to `0` because we need to start from a new point.
- We then update `start` to `i + 1`, as the next station is the new candidate for a starting point.
- This is because any start point before this would also fail, so we can safely ignore all stations up to `i`.

---

**Step 6: Return the Starting Index**

**Explanation:**
- After completing the loop, `start` will contain the index of the gas station from which we can complete the circuit.
- Since we already checked that a solution exists (Step 1), this `start` index will be the unique solution.

---

**Bonus**

The solution above is $$O(n)$$, but we use sum fuction twice, so more precisely, that is $$O(3n)$$.

Here is real $$O(n)$$ solution. If you understand what I said above, it's not difficult to understand.

We find starting point at first. Then at last, we check total gas is greater than or equal to total costs.

In the first solution above, we check total gas vs total costs at first, then try to find starting point. It's kind of opposite order of algorithm.

---

**My previous video**

**[⭐️ Longest Substring Without Repeating Characters video is available from here](https://youtu.be/n4zCTMh03_M)**

_Explanation source: [original post](https://leetcode.com/problems/gas-station/solutions/8509784/)_

```java
import java.util.*;

public class Solution0134_GasStation_Approach1 {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0, totalCost = 0;
        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
        }

        if (totalGas < totalCost) {
            return -1;
        }

        int currentGas = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            currentGas += gas[i] - cost[i];
            if (currentGas < 0) {
                currentGas = 0;
                start = i + 1;
            }
        }

        return start;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0134_GasStation_Approach2.java`](./Solution0134_GasStation_Approach2.java)

```java
import java.util.*;

public class Solution0134_GasStation_Approach2 {

    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sGas = 0, sCost = 0, res = 0, total = 0;
        for (int i = 0; i < gas.length; i++) {
            sGas += gas[i];
            sCost += cost[i];
        }
        if (sGas < sCost) return -1;
        for (int i = 0; i < gas.length; i++) {
            total += gas[i] - cost[i];
            if (total < 0) {
                total = 0;
                res = i + 1;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0134_GasStation_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0134_gas_station/java/Solution0134_GasStation_Approach1Test.java)
- [`Solution0134_GasStation_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0134_gas_station/java/Solution0134_GasStation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
