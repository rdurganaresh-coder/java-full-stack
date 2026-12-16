<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #135 — Candy

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#135** | 🔴 Hard | Array, Greedy | [`Solution0135_Candy_Approach1.java`](./Solution0135_Candy_Approach1.java) · [`Solution0135_Candy_Approach2.java`](./Solution0135_Candy_Approach2.java) · [`Solution0135_Candy_Approach3.java`](./Solution0135_Candy_Approach3.java) | [Open Problem](https://leetcode.com/problems/candy/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` children standing in a line.

Each child is assigned a rating value given in the integer array `ratings`.

You are giving candies to these children subjected to the following requirements:

  * Each child must have **at least** one candy.
  * Children with a **higher** rating get more candies than their neighbors.



Return the **minimum** number of candies you need to have to distribute the candies to the children.

**Example 1:**
    
    
    **Input:** ratings = [1,0,2]
    **Output:** 5
    **Explanation:** You can allocate to the first, second and third child with 2, 1, 2 candies respectively.
    

**Example 2:**
    
    
    **Input:** ratings = [1,2,2]
    **Output:** 4
    **Explanation:** You can allocate to the first, second and third child with 1, 2, 1 candies respectively.
    The third child gets 1 candy because it satisfies the above two conditions.
    

**Constraints:**

  * `1 <= n == ratings.length <= 5 * 10^4`
  * `0 <= ratings[i] <= 5 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Double Pass Greedy |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution0135_Candy_Approach1.java`](./Solution0135_Candy_Approach1.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- Some children are lined up and assigned some ratings each.
- Candies are supposed to be distributed among the children keeping these conditions in mind :
    - Each child should have **atleast 1 candy**
    - A child with a **higher rating than his neighbour** should have a **higher number of candies** **than** his **neighbour**.
- **For example :** for 3 children with `ratings = [1, 2, 2]`

- So the **minimum possible answer** here is `[1, 2, 1]`, as neither the first person cares about his rating nor the third.
- While the boy **B** wants to have a higher numbers of candies than **A**.
---
**🚀 Using Greedy**

- The main observations here are broken step-wise :
**1️⃣ Step 1 → Initializing Candies Array**

- As the number of children is the size of the `ratings` array.
- Therefore, we can initialize an array of size `ratings` array and as each child should get **atleast one candy** so we start with each element as `1` initially.

---
**2️⃣ Step 2 → Traverse From The Start**

- We can first traverse from the start of the array and check that if the current rating is **higher** than the last one, it means that the current child should have **more candies** than the last one.
- So we simply use `candies[i] = candies[i - 1] + 1` which is basically :
    - $$Candies \ of \ Current \ Child = Candies \ of \ Last \ Child + 1$$, when the current child has a **higher rating** than the last child.
- This looks like :

---
**3️⃣ Step 3 → Traverse From The End**

- Now we simply use `candies[i - 1] = max(candies[i] + 1, candies[i - 1])`, which basically uses the logic :
    - $$Candies \ of \ last \ child = max(Candies \ of \ current \ child + 1, candies \ of \ last \ child)$$, when the **last child** has a **higher rating** than the **current child**.
- We do this as, if child **A** has a **higher rating** than **B**, then he should have atleast higher than **B** candies, if not then we assign him `B + 1` candies.
- This looks like :

- Here `cnt` is a tracking variable for the **minimum total candies** that need to distributed to the children.
- **Note :** `cnt` sums up values from `[0, n - 2]` in `candies` so we add `candies[n - 1]` separately at the end.

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/candy/solutions/6802500/)_

```java
import java.util.*;

public class Solution0135_Candy_Approach1 {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int cnt = 0;
        int[] candies = new int[n];
        for (int i = 0; i < n; i++) candies[i] = 1;
        for (int i = 1; i < n; i++)
            if (ratings[i] > ratings[i - 1])
                candies[i] = candies[i - 1] + 1;
        for (int i = n - 1; i > 0; i--) {
            if (ratings[i - 1] > ratings[i])
                candies[i - 1] = Math.max(candies[i] + 1, candies[i - 1]);
            cnt += candies[i - 1];
        }
        return cnt + candies[n - 1];
    }
}
```

### 💡 Approach 2: 【Video】O(n) Time, O(1) Space Solution - Python, JavaScript, Java, C++ — [`Solution0135_Candy_Approach2.java`](./Solution0135_Candy_Approach2.java)

#### 📝 Explanation

**Intuition**

Keep two peak values and subtract the lower peak from total.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**■ Step 1**

Intialize `total_candies` with `len(ratings)` because at least all children has one candy.

**■ Step 2**

We iterate through `ratings` one by one.

**case1**

we don't have to give a candy to the current `i` child because current `i` child has the same rating with previous child. Just increment `i` and continue.

**case2**

This case indicates that the current `i` child has higher raiting than `i - 1` previous child. In this case, we need to give candies to the current `i` child.

Add `+1` to `current_peak` and add `current_peak` to `total_candies` and incremtnt `i`. this process continues until we don't meet case2 `while condition` above.

Let me explain `current_peak` in "How it works" section.

**case3**

This case indicates that the current `i` child has lower raiting than `i - 1` previous child. In this case, actually we do the same thing of `case2`. Because even if input is decreasing order `[9,5,3,1]`, we need to give candies to the current `i` child. In the end, total candies are 10 `[4,3,2,1]`. we need some extra candies.

Add `+1` to `current_valley` and add `current_valley` to `total_candies` and incremtnt `i`. this process continues until we don't meet case 3 `while condition` above.

Let me explain `current_valley` in "How it works" section.

In the last of Step 2, subtract minium of `current_peak` or `current_valley` from `total_candies`.

**How it works**

Let's think with this input.

In Step2, starting from `index 1`.

Let me explain `total_candies -= min(current_peak, current_valley)`
Before that, `the last rating(index 6)` is equal to `index 5`, so we don't do anything(meet `Case1`). Let me skip it.

Now Look at this. When ratings = `[2,4,6,7,3,2,2]`

Compare distribution of adittional candies.

Our code distributes `extra 2 candies` at `index 5` which is equal to minimum of `current_peak` or `current_valley`. That's because actually we add peaks twice as a `peak` and as a `valley` in Case2 and Case3. For this question, we need peak value only once. More precisely, we need only higher peak between range of one of `peak` and `valley` combinations(in this case between `index1` and `index5`), because of constraints from the description saying "Children with a higher rating get more candies than their neighbors".

That's why we need to substract `minimum peak` from `total_candies`. In this case `16 - 2`. `peak = 3` vs `valley = 2`

**Complexity**

- Time complexity: O(n)
'n' is the number of elements in the 'ratings' list. This is because we are using a single loop to iterate through the ratings, and within the loop, we perform constant time operations.

- Space complexity: O(1), which means it uses a constant amount of additional memory regardless of the size of the 'ratings' list. The only variables that consume memory are 'n', 'total_candies', 'i', 'current_peak', and 'current_valley', and these variables do not depend on the input size 'n'.

---

**⭐️ Subscribe URL**

**⭐️ My latest video**

**209 - Minimum Size Subarray Sum**

_Explanation source: [original post](https://leetcode.com/problems/candy/solutions/7061346/)_

```java
import java.util.*;

public class Solution0135_Candy_Approach2 {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int totalCandies = n;
        int i = 1;

        while (i < n) {
            if (ratings[i] == ratings[i - 1]) {
                i++;
                continue;
            }

            int currentPeak = 0;
            while (i < n && ratings[i] > ratings[i - 1]) {
                currentPeak++;
                totalCandies += currentPeak;
                i++;
            }

            if (i == n) {
                return totalCandies;
            }

            int currentValley = 0;
            while (i < n && ratings[i] < ratings[i - 1]) {
                currentValley++;
                totalCandies += currentValley;
                i++;
            }

            totalCandies -= Math.min(currentPeak, currentValley);
        }

        return totalCandies;        
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0135_Candy_Approach3.java`](./Solution0135_Candy_Approach3.java)

```java
import java.util.*;

public class Solution0135_Candy_Approach3 {
    public int candy(int[] ratings) {
        int[] candies = new int[ratings.length];
        Arrays.fill(candies, 1);

        for(int i = 1; i < ratings.length; i++){
            if(ratings[i-1] < ratings[i])
                candies[i] = candies[i-1] + 1;
        }
        for(int i = ratings.length-2; i >= 0; i--){
            if(ratings[i+1] < ratings[i])
                candies[i] = Math.max(candies[i], candies[i+1] + 1);
        }
        int res = 0;
        for(int n : candies)
            res += n;

        return res;    
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0135_Candy_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0135_candy/java/Solution0135_Candy_Approach1Test.java)
- [`Solution0135_Candy_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0135_candy/java/Solution0135_Candy_Approach2Test.java)
- [`Solution0135_Candy_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0135_candy/java/Solution0135_Candy_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
