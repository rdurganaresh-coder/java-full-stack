<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1855 — Maximum Distance Between a Pair of Values

### *Binary Search · Array, Two Pointers, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1855** | 🟡 Medium | Array, Two Pointers, Binary Search | [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1.java`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1.java) · [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2.java`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2.java) · [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3.java`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **non-increasing 0-indexed** integer arrays `nums1`​​​​​​ and `nums2`​​​​​​.

A pair of indices `(i, j)`, where `0 <= i < nums1.length` and `0 <= j < nums2.length`, is **valid** if both `i <= j` and `nums1[i] <= nums2[j]`. The **distance** of the pair is `j - i`​​​​.

Return _the**maximum distance** of any **valid** pair _`(i, j)`_. If there are no valid pairs, return_`0`.

An array `arr` is **non-increasing** if `arr[i-1] >= arr[i]` for every `1 <= i < arr.length`.

**Example 1:**
    
    
    **Input:** nums1 = [55,30,5,4,2], nums2 = [100,20,10,10,5]
    **Output:** 2
    **Explanation:** The valid pairs are (0,0), (2,2), (2,3), (2,4), (3,3), (3,4), and (4,4).
    The maximum distance is 2 with pair (2,4).
    

**Example 2:**
    
    
    **Input:** nums1 = [2,2,2], nums2 = [10,10,1]
    **Output:** 1
    **Explanation:** The valid pairs are (0,0), (0,1), and (1,1).
    The maximum distance is 1 with pair (0,1).
    

**Example 3:**
    
    
    **Input:** nums1 = [30,29,19,5], nums2 = [25,25,25,25,25]
    **Output:** 2
    **Explanation:** The valid pairs are (2,2), (2,3), (2,4), (3,3), and (3,4).
    The maximum distance is 2 with pair (2,4).
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `1 <= nums1[i], nums2[j] <= 10^5`
  * Both `nums1` and `nums2` are **non-increasing**.

---

## ☕ Java Solutions

### 💡 Approach 1: “Smart Traversal: Max Distance Without Resetting Pointer ⚡” — [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1.java`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

Is problem ka main goal hai maximum distance (j - i) find karna such that:
- 👉 i <= j
- 👉 nums1[i] <= nums2[j]

Dono arrays non-increasing order mein sorted hain, toh brute force karna waste hoga 😅

Toh idea yeh hai:

- Ek pointer i nums1 pe chalega
- Ek pointer j nums2 pe chalega
- Aur hum try karenge ki j ko jitna right le ja sakein without breaking condition

Matlab simple language mein:
- 👉 “Har i ke liye best possible j dhundho jo maximum distance de”

**🚀 Approach**

- Start with i = 0 and j = 0
- Loop through nums1
- Har i ke liye:
    - Ensure j >= i (kyunki valid pair ke liye yeh condition zaroori hai)

    - Phir j ko aage badhao jab tak:

    - Jab condition break ho jaye, tab previous index (j - 1) last valid hoga
    - Distance nikalo: j - i - 1
    - Maximum distance update karo

💡 Smart Optimization:
j ko reset nahi karte har baar → overall linear traversal ho jata hai

**Complexity**

***- Time complexity:***

    👉 O(n + m)

    - i ek baar traverse karta hai
    - j bhi ek baar hi aage badhta hai (never moves back)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    👉 O(1)

    Sirf variables use ho rahe hain, koi extra space nahi

_Explanation source: [original post](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/solutions/7990495/)_

```java
import java.util.*;

public class Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1 {
    public int maxDistance(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int dis = 0;
        int j=0;
        for(int i=0; i<n; i++){
            int val = nums1[i];
            if(j<i)j=i+1;
            while(j<m && nums2[j]>=nums1[i]){
                j++;
            }
            dis = Math.max(dis,j-i-1);
        }
        return dis;
    }
}
```

### 💡 Approach 2: ✔️ You don't understand? You'll understand NOW! ✔️ — [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2.java`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**The Essence of the Problem**

We have two **non‑increasing** arrays. A valid pair `(i, j)` must satisfy two conditions:
`i <= j` and `nums1[i] <= nums2[j]`.
We want the largest possible `j - i` among all valid pairs. If no such pair exists, return `0`.

**Key Insight:**
Because both arrays are non‑increasing, the values only get smaller as we move to the right. This property allows us to use **two pointers** that move only forward – one for each array.
The trick is that we want `j` as large as possible and `i` as small as possible, but the condition `i <= j` forces us to be careful with the order of movements.

Think of it like two runners on parallel tracks. Runner `i` (first array) and runner `j` (second array) both start at position 0.
- If the current pair is valid (`i <= j` and `nums1[i] <= nums2[j]`), we note the distance and try to move `j` forward – this increases the distance.
- If the pair is invalid because `nums1[i] > nums2[j]` (but still `i <= j`), we must move `i` forward – making `nums1[i]` smaller (or equal) to satisfy the value condition.
- If `i > j`, the pair isn't even allowed. So we move `j` forward to catch up – because `j` can never be smaller than `i` in a valid pair.

---

**Examples of Work**

**◼️ Example 1**

- Start: i=0, j=0 → valid (55≤100, i≤j) → dist=0 → j→1
- i=0, j=1 → 55≤20? false, i≤j (0≤1) → move i→1
- i=1, j=1 → 30≤20? false → move i→2
- i=2, j=1 → now i>j → move j→2
- i=2, j=2 → valid (5≤10) → dist=0 → j→3
- i=2, j=3 → valid (5≤10) → dist=1 → j→4
- i=2, j=4 → valid (5≤5) → dist=2 → j→5 (j out)
**Max distance = 2** ✅

**◼️ Example 2**

- i=0, j=0 → valid → dist=0 → j=1
- i=0, j=1 → valid → dist=1 → j=2
- i=0, j=2 → 2≤1? false, i≤j → move i=1
- i=1, j=2 → 2≤1? false → move i=2
- i=2, j=2 → 2≤1? false → move i=3 (end)
**Max distance = 1** ✅

**◼️ Example 3**

- i=0, j=0 → 30≤25? false, i≤j → move i=1
- i=1, j=0 → i>j → move j=1
- i=1, j=1 → 29≤25? false → move i=2
- i=2, j=1 → i>j → move j=2
- i=2, j=2 → 19≤25? valid → dist=0 → j=3
- i=2, j=3 → valid → dist=1 → j=4
- i=2, j=4 → valid → dist=2 → j=5 (end)
**Max distance = 2** ✅

---

**Line‑by‑Line Explanation of the Code**

**Step 1: Initialise pointers and answer**

- `maxDist` starts as the smallest possible integer. We'll update it whenever we find a valid pair.
- `i` and `j` are the two pointers, both starting at the beginning of their arrays.

---

**Step 2: The main loop – both pointers still inside their arrays**

- As long as we haven’t exhausted either array, we keep checking.

---

**Step 3: Check if the current (i, j) is a valid pair**

- First condition: index `i` must not exceed index `j` (the pair must respect `i ≤ j`).
- Second condition: the value from `nums1` must be ≤ the value from `nums2`.
- If both hold, this pair is valid.

- Calculate the distance `j - i`.
- Update `maxDist` if this distance is larger than any previously seen.
- Then increment `j` – because we want to try for an even larger distance with the same `i` (moving `j` to the right can only increase `j-i`).

---

**Step 4: When the pair is not valid – two possible reasons**

- **Case A:** `i <= j` but `nums1[i] > nums2[j]`.
  The indices are in order, but the value from `nums1` is too large. Because the arrays are non‑increasing, moving `i` forward will give us a smaller (or equal) value, which might satisfy the condition. So we increment `i`.
- **Case B:** `i > j`.
  The pair is invalid simply because the index condition is violated. We cannot move `i` forward (that would make `i` even larger). The only way to restore `i <= j` is to move `j` forward. So we increment `j`.

> Notice that we never decrement any pointer. Both only move forward, guaranteeing linear time.

---

**Step 5: Return the result**

- If `maxDist` was never updated (i.e., no valid pair existed), we return `0` as required by the problem statement.
- Otherwise, return the maximum distance found.

---

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/solutions/7995715/)_

```java
import java.util.*;

public class Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2 {
    public int maxDistance(int[] nums1, int[] nums2) {
```

### 💡 Approach 3: solved using two pointer | video solution available — [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3.java`](./Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. use two pointer one for nums1 and other for nums2
2. then check if it is a valid pair
3. if yes then we find distance and update answer and increase pointer of nums2 to maximize the distance
4. if not then we want a smaller element from nums1 so we increase i and then we want i<=jso we check if i>j then we make them equal

_Explanation source: [original post](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/solutions/7990029/)_

```java
import java.util.*;

public class Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3 {
    public int maxDistance(int[] nums1, int[] nums2) {
        int i = 0, j = 0;
        int ans = 0;

        while(i < nums1.length && j < nums2.length){
            if(nums1[i] <= nums2[j]){
                ans = Math.max(ans, j - i);
                j++;
            }else{
                i++;
                if(i > j) j = i;
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1855_maximum_distance_between_a_pair_of_values/java/Solution1855_MaximumDistanceBetweenAPairOfValues_Approach1Test.java)
- [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1855_maximum_distance_between_a_pair_of_values/java/Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2Test.java)
- [`Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1855_maximum_distance_between_a_pair_of_values/java/Solution1855_MaximumDistanceBetweenAPairOfValues_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
