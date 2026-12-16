<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3206 — Alternating Groups I

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3206** | 🟢 Easy | Array, Sliding Window | [`Solution3206_AlternatingGroupsI_Approach1.java`](./Solution3206_AlternatingGroupsI_Approach1.java) · [`Solution3206_AlternatingGroupsI_Approach2.java`](./Solution3206_AlternatingGroupsI_Approach2.java) · [`Solution3206_AlternatingGroupsI_Approach3.java`](./Solution3206_AlternatingGroupsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/alternating-groups-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a circle of red and blue tiles. You are given an array of integers `colors`. The color of tile `i` is represented by `colors[i]`:

  * `colors[i] == 0` means that tile `i` is **red**.
  * `colors[i] == 1` means that tile `i` is **blue**.



Every 3 contiguous tiles in the circle with **alternating** colors (the middle tile has a different color from its **left** and **right** tiles) is called an **alternating** group.

Return the number of **alternating** groups.

**Note** that since `colors` represents a **circle** , the **first** and the **last** tiles are considered to be next to each other.

**Example 1:**

**Input:** colors = [1,1,1]

**Output:** 0

**Explanation:**

![](./images/lc_3206_alternating_groups_i_img1.png)

**Example 2:**

**Input:** colors = [0,1,0,0,1]

**Output:** 3

**Explanation:**

![](./images/lc_3206_alternating_groups_i_img2.png)

Alternating groups:

**![](./images/lc_3206_alternating_groups_i_img3.png)**![](./images/lc_3206_alternating_groups_i_img4.png)**![](./images/lc_3206_alternating_groups_i_img5.png)**

**Constraints:**

  * `3 <= colors.length <= 100`
  * `0 <= colors[i] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 Without Modulo: Easiest Intuition — [`Solution3206_AlternatingGroupsI_Approach1.java`](./Solution3206_AlternatingGroupsI_Approach1.java)

#### 📝 Explanation

**Intuition**

We can just go over all indexes and check if they are different from their neighbors. If they are different, we can add +1 to our final result. Instead of doing extra work with modulo, we can just start at `i=1` and stop at `i=n-2`, then check the left-most and right-most manually.

Note, that `n = colors.length`, as per convention.

The checks themselves look more complicated than they actually are. Just read them carefully and it will be apparent. Inside the loop `colors[i-1]` is the element left of our current check and `colors[i+1]` is the one to the right. These cannot go out of bounds because of how we set and check `i` in the `for i` header.

The first "outer" check, checks the right-most element (index n-1). The second "outer" check, checks the left-most element (index 0).

_Explanation source: [original post](https://leetcode.com/problems/alternating-groups-i/solutions/8562477/)_

```java
import java.util.*;

public class Solution3206_AlternatingGroupsI_Approach1 {
    public int numberOfAlternatingGroups(int[] colors) {
        // Intuition: Go over all indexes and check left and right
        int groups = 0;
        int n = colors.length;
        for(int i = 1; i < n-1; i++) {
            if(colors[i-1] != colors[i] && colors[i+1] != colors[i]) groups++;
        }
        // Check outer
        if(colors[n-1] != colors[n-2] && colors[n-1] != colors[0]) groups++;
        if(colors[0] != colors[1] && colors[0] != colors[n-1]) groups++;
        return groups;
    }
}
```

### 💡 Approach 2: Clean and easy java solution !!! — [`Solution3206_AlternatingGroupsI_Approach2.java`](./Solution3206_AlternatingGroupsI_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/alternating-groups-i/solutions/6516784/)_

```java
import java.util.*;

public class Solution3206_AlternatingGroupsI_Approach2 {
    public int numberOfAlternatingGroups(int[] colors) {
        int ans=0,i=1;
        boolean is0=(colors[0]==0);
int temp=0;
if(colors[1]==colors[colors.length-1] && colors[0]!=colors[1]) ans++;
        while(i<colors.length){
           
            if(colors[i]==1 && is0 && colors[(i+1)%colors.length]==0){
                is0=false;
                
                ans++;
                
            }
            if(colors[i]==0 && !is0 && colors[(i+1)%colors.length]==1){
                is0=true;
               
                ans++;
                
            }
        is0=(colors[i]==0);
            i++;
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Circular Sliding Window | O(n) | Java — [`Solution3206_AlternatingGroupsI_Approach3.java`](./Solution3206_AlternatingGroupsI_Approach3.java)

#### 📝 Explanation

**Intuition**

Each alternating group contains exactly 3 consecutive colors where the first and second colors are different, the second and third colors are different, and the first and third colors are the same.

Since `colors` is circular, use modulo (`%`) to handle the elements that wrap around from the end back to the beginning.

**Approach**

1. Store the length of `colors` in `n`.
2. Iterate through every possible starting position `i`.
3. Check the three consecutive positions:
   - `colors[i]` and `colors[(i + 1) % n]` must be different.
   - `colors[(i + 1) % n]` and `colors[(i + 2) % n]` must be different.
   - `colors[(i + 2) % n]` and `colors[i]` must be the same.
4. If all three conditions are satisfied, increment `count`.
5. Return `count`.

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/alternating-groups-i/solutions/8465881/)_

```java
import java.util.*;

public class Solution3206_AlternatingGroupsI_Approach3 {
    public int numberOfAlternatingGroups(int[] colors) {

        int n = colors.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (colors[i] != colors[(i + 1) % n]
                    && colors[(i + 1) % n] != colors[(i + 2) % n]
                    && colors[(i + 2) % n] == colors[i]) {
                count++;
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3206_AlternatingGroupsI_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3206_alternating_groups_i/java/Solution3206_AlternatingGroupsI_Approach1Test.java)
- [`Solution3206_AlternatingGroupsI_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3206_alternating_groups_i/java/Solution3206_AlternatingGroupsI_Approach2Test.java)
- [`Solution3206_AlternatingGroupsI_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3206_alternating_groups_i/java/Solution3206_AlternatingGroupsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
