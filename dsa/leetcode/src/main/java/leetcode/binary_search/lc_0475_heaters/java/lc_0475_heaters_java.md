<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #475 — Heaters

### *Binary Search · Array, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#475** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting | [`Solution0475_Heaters_Approach1.java`](./Solution0475_Heaters_Approach1.java) · [`Solution0475_Heaters_Approach2.java`](./Solution0475_Heaters_Approach2.java) · [`Solution0475_Heaters_Approach3.java`](./Solution0475_Heaters_Approach3.java) | [Open Problem](https://leetcode.com/problems/heaters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Winter is coming! During the contest, your first job is to design a standard heater with a fixed warm radius to warm all the houses.

Every house can be warmed, as long as the house is within the heater's warm radius range. 

Given the positions of `houses` and `heaters` on a horizontal line, return _the minimum radius standard of heaters so that those heaters could cover all houses._

**Notice** that all the `heaters` follow your radius standard, and the warm radius will be the same.

**Example 1:**
    
    
    **Input:** houses = [1,2,3], heaters = [2]
    **Output:** 1
    **Explanation:** The only heater was placed in the position 2, and if we use the radius 1 standard, then all the houses can be warmed.
    

**Example 2:**
    
    
    **Input:** houses = [1,2,3,4], heaters = [1,4]
    **Output:** 1
    **Explanation:** The two heaters were placed at positions 1 and 4. We need to use a radius 1 standard, then all the houses can be warmed.
    

**Example 3:**
    
    
    **Input:** houses = [1,5], heaters = [2]
    **Output:** 3
    

**Constraints:**

  * `1 <= houses.length, heaters.length <= 3 * 10^4`
  * `1 <= houses[i], heaters[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 89% Beats || Easy & Simple JAVA Solution — [`Solution0475_Heaters_Approach1.java`](./Solution0475_Heaters_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
O(nlogn+mlogm){for sorting} + O((n+m)⋅log(maxDistance)){for binary search and for each search n+m iteration}
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/heaters/solutions/7234780/)_

```java
import java.util.*;

public class Solution0475_Heaters_Approach1 {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int low =0;
        int high = Math.max(houses[houses.length-1],heaters[heaters.length-1]);
        int ans = high;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(isPossible(houses,heaters,mid)){
                ans = mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }

    public boolean isPossible(int house[], int heater[], int rad){
        int i=0;//house
        int j=0;//heater
        while(i<house.length && j<heater.length){
            if(house[i]>=heater[j]-rad && house[i]<=heater[j]+rad){
                i++;
            }
            else if(house[i]<heater[j]-rad){ // means radius is short
                return false;
            }
            else if(house[i]>heater[j]+rad){
                j++;
            }
        }

        if(i==house.length){
            return true;
        }
        return false;
    }
}
```

### 💡 Approach 2: 🔥🔥🔥🔥 Two-Pointer Magic: Find Minimum Heater Radius Efficiently — [`Solution0475_Heaters_Approach2.java`](./Solution0475_Heaters_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We want every house to be covered by at least one heater.
So for each house, we check which heater is closest to it.
The farthest distance among all houses will be the minimum radius needed.

Instead of checking all heaters for every house (which is slow), we move a pointer over heaters smartly to always stay near the closest heater.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Sort both houses and heaters.

- Use pointer j for heaters.

- For each house:

- Move j forward while the next heater is closer to the current house.

- This ensures heaters[j] is the closest heater for that house.

- Compute distance between house and closest heater.

- Keep track of the maximum distance among all houses.

- That maximum distance is the required minimum radius.

**Complexity**

- Time complexity: O(nlogn+mlogm)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/heaters/solutions/7612513/)_

```java
import java.util.*;

public class Solution0475_Heaters_Approach2 {
    public int findRadius(int[] houses, int[] heaters) {
        int j=0;
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int max=Integer.MIN_VALUE;
        for(int i=0;i<houses.length;i++){
            while(j<heaters.length-1 && Math.abs(houses[i]-heaters[j+1])<=Math.abs(houses[i]-heaters[j])) j++;
            max=Math.max(max,Math.abs(houses[i]-heaters[j]));
        }
        return max;
    }
}
```

### 💡 Approach 3: Sorting plus single pass solution in Java — [`Solution0475_Heaters_Approach3.java`](./Solution0475_Heaters_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
for each house, find the min diff amongst the heaters.
Answer is the largest diff.

say we found the heater for the current house i, at position j, for i + 1 house it will either j or further to right, never before j.

based on this we can go from left to right, where we start the heater position with j = 0
and keep checking while the next heater is closer or equally close.
j never moves back so all houses are covered in one pass.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
 O(n log n + m log m) for sorting, plus O(n + m) for the pass

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/heaters/solutions/8616171/)_

```java
import java.util.*;

public class Solution0475_Heaters_Approach3 {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int maxRange = 0;
        int j = 0;
        for (int o = 0; o < houses.length; o++) {
            int diff = Math.abs(houses[o] - heaters[j]);
            while (j + 1 < heaters.length && (Math.abs(heaters[j + 1] - houses[o]) <= diff)) {
                    diff = Math.abs(heaters[j + 1] - houses[o]);
                    j++;
            }
            maxRange = Math.max(maxRange, diff);
        }

        return maxRange;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0475_Heaters_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0475_heaters/java/Solution0475_Heaters_Approach1Test.java)
- [`Solution0475_Heaters_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0475_heaters/java/Solution0475_Heaters_Approach2Test.java)
- [`Solution0475_Heaters_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0475_heaters/java/Solution0475_Heaters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
