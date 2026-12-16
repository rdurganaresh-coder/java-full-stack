<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3447 — Assign Elements to Groups with Constraints

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3447** | 🟡 Medium | Array, Hash Table | [`Solution3447_AssignElementsToGroupsWithConstraints_Approach1.java`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach1.java) · [`Solution3447_AssignElementsToGroupsWithConstraints_Approach2.java`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach2.java) · [`Solution3447_AssignElementsToGroupsWithConstraints_Approach3.java`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach3.java) | [Open Problem](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `groups`, where `groups[i]` represents the size of the `i^th` group. You are also given an integer array `elements`.

Your task is to assign **one** element to each group based on the following rules:

  * An element at index `j` can be assigned to a group `i` if `groups[i]` is **divisible** by `elements[j]`.
  * If there are multiple elements that can be assigned, assign the element with the **smallest index** `j`.
  * If no element satisfies the condition for a group, assign -1 to that group.



Return an integer array `assigned`, where `assigned[i]` is the index of the element chosen for group `i`, or -1 if no suitable element exists.

**Note** : An element may be assigned to more than one group.

**Example 1:**

**Input:** groups = [8,4,3,2,4], elements = [4,2]

**Output:** [0,0,-1,1,0]

**Explanation:**

  * `elements[0] = 4` is assigned to groups 0, 1, and 4.
  * `elements[1] = 2` is assigned to group 3.
  * Group 2 cannot be assigned any element.



**Example 2:**

**Input:** groups = [2,3,5,7], elements = [5,3,3]

**Output:** [-1,1,0,-1]

**Explanation:**

  * `elements[1] = 3` is assigned to group 1.
  * `elements[0] = 5` is assigned to group 2.
  * Groups 0 and 3 cannot be assigned any element.



**Example 3:**

**Input:** groups = [10,21,30,41], elements = [2,1]

**Output:** [0,1,0,1]

**Explanation:**

`elements[0] = 2` is assigned to the groups with even values, and `elements[1] = 1` is assigned to the groups with odd values.

**Constraints:**

  * `1 <= groups.length <= 10^5`
  * `1 <= elements.length <= 10^5`
  * `1 <= groups[i] <= 10^5`
  * `1 <= elements[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Solution with Example Walkthrough — [`Solution3447_AssignElementsToGroupsWithConstraints_Approach1.java`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach1.java)

#### 📝 Explanation

**Intuition**

**For each group size, we need to find an element that divides it and has the smallest index. Since multiple elements might be divisors, we should prioritize the one with the smallest index. To do this efficiently, we can store elements in a hash map with their index and check divisibility for each group size. If no element satisfies the condition, assign -1.**

**Approach**

1. **Storing Elements in a Hash Map**
- First, we store the smallest index of each unique element from elements[] in an unordered map (m).
- This allows for quick lookups to check if an element exists and retrieve its smallest index in O(1) time.

2. **Iterating Over Each Group in groups[]**
- For each group size groups[i], we need to find a divisor that exists in elements[] and has the smallest index.
- Instead of checking all elements (which would be O(N * M), slow), we efficiently find all divisors of groups[i] in O(√N) time.

3. **Finding the Best Element for Each Group**
- To determine the best element for groups[i], we check all divisors of groups[i]:
- If a divisor exists in m, we update the smallest index found.
Since divisors always appear in pairs (e.g., for 8, divisors are {1, 8}, {2, 4}), we only check up to √groups[i], reducing complexity.

4. **Assigning Values to the Result Array**
- If a valid divisor is found in elements[], store the smallest index in the answer.
- If no valid divisor exists, store -1.

**Example Walkthrough**

**groups = [8, 4, 3, 2, 4]**

**elements = [4, 2]**

**Step 1: Construct the Hash Map**

We store elements[] in a map with their first occurrence index:
m = { 4 → 0, 2 → 1 }
Each element maps to its smallest index.

**Step 2: Process Each Group**

**1️⃣ Group = 8**

Divisors of 8: {1, 8}, {2, 4}
2 is in m at index 1 ✅
4 is in m at index 0 ✅
Smallest index = 0 → Assign 0

**2️⃣ Group = 4**

Divisors of 4: {1, 4}, {2, 2}
4 is in m at index 0 ✅
2 is in m at index 1 ✅
Smallest index = 0 → Assign 0

**3️⃣ Group = 3**

Divisors of 3: {1, 3}
No divisor exists in m ❌
Assign -1

**4️⃣ Group = 2**

Divisors of 2: {1, 2}
2 is in m at index 1 ✅
Smallest index = 1 → Assign 1

**5️⃣ Group = 4 (Again)**

Divisors of 4: {1, 4}, {2, 2}
4 is in m at index 0 ✅
2 is in m at index 1 ✅
Smallest index = 0 → Assign 0

**Final Output**

assigned = [0, 0, -1, 1, 0]

_Explanation source: [original post](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/solutions/6395895/)_

```java
import java.util.*;

public class Solution3447_AssignElementsToGroupsWithConstraints_Approach1 {
    public static int[] assignElements(int[] groups, int[] elements) {
            Map<Integer, Integer> elementIndexMap = new HashMap<>();
            for (int i = 0; i < elements.length; i++) {
                elementIndexMap.putIfAbsent(elements[i], i);
            }
    
            int[] result = new int[groups.length];
            for (int i = 0; i < groups.length; i++) {
                result[i] = findSmallestIndex(groups[i], elementIndexMap);
            }
            return result;
        }
    
        private static int findSmallestIndex(int groupSize, Map<Integer, Integer> elementIndexMap) {
            int minIndex = Integer.MAX_VALUE;
            for (int i = 1; i * i <= groupSize; i++) {
                if (groupSize % i == 0) {
                    if (elementIndexMap.containsKey(i)) {
                        minIndex = Math.min(minIndex, elementIndexMap.get(i));
                    }
                    if (i != groupSize / i && elementIndexMap.containsKey(groupSize / i)) {
                        minIndex = Math.min(minIndex, elementIndexMap.get(groupSize / i));
                    }
                }
            }
            return (minIndex == Integer.MAX_VALUE) ? -1 : minIndex;
        }
}
```

### 💡 Approach 2: [c++ & java] Explained - Evaluate all factors of each group items — [`Solution3447_AssignElementsToGroupsWithConstraints_Approach2.java`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach2.java)

#### 📝 Explanation

**Intuition**

- Here the first and very obivious solution ( bruteforce approach) is to check each elements divides the groups[i] item, if so return the first elements that divides the same. But this will lead to TLE as order is N x N.
- Next thought is => can we keep the elements in a map with its index as value and then check if the groups[i] can be devided by any item of elements or not.
- To do so we need to find all the factors of groups[i] and then check if any of those factor is present in the map or not. If present then take the one with min index.
- But to do so the bruteforce appraoch is again check all the number from 1 to n if they divides then groups[i] or not and present in the map or not.
This also will take O(n) for each groups[i]. This can be optimized by finding factors who are less than equal to sqrt(groups[i]) and then populate other larger factor by dividing the smaller factor from the groups[i].

**Approach**

- store all the items of element in a map. This is some what we call reverse indexing. Also while doing so we can have duplicate items in elements, so take the item with min index ( or just take the first occurance and ignore rest)
- Then iterate over groups of items
- For each groups[i] find all factors and while doing so check if it is present in map or not. If both satisfy then add it to ans[i] and track the min item poddible for ans[i]

**Complexity**

- Time complexity: O( max( M x sqrt(k), N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

Where N is total item count in elements, M is total item count in grops, k is largest item in grops

_Explanation source: [original post](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/solutions/6395900/)_

```java
import java.util.*;

public class Solution3447_AssignElementsToGroupsWithConstraints_Approach2 {
    int[] assignElements(int[] groups, int[] elements) {
        int[] ans = new int[groups.length];
        Arrays.fill(ans, -1);
        Map<Integer, Integer> eleIndex = new HashMap<>();
        for(int i = 0; i < elements.length; ++i) eleIndex.put(elements[i], eleIndex.getOrDefault(elements[i], i));
        for(int i = 0; i < groups.length; ++i){
            for(int f = 1; f*f <= groups[i]; ++f){
                if(groups[i] % f == 0 && eleIndex.containsKey(f)) ans[i] = Math.min((ans[i] >= 0? ans[i]:1000000), eleIndex.get(f));
                if(groups[i] % f == 0 && eleIndex.containsKey(groups[i]/f)) ans[i] = Math.min((ans[i] >= 0? ans[i]:1000000), eleIndex.get(groups[i]/f));
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Python3 || 7 lines,   map    || T/S: 88% / 34% — [`Solution3447_AssignElementsToGroupsWithConstraints_Approach3.java`](./Solution3447_AssignElementsToGroupsWithConstraints_Approach3.java)

#### 📝 Explanation

[https://leetcode.com/problems/assign-elements-to-groups-with-constraints/submissions/1537402687/](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/submissions/1537402687/)

I could be wrong, but I think that time complexity is *O*(*NM*) and space complexity is *O*(*M*), in which *N* ~ `len(elements)` and *M* ~ `mx`.

_Explanation source: [original post](https://leetcode.com/problems/assign-elements-to-groups-with-constraints/solutions/6399738/)_

```java
import java.util.*;

public class Solution3447_AssignElementsToGroupsWithConstraints_Approach3 {
    public int[] assignElements(int[] groups, int[] elements) {
        Map<Integer, Integer> d = new HashMap<>();
        int mx = Arrays.stream(groups).max().getAsInt() + 1;

        for (int idx = 0; idx < elements.length; idx++) {
            int element = elements[idx];

            if (d.containsKey(element)) continue;

            for (int num = element; num < mx; num += element) {
                if (!d.containsKey(num)) {
                    d.put(num, idx);}}}

        int[] result = new int[groups.length];
        for (int i = 0; i < groups.length; i++) {
            result[i] = d.getOrDefault(groups[i], -1);}
        
        return result;}}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3447_AssignElementsToGroupsWithConstraints_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3447_assign_elements_to_groups_with_constraints/java/Solution3447_AssignElementsToGroupsWithConstraints_Approach1Test.java)
- [`Solution3447_AssignElementsToGroupsWithConstraints_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3447_assign_elements_to_groups_with_constraints/java/Solution3447_AssignElementsToGroupsWithConstraints_Approach2Test.java)
- [`Solution3447_AssignElementsToGroupsWithConstraints_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3447_assign_elements_to_groups_with_constraints/java/Solution3447_AssignElementsToGroupsWithConstraints_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
