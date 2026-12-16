<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2141 — Maximum Running Time of N Computers

### *Binary Search · Array, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2141** | 🔴 Hard | Array, Binary Search, Greedy, Sorting | [`Solution2141_MaximumRunningTimeOfNComputers_Approach1.java`](./Solution2141_MaximumRunningTimeOfNComputers_Approach1.java) · [`Solution2141_MaximumRunningTimeOfNComputers_Approach2.java`](./Solution2141_MaximumRunningTimeOfNComputers_Approach2.java) · [`Solution2141_MaximumRunningTimeOfNComputers_Approach3.java`](./Solution2141_MaximumRunningTimeOfNComputers_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-running-time-of-n-computers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` computers. You are given the integer `n` and a **0-indexed** integer array `batteries` where the `i^th` battery can **run** a computer for `batteries[i]` minutes. You are interested in running **all** `n` computers **simultaneously** using the given batteries.

Initially, you can insert **at most one battery** into each computer. After that and at any integer time moment, you can remove a battery from a computer and insert another battery **any number of times**. The inserted battery can be a totally new battery or a battery from another computer. You may assume that the removing and inserting processes take no time.

Note that the batteries cannot be recharged.

Return _the**maximum** number of minutes you can run all the _`n` _computers simultaneously._

**Example 1:**

![](./images/lc_2141_maximum_running_time_of_n_computers_img1.png)
    
    
    **Input:** n = 2, batteries = [3,3,3]
    **Output:** 4
    **Explanation:** 
    Initially, insert battery 0 into the first computer and battery 1 into the second computer.
    After two minutes, remove battery 1 from the second computer and insert battery 2 instead. Note that battery 1 can still run for one minute.
    At the end of the third minute, battery 0 is drained, and you need to remove it from the first computer and insert battery 1 instead.
    By the end of the fourth minute, battery 1 is also drained, and the first computer is no longer running.
    We can run the two computers simultaneously for at most 4 minutes, so we return 4.
    
    

**Example 2:**

![](./images/lc_2141_maximum_running_time_of_n_computers_img2.png)
    
    
    **Input:** n = 2, batteries = [1,1,1,1]
    **Output:** 2
    **Explanation:** 
    Initially, insert battery 0 into the first computer and battery 2 into the second computer. 
    After one minute, battery 0 and battery 2 are drained so you need to remove them and insert battery 1 into the first computer and battery 3 into the second computer. 
    After another minute, battery 1 and battery 3 are also drained so the first and second computers are no longer running.
    We can run the two computers simultaneously for at most 2 minutes, so we return 2.
    

**Constraints:**

  * `1 <= n <= batteries.length <= 10^5`
  * `1 <= batteries[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2141_MaximumRunningTimeOfNComputers_Approach1.java`](./Solution2141_MaximumRunningTimeOfNComputers_Approach1.java)

```java
import java.util.*;

public class Solution2141_MaximumRunningTimeOfNComputers_Approach1 {
    public long maxRunTime(int n, int[] batteries) {
        // Get the sum of all extra batteries.
        Arrays.sort(batteries);
        long extra = 0;
        for (int i = 0; i < batteries.length - n; i++) {
            extra += batteries[i];
        }

        // live stands for the n largest batteries we chose for n computers.

        int[] live = Arrays.copyOfRange(batteries, batteries.length - n, batteries.length);

        // We increase the total running time using 'extra' by increasing 
        // the running time of the computer with the smallest battery.
        for (int i = 0; i < n - 1; i++) {
            // If the target running time is between live[i] and live[i + 1].
            if (extra < (long)(i + 1) * (live[i + 1] - live[i])) {
                return live[i] + extra / (long)(i + 1);
            }

            // Reduce 'extra' by the total power used.
            extra -= (long)(i + 1) * (live[i + 1] - live[i]);
        }

        // If there is power left, we can increase the running time 
        // of all computers.
        return live[n - 1] + extra / n;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2141_MaximumRunningTimeOfNComputers_Approach2.java`](./Solution2141_MaximumRunningTimeOfNComputers_Approach2.java)

```java
import java.util.*;

public class Solution2141_MaximumRunningTimeOfNComputers_Approach2 {
    public long maxRunTime(int n, int[] batteries) {
        long sumPower = 0;
        for (int power : batteries)
            sumPower += power;
        long left = 1, right = sumPower / n;
        
        while (left < right){
            long target = right - (right - left) / 2;
            long extra = 0;
            
            for (int power : batteries)
                extra += Math.min(power, target);

            if (extra >= (long)(n * target))
                left = target;
            else
                right = target - 1;
        }
        return left;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution2141_MaximumRunningTimeOfNComputers_Approach3.java`](./Solution2141_MaximumRunningTimeOfNComputers_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have `n` computers and a collection of batteries, each with its own capacity in minutes. We can instantly swap batteries between computers at any time, but once a battery is drained, it's gone forever. The goal is to find the maximum number of minutes we can keep **all `n` computers running simultaneously**.

**Key Insight:** Instead of trying to simulate the complex swapping process, we use a mathematical check: for a given time `T`, we calculate the total "useful minutes" from all batteries, where each battery contributes at most `T` minutes (since it can't serve more than one computer at a time). If this total is at least `n × T`, then running all computers for `T` minutes is possible.

---

The logic is intuitive: imagine you have a bunch of power banks (batteries) and several devices (computers). You want to keep all devices charged for as long as possible. You can move power banks around, but each power bank has a fixed capacity. You quickly realize that a single powerful power bank can't save the day if the others are weak — because it can only charge one device at a time.

So the trick is: for a given target time `T`, we cap each battery's contribution at `T` minutes. Why? Because even if a battery has 1000 minutes, it can't provide more than `T` minutes of *useful* energy in a `T`-minute session — it would just sit idle after `T` minutes. Then we sum these capped contributions and check if the total can cover `n × T` minutes (the combined runtime needed by all computers).

If the check passes, we try a larger `T`; if it fails, we try a smaller one. Instead of an exponential simulation, we get **O(m log S)** complexity, where `m` is the number of batteries and `S` is the total capacity. The difference is massive, especially with large inputs.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Total capacity = 9 minutes. Naively, 9/2 = 4.5 minutes, but we need an integer.
- Check T=4: each battery gives min(3,4)=3 → total = 9. Required: 2×4=8 → 9≥8 ✅ feasible.
- Check T=5: total = 9, required = 10 → 9<10 ❌ not feasible.
- **Answer:** 4 minutes.

**What happens physically:** Start with batteries 0 and 1 in computers. After 2 minutes, swap battery 1 with battery 2. At minute 3, swap battery 0 with battery 1. By minute 4, both computers stop.

**💠 **Example 2**

**Analysis:**
- Total capacity = 4 minutes. 4/2 = 2 minutes.
- Check T=2: each battery gives min(1,2)=1 → total = 4. Required: 2×2=4 → 4≥4 ✅ feasible.
- **Answer:** 2 minutes.

**What happens:** Each computer uses two different 1-minute batteries sequentially.

**💠 **Example 3**

**Analysis:**
- Total capacity = 20 minutes. 20/3 ≈ 6.66 minutes.
- Check T=6: contributions: min(10,6)=6, min(5,6)=5, min(5,6)=5 → total=16. Required: 3×6=18 → 16<18 ❌.
- Check T=5: contributions: 5+5+5=15, required: 3×5=15 → 15≥15 ✅.
- **Answer:** 5 minutes.

**Why not 6?** The powerful 10-minute battery is capped at 6, and the two 5-minute batteries are fully used. But 6+5+5=16 < 18, so we lack 2 minutes of total energy. The system is bottlenecked by the smaller batteries.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SETTING UP BINARY SEARCH BOUNDS</span>**

**What's happening here:**
- `left` starts at 0 (minimum possible time).
- `right` is initialized to the sum of all battery capacities divided by `n`. This is the **absolute maximum** we could hope for if we could perfectly share energy.
- For example, with `n=2` and batteries `[3,3,3]`, sum=9, so `right=9/2=4`. We cannot possibly exceed 4 minutes (since 4 minutes for 2 computers requires 8 minutes total, and we have 9).

**Why this upper bound?** Because even with perfect swapping, the total energy is fixed. If we run all computers for `T` minutes, we need `n×T` total minutes of energy. So `T ≤ total_capacity / n`.

---

**<span style="color:#1E90FF">STEP 2: BINARY SEARCH LOOP</span>**

**Binary search details:**
- We use `(left + right + 1) / 2` to bias towards the right. This prevents getting stuck when `left` and `right` are consecutive integers.
- The `check` function is the heart of the solution — it tells us whether running for `mid` minutes is possible.
- Each iteration halves the search range, so we only need about `log₂(right)` checks.

**Example:** Suppose `left=0`, `right=4`.
- First `mid=(0+4+1)/2=2`. If check passes, `left=2`; else `right=1`.
- Next, if `left=2`, `right=4`, then `mid=(2+4+1)/2=3`. And so on.

---

**<span style="color:#1E90FF">STEP 3: THE CHECK FUNCTION — FEASIBILITY TEST</span>**

**Why this check works:**
- For each battery, we take `min(b, T)`. This is because a battery with capacity `b > T` can only contribute `T` minutes in a `T`-minute run (it would be idle after `T` minutes). If `b ≤ T`, we use it fully.
- We sum these contributions. If the sum is at least `n × T`, then we have enough total energy to run all `n` computers for `T` minutes.
- The **early exit** is an optimization: once `total` reaches the required amount, we can return `true` immediately.

**Example with T=4, n=2, batteries [3,3,3]:**
- First battery: `min(3,4)=3` → total=3.
- Second battery: `min(3,4)=3` → total=6.
- Third battery: `min(3,4)=3` → total=9.
- Required: `2×4=8`. Since `9≥8`, return `true`.

**Crucial nuance:** This check doesn't tell us *how* to swap batteries; it just confirms that enough total energy exists. The fact that such a swap schedule always exists when the check passes is a non-trivial but proven result.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/maximum-running-time-of-n-computers/solutions/7385517/)_

```java
import java.util.*;

public class Solution2141_MaximumRunningTimeOfNComputers_Approach3 {
    public long maxRunTime(int n, int[] batteries) {
        long left = 0;
        long right = 0;
        
        for (int b : batteries) {
            right += b;                       // → Sum all battery capacities
        }
        right /= n;                           // → Theoretical upper bound: total minutes divided by n
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2141_MaximumRunningTimeOfNComputers_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2141_maximum_running_time_of_n_computers/java/Solution2141_MaximumRunningTimeOfNComputers_Approach1Test.java)
- [`Solution2141_MaximumRunningTimeOfNComputers_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2141_maximum_running_time_of_n_computers/java/Solution2141_MaximumRunningTimeOfNComputers_Approach2Test.java)
- [`Solution2141_MaximumRunningTimeOfNComputers_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2141_maximum_running_time_of_n_computers/java/Solution2141_MaximumRunningTimeOfNComputers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
