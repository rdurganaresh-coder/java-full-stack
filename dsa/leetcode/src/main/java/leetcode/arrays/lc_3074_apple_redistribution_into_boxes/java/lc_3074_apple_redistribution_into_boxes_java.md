<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3074 — Apple Redistribution into Boxes

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3074** | 🟢 Easy | Array, Greedy, Sorting | [`Solution3074_AppleRedistributionIntoBoxes_Approach1.java`](./Solution3074_AppleRedistributionIntoBoxes_Approach1.java) · [`Solution3074_AppleRedistributionIntoBoxes_Approach2.java`](./Solution3074_AppleRedistributionIntoBoxes_Approach2.java) · [`Solution3074_AppleRedistributionIntoBoxes_Approach3.java`](./Solution3074_AppleRedistributionIntoBoxes_Approach3.java) | [Open Problem](https://leetcode.com/problems/apple-redistribution-into-boxes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `apple` of size `n` and an array `capacity` of size `m`.

There are `n` packs where the `i^th` pack contains `apple[i]` apples. There are `m` boxes as well, and the `i^th` box has a capacity of `capacity[i]` apples.

Return _the**minimum** number of boxes you need to select to redistribute these _`n` _packs of apples into boxes_.

**Note** that, apples from the same pack can be distributed into different boxes.

**Example 1:**
    
    
    **Input:** apple = [1,3,2], capacity = [4,3,1,5,2]
    **Output:** 2
    **Explanation:** We will use boxes with capacities 4 and 5.
    It is possible to distribute the apples as the total capacity is greater than or equal to the total number of apples.
    

**Example 2:**
    
    
    **Input:** apple = [5,5,5], capacity = [2,4,2,7]
    **Output:** 4
    **Explanation:** We will need to use all the boxes.
    

**Constraints:**

  * `1 <= n == apple.length <= 50`
  * `1 <= m == capacity.length <= 50`
  * `1 <= apple[i], capacity[i] <= 50`
  * The input is generated such that it's possible to redistribute packs of apples into boxes.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3074_AppleRedistributionIntoBoxes_Approach1.java`](./Solution3074_AppleRedistributionIntoBoxes_Approach1.java)

```java
import java.util.*;

public class Solution3074_AppleRedistributionIntoBoxes_Approach1 {

    public int minimumBoxes(int[] apple, int[] capacity) {
        int sum = 0;
        for (int a : apple) {
            sum += a;
        }

        Integer[] capArray = new Integer[capacity.length];
        for (int i = 0; i < capacity.length; i++) {
            capArray[i] = capacity[i];
        }

        Arrays.sort(capArray, Collections.reverseOrder());

        int need = 0;
        while (sum > 0) {
            sum -= capArray[need];
            need += 1;
        }

        return need;
    }
}
```

### 💡 Approach 2: B K's Solution (Without Sorting☠️ || 100% Beats🚀|| 2 Different Approaches🎯) — [`Solution3074_AppleRedistributionIntoBoxes_Approach2.java`](./Solution3074_AppleRedistributionIntoBoxes_Approach2.java)

#### 📝 Explanation

**Without Sorting**

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(n)**

**Sorting**

**Complexity**

- Time complexity:
**O(n logn)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/apple-redistribution-into-boxes/solutions/7434468/)_

```java
import java.util.*;

public class Solution3074_AppleRedistributionIntoBoxes_Approach2 {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int[] hash = new int[51];
        int ans = 0, sum = 0;
        for(int i = 0; i < apple.length; i++) sum += apple[i];
        for(int i = 0; i < capacity.length; i++) hash[capacity[i]]++;
        for(int i = 50; i > 0; i--) {
            while(hash[i] > 0) {
                sum -= i;
                hash[i]--;
                ans++;
                if(sum <= 0) return ans;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Simple Sorting 🦉 — [`Solution3074_AppleRedistributionIntoBoxes_Approach3.java`](./Solution3074_AppleRedistributionIntoBoxes_Approach3.java)

#### 📝 Explanation

**Sort them boxes**

Best option is to take the boxes with highest capacity:

_Explanation source: [original post](https://leetcode.com/problems/apple-redistribution-into-boxes/solutions/7434311/)_

```java
import java.util.*;

public class Solution3074_AppleRedistributionIntoBoxes_Approach3 {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int sum = 0;
        for(int a : apple){
            sum += a;
        }
        Arrays.sort(capacity);
        int right = capacity.length - 1;
        int boxes = 0;
        while(right >= 0){
            sum -= capacity[right];
            boxes++;
            if(sum <= 0){
                break;
            }
            right--;
        }
        return boxes;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3074_AppleRedistributionIntoBoxes_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3074_apple_redistribution_into_boxes/java/Solution3074_AppleRedistributionIntoBoxes_Approach1Test.java)
- [`Solution3074_AppleRedistributionIntoBoxes_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3074_apple_redistribution_into_boxes/java/Solution3074_AppleRedistributionIntoBoxes_Approach2Test.java)
- [`Solution3074_AppleRedistributionIntoBoxes_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3074_apple_redistribution_into_boxes/java/Solution3074_AppleRedistributionIntoBoxes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
