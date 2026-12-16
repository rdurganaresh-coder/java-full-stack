<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2251 — Number of Flowers in Full Bloom

### *Binary Search · Array, Hash Table, Binary Search, Sorting, Prefix Sum, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2251** | 🔴 Hard | Array, Hash Table, Binary Search, Sorting, Prefix Sum, Ordered Set | [`Solution2251_NumberOfFlowersInFullBloom_Approach1.java`](./Solution2251_NumberOfFlowersInFullBloom_Approach1.java) · [`Solution2251_NumberOfFlowersInFullBloom_Approach2.java`](./Solution2251_NumberOfFlowersInFullBloom_Approach2.java) · [`Solution2251_NumberOfFlowersInFullBloom_Approach3.java`](./Solution2251_NumberOfFlowersInFullBloom_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-flowers-in-full-bloom/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `flowers`, where `flowers[i] = [start_i, end_i]` means the `i^th` flower will be in **full bloom** from `start_i` to `end_i` (**inclusive**). You are also given a **0-indexed** integer array `people` of size `n`, where `people[i]` is the time that the `i^th` person will arrive to see the flowers.

Return _an integer array_`answer` _of size_`n` _, where_`answer[i]`_is the**number** of flowers that are in full bloom when the _`i^th` _person arrives._

**Example 1:**

![](./images/lc_2251_number_of_flowers_in_full_bloom_img1.jpg)
    
    
    **Input:** flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11]
    **Output:** [1,2,2,2]
    **Explanation:** The figure above shows the times when the flowers are in full bloom and when the people arrive.
    For each person, we return the number of flowers in full bloom during their arrival.
    

**Example 2:**

![](./images/lc_2251_number_of_flowers_in_full_bloom_img2.jpg)
    
    
    **Input:** flowers = [[1,10],[3,3]], people = [3,3,2]
    **Output:** [2,2,1]
    **Explanation:** The figure above shows the times when the flowers are in full bloom and when the people arrive.
    For each person, we return the number of flowers in full bloom during their arrival.
    

**Constraints:**

  * `1 <= flowers.length <= 5 * 10^4`
  * `flowers[i].length == 2`
  * `1 <= start_i <= end_i <= 10^9`
  * `1 <= people.length <= 5 * 10^4`
  * `1 <= people[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2251_NumberOfFlowersInFullBloom_Approach1.java`](./Solution2251_NumberOfFlowersInFullBloom_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 1: Binary Seach**

**Intuition**

Blooming flowers = started flowers - ended flowers

**Explanation**

Collect `start` bloom time point array, then sort it.
Collect `end` bloom time point array, then sort it.

For each time point `t` in `persons`:
1. Binary search the upper bound of `t` in `start`, then we find the started flowers.
2. Binary search the lower bound of `t` in `end`, then we find the started flowers.
3. Blooming flowers = started flowers - ended flowers
<br>

**Complexity**

Time `O(nlogn + mlogn)`
Space `O(n)`
<br>

**C++**

**Python**

<br><br>

**Solution 2: Meeting Rooms**

**Intuition**

Similar to problems of Meeting Rooms.

**Explanation**

Record the bloom flowers changes for every time point in a tree map `diff`
For `flowers[i] = [starti, endi]`,
On the time point `starti`, we can see flower `i`, so `diff[starti]++`,
On the time point `endi`, we can no more see flower `i`, so `diff[endi]--`.

Then we accumulate the diff values along thte time points,
we can get the number of flowers that are in full bloom for each time point.

Then we handle the query of `persons`,
for each time point `t` in `persons`,
we binary search the last time point that smaller or equal to `t`,
that the number of flowers this person can see.
<br>

**Complexity**

Time `O(nlogn + mlogn)`
Space `O(n)`
<br>

**Python**

_Explanation source: [original post](https://leetcode.com/problems/number-of-flowers-in-full-bloom/solutions/1977099/)_

```java
import java.util.*;

public class Solution2251_NumberOfFlowersInFullBloom_Approach1 {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {
        int[] sortedPeople = Arrays.copyOf(people, people.length);
        Arrays.sort(sortedPeople);
        
        Arrays.sort(flowers, (a, b) -> Arrays.compare(a, b));
        Map<Integer, Integer> dic = new HashMap();
        PriorityQueue<Integer> heap = new PriorityQueue();
        
        int i = 0;
        for (int person : sortedPeople) {
            while (i < flowers.length && flowers[i][0] <= person) {
                heap.add(flowers[i][1]);
                i++;
            }
            
            while (!heap.isEmpty() && heap.peek() < person) {
                heap.remove();
            }
            
            dic.put(person, heap.size());
        }
        
        int[] ans = new int[people.length];
        for (int j = 0; j < people.length; j++) {
            ans[j] = dic.get(people[j]);
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2251_NumberOfFlowersInFullBloom_Approach2.java`](./Solution2251_NumberOfFlowersInFullBloom_Approach2.java)

```java
import java.util.*;

public class Solution2251_NumberOfFlowersInFullBloom_Approach2 {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {
        TreeMap<Integer, Integer> difference = new TreeMap<>();
        difference.put(0, 0);
        
        for (int[] flower : flowers) {
            int start = flower[0];
            int end = flower[1] + 1;
            
            difference.put(start, difference.getOrDefault(start, 0) + 1);
            difference.put(end, difference.getOrDefault(end, 0) - 1);
        }
        
        List<Integer> positions = new ArrayList();
        List<Integer> prefix = new ArrayList();
        int curr = 0;
        
        for (int key : difference.keySet()) {
            positions.add(key);
            curr += difference.get(key);
            prefix.add(curr);
        }
        
        int[] ans = new int[people.length];
        for (int j = 0; j < people.length; j++) {
            int i = binarySearch(positions, people[j]) - 1;
            ans[j] = prefix.get(i);
        }
        
        return ans;
    }
    
    public int binarySearch(List<Integer> arr, int target) {
        int left = 0;
        int right = arr.size();
        while (left < right) {
            int mid = (left + right) / 2;
            if (target < arr.get(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2251_NumberOfFlowersInFullBloom_Approach3.java`](./Solution2251_NumberOfFlowersInFullBloom_Approach3.java)

```java
import java.util.*;

public class Solution2251_NumberOfFlowersInFullBloom_Approach3 {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {
        List<Integer> starts = new ArrayList();
        List<Integer> ends = new ArrayList();
        
        for (int[] flower: flowers) {
            starts.add(flower[0]);
            ends.add(flower[1] + 1);
        }
        
        Collections.sort(starts);
        Collections.sort(ends);
        int[] ans = new int[people.length];
        
        for (int index = 0; index < people.length; index++) {
            int person = people[index];
            int i = binarySearch(starts, person);
            int j = binarySearch(ends, person);
            ans[index] = i - j;
        }
        
        return ans;
    }
    
    public int binarySearch(List<Integer> arr, int target) {
        int left = 0;
        int right = arr.size();
        while (left < right) {
            int mid = (left + right) / 2;
            if (target < arr.get(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2251_NumberOfFlowersInFullBloom_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2251_number_of_flowers_in_full_bloom/java/Solution2251_NumberOfFlowersInFullBloom_Approach1Test.java)
- [`Solution2251_NumberOfFlowersInFullBloom_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2251_number_of_flowers_in_full_bloom/java/Solution2251_NumberOfFlowersInFullBloom_Approach2Test.java)
- [`Solution2251_NumberOfFlowersInFullBloom_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2251_number_of_flowers_in_full_bloom/java/Solution2251_NumberOfFlowersInFullBloom_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
