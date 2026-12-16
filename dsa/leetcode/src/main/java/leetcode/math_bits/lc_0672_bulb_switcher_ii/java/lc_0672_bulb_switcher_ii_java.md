<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #672 — Bulb Switcher II

### *Bit Manipulation & Math · Math, Bit Manipulation, Depth-First Search, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#672** | 🟡 Medium | Math, Bit Manipulation, Depth-First Search, Breadth-First Search | [`Solution0672_BulbSwitcherIi_Approach1.java`](./Solution0672_BulbSwitcherIi_Approach1.java) · [`Solution0672_BulbSwitcherIi_Approach2.java`](./Solution0672_BulbSwitcherIi_Approach2.java) · [`Solution0672_BulbSwitcherIi_Approach3.java`](./Solution0672_BulbSwitcherIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/bulb-switcher-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a room with `n` bulbs labeled from `1` to `n` that all are turned on initially, and **four buttons** on the wall. Each of the four buttons has a different functionality where:

  * **Button 1:** Flips the status of all the bulbs.
  * **Button 2:** Flips the status of all the bulbs with even labels (i.e., `2, 4, ...`).
  * **Button 3:** Flips the status of all the bulbs with odd labels (i.e., `1, 3, ...`).
  * **Button 4:** Flips the status of all the bulbs with a label `j = 3k + 1` where `k = 0, 1, 2, ...` (i.e., `1, 4, 7, 10, ...`).



You must make **exactly** `presses` button presses in total. For each press, you may pick **any** of the four buttons to press.

Given the two integers `n` and `presses`, return _the number of**different possible statuses** after performing all _`presses` _button presses_.

**Example 1:**
    
    
    **Input:** n = 1, presses = 1
    **Output:** 2
    **Explanation:** Status can be:
    - [off] by pressing button 1
    - [on] by pressing button 2
    

**Example 2:**
    
    
    **Input:** n = 2, presses = 1
    **Output:** 3
    **Explanation:** Status can be:
    - [off, off] by pressing button 1
    - [on, off] by pressing button 2
    - [off, on] by pressing button 3
    

**Example 3:**
    
    
    **Input:** n = 3, presses = 1
    **Output:** 4
    **Explanation:** Status can be:
    - [off, off, off] by pressing button 1
    - [on, off, on] by pressing button 2
    - [off, on, off] by pressing button 3
    - [off, on, on] by pressing button 4
    

**Constraints:**

  * `1 <= n <= 1000`
  * `0 <= presses <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0672_BulbSwitcherIi_Approach1.java`](./Solution0672_BulbSwitcherIi_Approach1.java)

```java
import java.util.*;

public class Solution0672_BulbSwitcherIi_Approach1 {
    public int flipLights(int n, int m) {
        Set<Integer> seen = new HashSet();
        n = Math.min(n, 6);
        int shift = Math.max(0, 6-n);
        for (int cand = 0; cand < 16; ++cand) {
            int bcount = Integer.bitCount(cand);
            if (bcount % 2 == m % 2 && bcount <= m) {
                int lights = 0;
                if (((cand >> 0) & 1) > 0) lights ^= 0b111111 >> shift;
                if (((cand >> 1) & 1) > 0) lights ^= 0b010101 >> shift;
                if (((cand >> 2) & 1) > 0) lights ^= 0b101010 >> shift;
                if (((cand >> 3) & 1) > 0) lights ^= 0b100100 >> shift;
                seen.add(lights);
            }
        }
        return seen.size();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0672_BulbSwitcherIi_Approach2.java`](./Solution0672_BulbSwitcherIi_Approach2.java)

```java
import java.util.*;

public class Solution0672_BulbSwitcherIi_Approach2 {
    public int flipLights(int n, int m) {
        n = Math.min(n, 3);
        if (m == 0) return 1;
        if (m == 1) return n == 1 ? 2 : n == 2 ? 3 : 4;
        if (m == 2) return n == 1 ? 2 : n == 2 ? 4 : 7;
        return n == 1 ? 2 : n == 2 ? 4 : 8;
    }
}
```

### 💡 Approach 3: HashSet Simulation OPTIMAL Java Logic  — [`Solution0672_BulbSwitcherIi_Approach3.java`](./Solution0672_BulbSwitcherIi_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to know what are the current states, and how many different states will be formed by current operation, this is how we think while coding dynamic programming solutions, but Also notice that we can use markov property ( just need the previous state and the ones preceeding it), therefore we will use 2 sets, current and previous.
**Approach**

<!-- Describe your approach to solving the problem. -->
A MAJOR CLUE :
we dont need to track the state of more than 6 bulbs, since the operations are such that we can flip every bulb, every second bulb, or every 3rd bulb. so we start be reducing n to 6 if its more than 6. Then we simulate the operations by using a binary string to represent the states.

The first String I created is having all 1s, representing the initial state where all are swtiched on, and add it to set.
 Next we start performing k operations 1 by 1 ( in the j loop), for every j we try any of the 4 operations, simply looping over the string and flipping the states as per the possible operations.
and whatever we obtained by this operation is added to current set.
Finally we make this set as the previous.
So in the end we can get the size of set as our answer.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O( K * (2^6) )
K for each operation and 64 for set comparisons can be taken as constant, so overall this code works well.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/bulb-switcher-ii/solutions/7056945/)_

```java
import java.util.*;

public class Solution0672_BulbSwitcherIi_Approach3 {
    public int flipLights(int n, int k) {
        StringBuilder sb= new StringBuilder();
        for( int i=0;i<Math.min(6,n);i++)
        sb.append("1");

        Set<String> set= new HashSet<>();
        set.add(sb.toString());

        for ( int j=0;j<k;j++)
        {
          Set<String> temp= new HashSet<>();
          for(String s: set)
          { 
            sb= new StringBuilder(s);
            for ( int i=0;i<Math.min(6,n);i++)
            {
              if( sb.charAt(i)=='0')
              sb.setCharAt(i,'1');
              else
              sb.setCharAt(i,'0');
            }
            temp.add(sb.toString());

            sb= new StringBuilder(s);
            for ( int i=0;i<Math.min(6,n);i+=2)
            {
              if( sb.charAt(i)=='0')
              sb.setCharAt(i,'1');
              else
              sb.setCharAt(i,'0');
            }
            temp.add(sb.toString());

            sb= new StringBuilder(s);
            for ( int i=1;i<Math.min(6,n);i+=2)
            {
              if( sb.charAt(i)=='0')
              sb.setCharAt(i,'1');
              else
              sb.setCharAt(i,'0');
            }
            temp.add(sb.toString());

            sb= new StringBuilder(s);
            for ( int i=0;i<Math.min(6,n);i+=3)
            {
              if( sb.charAt(i)=='0')
              sb.setCharAt(i,'1');
              else
              sb.setCharAt(i,'0');
            }
            temp.add(sb.toString());

            set= new HashSet<>(temp);
          }
        }
        return set.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0672_BulbSwitcherIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0672_bulb_switcher_ii/java/Solution0672_BulbSwitcherIi_Approach1Test.java)
- [`Solution0672_BulbSwitcherIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0672_bulb_switcher_ii/java/Solution0672_BulbSwitcherIi_Approach2Test.java)
- [`Solution0672_BulbSwitcherIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0672_bulb_switcher_ii/java/Solution0672_BulbSwitcherIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
