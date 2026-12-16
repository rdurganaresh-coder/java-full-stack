<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #517 — Super Washing Machines

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#517** | 🔴 Hard | Array, Greedy | [`Solution0517_SuperWashingMachines_Approach1.java`](./Solution0517_SuperWashingMachines_Approach1.java) · [`Solution0517_SuperWashingMachines_Approach2.java`](./Solution0517_SuperWashingMachines_Approach2.java) · [`Solution0517_SuperWashingMachines_Approach3.java`](./Solution0517_SuperWashingMachines_Approach3.java) | [Open Problem](https://leetcode.com/problems/super-washing-machines/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` super washing machines on a line. Initially, each washing machine has some dresses or is empty.

For each move, you could choose any `m` (`1 <= m <= n`) washing machines, and pass one dress of each washing machine to one of its adjacent washing machines at the same time.

Given an integer array `machines` representing the number of dresses in each washing machine from left to right on the line, return _the minimum number of moves to make all the washing machines have the same number of dresses_. If it is not possible to do it, return `-1`.

**Example 1:**
    
    
    **Input:** machines = [1,0,5]
    **Output:** 3
    **Explanation:**
    1st move:    1     0 <-- 5    =>    1     1     4
    2nd move:    1 <-- 1 <-- 4    =>    2     1     3
    3rd move:    2     1 <-- 3    =>    2     2     2
    

**Example 2:**
    
    
    **Input:** machines = [0,3,0]
    **Output:** 2
    **Explanation:**
    1st move:    0 <-- 3     0    =>    1     2     0
    2nd move:    1     2 --> 0    =>    1     1     1
    

**Example 3:**
    
    
    **Input:** machines = [0,2,0]
    **Output:** -1
    **Explanation:**
    It's impossible to make all three washing machines have the same number of dresses.
    

**Constraints:**

  * `n == machines.length`
  * `1 <= n <= 10^4`
  * `0 <= machines[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy way of implementation || Optimal Solution — [`Solution0517_SuperWashingMachines_Approach1.java`](./Solution0517_SuperWashingMachines_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The problem is about balancing dresses among washing machines so that each has the same number of dresses.
The key observation is that the total number of dresses must be divisible by the number of machines — otherwise, it’s impossible to balance them.

To figure out the minimum moves, each machine may need to either **send out** or **receive** dresses from its neighbors.
The optimal number of moves depends on the maximum imbalance seen at any point while processing all machines.
This imbalance can be measured by how much each side (left and right) deviates from the expected average.

---

**⚙️ Approach**

1. **Calculate the total and average dresses:**
   - Sum all dresses in the machines.
   - If the total is not divisible by the number of machines, return `-1` since equal distribution is impossible.

2. **Compute prefix sums:**
   - `leftSums[i]`: total dresses to the left of machine `i`.
   - `rightSums[i]`: total dresses to the right of machine `i`.

3. **For each machine, determine expected dresses:**
   - Expected dresses on the left = `i * avg`
   - Expected dresses on the right = `(n - i - 1) * avg`
   - Compare these expected values with actual left/right sums.

4. **Calculate imbalance:**
   - If a machine needs to send dresses left or right, find how many.
   - The maximum total of `(left + right)` across all machines represents the minimal number of moves needed to balance the entire system.

5. **Return the maximum imbalance found.**

---

**⏱️ Complexity**

- **Time Complexity:** `O(n)` — We traverse the array a few times (to calculate sums and imbalances).
- **Space Complexity:** `O(n)` — For storing prefix sums (`leftSums` and `rightSums`).

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/super-washing-machines/solutions/7321274/)_

```java
import java.util.*;

public class Solution0517_SuperWashingMachines_Approach1 {
    public int findMinMoves(int[] machines) {
        int n = machines.length;
        int sum = 0;

        for (int num : machines) {
            sum += num;
        }

        // If equal distribution is impossible
        if (sum % n != 0) {
            return -1;
        }

        int avg = sum / n;
        int[] leftSums = new int[n];
        int[] rightSums = new int[n];

        // Calculate prefix sums
        for (int i = 1; i < n; i++) {
            leftSums[i] = leftSums[i - 1] + machines[i - 1];
        }

        for (int i = n - 2; i >= 0; i--) {
            rightSums[i] = rightSums[i + 1] + machines[i + 1];
        }

        int move = 0;

        // Calculate maximum imbalance
        for (int i = 0; i < n; i++) {
            int expLeft = i * avg;
            int expRight = (n - i - 1) * avg;

            int left = 0, right = 0;

            if (expLeft > leftSums[i]) {
                left = expLeft - leftSums[i];
            }

            if (expRight > rightSums[i]) {
                right = expRight - rightSums[i];
            }

            move = Math.max(move, left + right);
        }

        return move;
    }
}
```

### 💡 Approach 2: Java easy solution with O(N) time complexity.... — [`Solution0517_SuperWashingMachines_Approach2.java`](./Solution0517_SuperWashingMachines_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/super-washing-machines/solutions/6905595/)_

```java
import java.util.*;

public class Solution0517_SuperWashingMachines_Approach2 {
    public int findMinMoves(int[] machines) {
      int sum = 0;
      for(int i : machines){
        sum += i;
      }
      int steps = 0;
      int n = machines.length;
      int avg = sum / n;
      int need = 0;
      for(int d : machines){
        d -= avg;
        need += d;
        steps = Math.max(steps, Math.max(Math.abs(need), d));
      }
      if(sum % n != 0){
        steps = -1;
      }
      return steps;
    }
}
```

### 💡 Approach 3: Keep it Simple!!! — [`Solution0517_SuperWashingMachines_Approach3.java`](./Solution0517_SuperWashingMachines_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
80%

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/super-washing-machines/solutions/6540382/)_

```java
import java.util.*;

public class Solution0517_SuperWashingMachines_Approach3 {
    public int findMinMoves(int[] machines) {
        int c=0,sum=0,no=0,max=0;
        for(int i=0;i<machines.length;i++)
        {
            sum+=machines[i];
        }
        if(sum%machines.length!=0){return -1;}
        else
         no=sum/machines.length;
        for(int i=0;i<machines.length;i++)
        {
            // int d=no-machines[i];
            // if(d>0)
            // {
            //     c=c+d;
            // }
            c= c + machines[i]-no;
            max=Math.max(Math.max(max,Math.abs(c)),machines[i]-no);  //gbt
        }
        return max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0517_SuperWashingMachines_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0517_super_washing_machines/java/Solution0517_SuperWashingMachines_Approach1Test.java)
- [`Solution0517_SuperWashingMachines_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0517_super_washing_machines/java/Solution0517_SuperWashingMachines_Approach2Test.java)
- [`Solution0517_SuperWashingMachines_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0517_super_washing_machines/java/Solution0517_SuperWashingMachines_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
