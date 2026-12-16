<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #765 — Couples Holding Hands

### *Arrays, Hashing & Greedy · Greedy, Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#765** | 🔴 Hard | Greedy, Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution0765_CouplesHoldingHands_Approach1.java`](./Solution0765_CouplesHoldingHands_Approach1.java) · [`Solution0765_CouplesHoldingHands_Approach2.java`](./Solution0765_CouplesHoldingHands_Approach2.java) · [`Solution0765_CouplesHoldingHands_Approach3.java`](./Solution0765_CouplesHoldingHands_Approach3.java) | [Open Problem](https://leetcode.com/problems/couples-holding-hands/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` couples sitting in `2n` seats arranged in a row and want to hold hands.

The people and seats are represented by an integer array `row` where `row[i]` is the ID of the person sitting in the `i^th` seat. The couples are numbered in order, the first couple being `(0, 1)`, the second couple being `(2, 3)`, and so on with the last couple being `(2n - 2, 2n - 1)`.

Return _the minimum number of swaps so that every couple is sitting side by side_. A swap consists of choosing any two people, then they stand up and switch seats.

**Example 1:**
    
    
    **Input:** row = [0,2,1,3]
    **Output:** 1
    **Explanation:** We only need to swap the second (row[1]) and third (row[2]) person.
    

**Example 2:**
    
    
    **Input:** row = [3,2,0,1]
    **Output:** 0
    **Explanation:** All couples are already seated side by side.
    

**Constraints:**

  * `2n == row.length`
  * `2 <= n <= 30`​​​​​​​
  * `0 <= row[i] < 2n`
  * All the elements of `row` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1:  💑 Easy Explanation using Arrays & Cyclic sort🎯| Java, JavaScript, C++, Python🔥| no Graph & DSU❌ — [`Solution0765_CouplesHoldingHands_Approach1.java`](./Solution0765_CouplesHoldingHands_Approach1.java)

#### 📝 Explanation

**Intuition**

The goal is to arrange couples so that each pair sits together with the minimum number of swaps. By checking each pair and swapping if a mismatch is found, we can fix the seating using a position map for fast lookups.

**Approach**

1. **Create a position map.**
   - Map each person to their current seat index for quick partner lookup.

2. **Iterate through seats in pairs.**
   - For each pair at indices `i` and `i + 1`, check if they are correct partners using `first ^ 1`.

3. **Swap if mismatched.**
   - If not correct, swap `row[i + 1]` with the correct partner from `position`.
   - Update the position map after each swap.

4. **Count total swaps.**
   - Increment the swap counter for every correction.

5. **Return total swaps.**

**Complexity**

- **Time complexity:** $$O(n)$$ – One pass to fill `position`, one pass to fix pairs.
- **Space complexity:** $$O(n)$$ – Position array to map person to seat index.

_Explanation source: [original post](https://leetcode.com/problems/couples-holding-hands/solutions/6966129/)_

```java
import java.util.*;

// Java
public class Solution0765_CouplesHoldingHands_Approach1 {
    public int minSwapsCouples(int[] row) {
        int swaps = 0;
        int n = row.length;
        int[] position = new int[n];

        // Map each person to their seat index
        for (int i = 0; i < n; i++) {
            position[row[i]] = i;
        }

        // Process pairs of seats
        for (int i = 0; i < n; i += 2) {
            int first = row[i];
            int second = row[i + 1];
            int expectedSecond = first ^ 1; // Partner of first person

            if (second != expectedSecond) {
                swaps++;
                int partnerIndex = position[expectedSecond];

                // Swap second person with the correct partner
                swap(row, i + 1, partnerIndex);

                // Update position map after swap
                position[second] = partnerIndex;
                position[expectedSecond] = i + 1;
            }
        }
        return swaps;
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
```

### 💡 Approach 2: Brute Force -> DSU | Java | Explaination  — [`Solution0765_CouplesHoldingHands_Approach2.java`](./Solution0765_CouplesHoldingHands_Approach2.java)

#### 📝 Explanation

**Brute Force Approach**

since contraint is low, you can just use for loop and swap. TC : O(N^2)

**DSU Approach**

<!-- Describe your approach to solving the problem. -->
1) We treat each couple as a node
2) If two people sitting next to each other belong to different couples, we connect their respective couples with an edge.
3) This creates a graph where each connected component represents a set of misplaced couples.

Person 0 and 1 → Couple 0
Person 2 and 3 → Couple 1
Person 4 and 5 → Couple 2, etc.

Each person belongs to a couple: couple_index = person / 2

Ex: row = [0, 2, 1, 3]
  couple = [0, 1, 0, 1]

0 belongs to Couple 0, 2 belongs to Couple 1 → They are misplaced → Connect Couple 0 and Couple 1.

1 belongs to Couple 0, 3 belongs to Couple 1 → They are misplaced → They're already in the same component.

This forms one connected component.

**Understand What Happens in a Cycle**

Each connected component represents a cycle of misplaced couples.
A cycle needs at least  swaps to correctly pair up the couples.

**Why k - 1 swaps?**
* A cycle of k elements means that all k elements are misplaced.
* Every swap correctly places one couple, reducing the cycle size by 1 each time.
* When the cycle size reduces from k to 1, it becomes correctly arranged.

Since each swap fixes one misplaced connection, we need **k - 1** swaps.

**Generalizing for Multiple Components**

Since each component acts independently, the total swaps required is,
if we have c connected components, we need swaps.

The sum of component sizes is total number of nodes, the total number of nodes is totCouples, so:

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/couples-holding-hands/solutions/6607308/)_

```java
import java.util.*;

public class Solution0765_CouplesHoldingHands_Approach2 {
    public int minSwapsCouples(int[] nums) {
        int n = nums.length, i = 0, j = 0, cnt = 0; 
        while(i<n){
            int p1 = nums[i], p2 = (p1%2==0) ? p1+1 : p1-1;
            j = i+1;
            if(nums[j]!=p2){
                for(int k=j; k<n; k++){
                    if(nums[k]==p2){
                        swap(nums, j, k); cnt++;
                    }
                }
            }
            i += 2;
        }
        return cnt;
    }
    void swap(int[] arr, int i, int j){
        int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
    }
}
```

### 💡 Approach 3: Minimum Swaps to Seat Couples Together (Greedy + HashMap) — [`Solution0765_CouplesHoldingHands_Approach3.java`](./Solution0765_CouplesHoldingHands_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Each couple is defined by two consecutive IDs:
`(0,1), (2,3), (4,5) …`

So for any person `x`, their partner is always:

The goal is to ensure that every pair of adjacent seats contains a valid couple, using the minimum number of swaps. Since we are allowed to swap any two people, we can greedily fix couples one by one without affecting already fixed pairs.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Store the index of every person using a HashMap for O(1) access.

2. Traverse the row two seats at a time `(i = 0, 2, 4, ...)`.

3. For each seat `i`:

    - Identify the partner of ``row[i]``.

    - If the partner is already sitting at `i + 1`, continue.

    - Otherwise:

        - Find the partner’s current position using the map.

        - Swap the person at `i + 1` with the partner.

        - Update their positions in the map.

        - Increment `swap` count.

4. Return the total number of swaps.

This greedy approach works because each swap fixes exactly one couple, and swapping does not break previously fixed pairs.

**Complexity**

- Time complexity:`O(n)`
    - Each person is processed once, and lookups/swaps are O(1).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:`O(n)`
    - Extra space is used for the position map.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/couples-holding-hands/solutions/7513220/)_

```java
import java.util.*;

public class Solution0765_CouplesHoldingHands_Approach3 {
    public int minSwapsCouples(int[] row) {
        return answer(row);
    }

    public int answer(int[] row){
        int n = row.length;
        Map<Integer, Integer> map = new HashMap<>();
        //key : person , value : position(index) 

        for(int i=0 ;i<n ;i++){
            map.put(row[i], i);
        }

        int swap =0;

        for(int i=0 ;i<n-1 ;i+=2){
            int person = row[i];
            int partner = row[i] ^ 1;

            if(row[i+1] == partner){
                continue;
            }

            int partner_idx = map.get(partner);

            //update position in map

            map.put(partner, i+1);
            map.put(row[i+1], partner_idx);

            //swap persons
            int temp = row[partner_idx];
            row[partner_idx] = row[i+1];
            row[i+1] = temp;
            swap++;
        }

        return swap;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0765_CouplesHoldingHands_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0765_couples_holding_hands/java/Solution0765_CouplesHoldingHands_Approach1Test.java)
- [`Solution0765_CouplesHoldingHands_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0765_couples_holding_hands/java/Solution0765_CouplesHoldingHands_Approach2Test.java)
- [`Solution0765_CouplesHoldingHands_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0765_couples_holding_hands/java/Solution0765_CouplesHoldingHands_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
