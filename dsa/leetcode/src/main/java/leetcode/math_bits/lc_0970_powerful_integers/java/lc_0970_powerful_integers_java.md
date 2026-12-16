<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #970 — Powerful Integers

### *Bit Manipulation & Math · Hash Table, Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#970** | 🟡 Medium | Hash Table, Math, Enumeration | [`Solution0970_PowerfulIntegers_Approach1.java`](./Solution0970_PowerfulIntegers_Approach1.java) · [`Solution0970_PowerfulIntegers_Approach2.java`](./Solution0970_PowerfulIntegers_Approach2.java) · [`Solution0970_PowerfulIntegers_Approach3.java`](./Solution0970_PowerfulIntegers_Approach3.java) | [Open Problem](https://leetcode.com/problems/powerful-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given three integers `x`, `y`, and `bound`, return _a list of all the**powerful integers** that have a value less than or equal to_ `bound`.

An integer is **powerful** if it can be represented as `x^i + y^j` for some integers `i >= 0` and `j >= 0`.

You may return the answer in **any order**. In your answer, each value should occur **at most once**.

**Example 1:**
    
    
    **Input:** x = 2, y = 3, bound = 10
    **Output:** [2,3,4,5,7,9,10]
    **Explanation:**
    2 = 2^0 + 3^0
    3 = 2^1 + 3^0
    4 = 2^0 + 3^1
    5 = 2^1 + 3^1
    7 = 2^2 + 3^1
    9 = 2^3 + 3^0
    10 = 2^0 + 3^2
    

**Example 2:**
    
    
    **Input:** x = 3, y = 5, bound = 15
    **Output:** [2,4,6,8,10,14]
    

**Constraints:**

  * `1 <= x, y <= 100`
  * `0 <= bound <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0970_PowerfulIntegers_Approach1.java`](./Solution0970_PowerfulIntegers_Approach1.java)

```java
import java.util.*;

public class Solution0970_PowerfulIntegers_Approach1 {
    public List<Integer> powerfulIntegers(int x, int y, int bound) {
        
        int a = x == 1 ? bound : (int) (Math.log(bound) / Math.log(x));
        int b = y == 1 ? bound : (int) (Math.log(bound) / Math.log(y));
        
        HashSet<Integer> powerfulIntegers = new HashSet<Integer>();
        
        for (int i = 0; i <= a; i++) {
            for (int j = 0; j <= b; j++) {
                
                int value = (int) Math.pow(x, i) + (int) Math.pow(y, j);
                
                if (value <= bound) {
                    powerfulIntegers.add(value);
                }
                
                // No point in considering other powers of "1".
                if (y == 1) {
                    break;
                }
            }
            
            if (x == 1) {
                break;
            }
        }
        
        return new ArrayList<Integer>(powerfulIntegers);
    }
}
```

### 💡 Approach 2: Mohan's Solution🔥|| Generating x^i + y^j Combinations Using HashSet || Edge Cases Handling — [`Solution0970_PowerfulIntegers_Approach2.java`](./Solution0970_PowerfulIntegers_Approach2.java)

#### 📝 Explanation

**Intuition**

We must find all integers of the form:
        x^i + y^j  (i ≥ 0, j ≥ 0)
that are less than or equal to the given bound.

Key observations:
- Powers grow very fast (exponential growth), so we only need a small number of powers.
- Duplicate values can occur (for different i, j), so we should store results in a Set.
- Special case: if x = 1 or y = 1, powers stop changing after the first value.

---

**Approach**

1. If bound ≤ 1, no valid sums exist → return empty list.
2. Use a HashSet to avoid duplicates.
3. Handle special case:
   - If x == 1 and y == 1 → only possible value is 1^0 + 1^0 = 2.
4. Loop over powers of x:
   - Compute x^i until it exceeds bound.
5. For each x^i, loop over powers of y:
   - Compute x^i + y^j.
   - If the sum exceeds bound, stop inner loop.
6. Add each valid value to the set.
7. Convert the set to a list and return it.

---

**Complexity**

- Time complexity: O(log(bound) * log(bound))
  Because number of powers of x and y are logarithmic relative to bound.

- Space complexity: O(k)
  Where k is the number of valid powerful integers stored in the set.

---

_Explanation source: [original post](https://leetcode.com/problems/powerful-integers/solutions/7618105/)_

```java
import java.util.*;

public class Solution0970_PowerfulIntegers_Approach2 {
    public List<Integer> powerfulIntegers(int x, int y, int bound) {
        if(bound==0||bound==1)return new ArrayList();
        Set<Integer> al=new HashSet<>();

        if(x==1&&y==1){
            al.add(2);
            return new ArrayList(al);
        }
        for(int i=0;i<bound;i++){
            double val=Math.pow(x,i);
            if(val>bound)break;
            for(int j=0;j<bound;j++){
                double tot=val+Math.pow(y,j);
                if(tot>bound)break;
                al.add((int)tot);
            }
        }
        return new ArrayList(al);
    }
}
```

### 💡 Approach 3: [Java] easy solution beats 100% — [`Solution0970_PowerfulIntegers_Approach3.java`](./Solution0970_PowerfulIntegers_Approach3.java)

#### 📝 Explanation

It's the easiest solution using loops.

**Complexity**

- Time complexity:
O(x*y)

- Space complexity:
O(x+y)

_Explanation source: [original post](https://leetcode.com/problems/powerful-integers/solutions/7021565/)_

```java
import java.util.*;

public class Solution0970_PowerfulIntegers_Approach3 {
    public List<Integer> powerfulIntegers(int x, int y, int bound) {
        List<Integer>res = new ArrayList<>();
        Set<Integer>set = new HashSet<>();
        for (int xPow=1;xPow<bound;xPow*=x){ 
            for (int yPow=1;yPow+xPow<=bound;yPow*=y){
                set.add(yPow+xPow);
                if (y==1) break;
            }
            if (x==1)break;
        }
        res.addAll(set);
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0970_PowerfulIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0970_powerful_integers/java/Solution0970_PowerfulIntegers_Approach1Test.java)
- [`Solution0970_PowerfulIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0970_powerful_integers/java/Solution0970_PowerfulIntegers_Approach2Test.java)
- [`Solution0970_PowerfulIntegers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0970_powerful_integers/java/Solution0970_PowerfulIntegers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
