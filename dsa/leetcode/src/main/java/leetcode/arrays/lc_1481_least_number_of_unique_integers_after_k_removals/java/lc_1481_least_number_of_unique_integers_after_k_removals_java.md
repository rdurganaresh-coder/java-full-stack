<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1481 — Least Number of Unique Integers after K Removals

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1481** | 🟡 Medium | Array, Hash Table, Greedy, Sorting, Counting | [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1.java`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1.java) · [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2.java`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2.java) · [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3.java`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3.java) | [Open Problem](https://leetcode.com/problems/least-number-of-unique-integers-after-k-removals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr` and an integer `k`. Find the _least number of unique integers_ after removing **exactly** `k` elements**.**




**Example 1:**
    
    
    **Input:** arr = [5,5,4], k = 1
    **Output:** 1
    **Explanation** : Remove the single 4, only 5 is left.
    

**Example 2:**
    
    
    **Input:** arr = [4,3,1,1,3,3,2], k = 3
    **Output:** 2
    **Explanation** : Remove 4, 2 and either one of the two 1s or three 3s. 1 and 3 will be left.

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^9`
  * `0 <= k <= arr.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1.java`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**[Summary]**
Remove  k least frequent elements to make the remaining ones as least unique ints set.

----
**Method 1: HashMap and PriorityQueue** -- credit to **@usamaten** and **@sparker123**.
Count number then put the frequencies into a PriorityQueue/heap:

**Analysis:**
`new PriorityQueue<>(count.values());` and `for` loop both cost `O(n)` in worst case, the `while` loop cost `O(klogn)` time. Therefore,

Time: `O(n + klogn)`, space: `O(n)`.

----

**Method 2: HashMap and TreeMap**
Count number then count occurrence:

1. Count the occurrences of each number using HashMap;
2. Using TreeMap to count each occurrence;
3. Poll out currently least frequent elemnets, and check if reaching `k`, deduct the correponding unique count `remaining`.

Or short code as follows:
1. Count the frequency of each item;
2. Sort `arr` by the frequency and then the value, remove first `k` items and put the remaining items into a HashSet to get its size.

**Analysis:**
`TreeMap` and `sorted()` cost time `O(nlogn)` for both Java and Python 3 codes, therefore
Time: `O(nlogn)`, space: `O(n)`.

----

**Method 3: HashMap and Array** -- credit to **@krrs**.
Count number then count occurrence:

1. Count the occurrences of each number using HashMap;
2. Using Array to count each occurrence, since max occurrence <= `arr.length`;
3. From small to big, for each unvisited least frequent element, deduct from `k` the multiplication with the number of elements of same occurrence, check if reaching `0`, then deduct the correponding unique count `remaining`.

**Q & A:**

Q1: Why do we need `occur * occurrenceCount[occur]` instead of just `occurrenceCount[occur]` in Java code?
A1: E.g., both `5` and `8` appear `6` times; We use a `HashMap/dict` to save them as `{5:6, 8:6}`; then we count the `6` in `values()` frequency as `occurrenceCount[6] = 2`, now `occur` in my code corresponds to `6` and the frequency of `6`, `2`, corresponds to `occurrenceCount[occur]`.

Therefore, there are `2` numbers occur `6` times, which is `occurrenceCount[occur] * occur = 2 * 6 = 12` times.

Q2: How u got this formula remaining - k // key in Python 3 code?
A2: `key` indicates the occurrence of elements in input array, and `cnt[key]` indicates the frequency of the occurrence. If `k < key *  cnt[key]`, it implies we can NOT remove all elements with the occurrence of `key`. Therefore, we can at most remove part of them.

 E.g., both `5` and `8` appear `6` times; We use a `HashMap/dict` to save them as `{5:6, 8:6}`; then we count the `6` in `values()` occurrence as `cnt[6] = 2`, now `key` in my code corresponds to `6` and the frequency of `6`, `2`, corresponds to `cnt[key]`.

 Now if `k = 10 < 12 = 6 * 2 = key * cnt[key]`, we can only remove `k // key = 10 / 6 = 1` unique element.

**End of Q & A**

----

According to suggestion from **@krishna1034**, we can modify the `occurrenceCount` in Java code and ` range(1, len(arr) + 1)` in Python 3 code above to space / iteration times  `O(k)`, since we never need to remove those items with occurrence more than `k`.

**Analysis:**
Time: `O(n)`, space: `O(n)`.

----

_Explanation source: [original post](https://leetcode.com/problems/least-number-of-unique-integers-after-k-removals/solutions/686335/)_

```java
import java.util.*;

public class Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1 {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        // Map to track the frequencies of elements
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        // List to track all the frequencies
        List<Integer> frequencies = new ArrayList<>(map.values());

        // Sorting the frequencies
        Collections.sort(frequencies);

        // Tracking the number of elements removed
        int elementsRemoved = 0;

        for (int i = 0; i < frequencies.size(); i++) {
            // Removing frequencies[i] elements, which equates to
            // removing one unique element
            elementsRemoved += frequencies.get(i);

            // If the number of elements removed exceeds k, return
            // the remaining number of unique elements
            if (elementsRemoved > k) {
                return frequencies.size() - i;
            }
        }

        // We have removed all elements, so no unique integers remain
        // Return 0 in this case
        return 0;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2.java`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2.java)

```java
import java.util.*;

public class Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2 {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        // Map to track the frequencies of elements
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        // Min heap to track all the frequencies
        PriorityQueue<Integer> frequencies = new PriorityQueue<>(map.values());

        // Tracking the number of elements removed
        int elementsRemoved = 0;

        // Traversing all frequencies
        while (!frequencies.isEmpty()) {
            // Removing the least frequent element
            elementsRemoved += frequencies.peek();

            // If the number of elements removed exceeds k, return
            // the remaining number of unique elements
            if (elementsRemoved > k) {
                return frequencies.size();
            }
            frequencies.poll();
        }

        // We have removed all elements, so no unique integers remain
        // Return 0 in this case
        return 0;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3.java`](./Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3.java)

```java
import java.util.*;

public class Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3 {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        // Map to track the frequencies of elements
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        int n = arr.length;

        // Array to track the frequencies of frequencies
        // The maximum possible frequency of any element
        // will be n, so we'll initialize this array with size n + 1
        int[] countOfFrequencies = new int[n + 1];

        // Populating countOfFrequencies array
        for (int count : map.values()) {
            countOfFrequencies[count]++;
        }

        // Variable to track the remaining number of unique elements
        int remainingUniqueElements = map.size();

        // Traversing over all possible frequencies
        for (int i = 1; i <= n; i++) {
            // For each possible frequency i, we'd like to remove as
            // many elements with that frequency as possible.
            // k / i represents the number of maximum possible elements
            // we could remove with k elements left to remove.
            // countOfFrequencies[i] represents the actual number of elements
            // with frequency i.
            int numElementsToRemove = Math.min(k / i, countOfFrequencies[i]);

            // Removing maximum possible elements
            k -= (i * numElementsToRemove);

            // numElementsToRemove is the count of unique elements removed
            remainingUniqueElements -= numElementsToRemove;

            // If the number of elements that can be removed is less
            // than the current frequency, we won't be able to remove
            // any more elements with a higher frequency so we can return
            // the remaining number of unique elements
            if (k < i) {
                return remainingUniqueElements;
            }
        }

        // We have traversed all possible frequencies i.e.,
        // removed all elements. Returning 0 in this case.
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1481_least_number_of_unique_integers_after_k_removals/java/Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach1Test.java)
- [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1481_least_number_of_unique_integers_after_k_removals/java/Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2Test.java)
- [`Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1481_least_number_of_unique_integers_after_k_removals/java/Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
