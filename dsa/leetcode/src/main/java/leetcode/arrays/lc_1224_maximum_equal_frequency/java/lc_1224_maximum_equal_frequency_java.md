<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1224 — Maximum Equal Frequency

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1224** | 🔴 Hard | Array, Hash Table | [`Solution1224_MaximumEqualFrequency_Approach1.java`](./Solution1224_MaximumEqualFrequency_Approach1.java) · [`Solution1224_MaximumEqualFrequency_Approach2.java`](./Solution1224_MaximumEqualFrequency_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-equal-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of positive integers, return the longest possible length of an array prefix of `nums`, such that it is possible to remove **exactly one** element from this prefix so that every number that has appeared in it will have the same number of occurrences.

If after removing one element there are no remaining elements, it's still considered that every appeared number has the same number of ocurrences (0).

**Example 1:**
    
    
    **Input:** nums = [2,2,1,1,5,3,3,5]
    **Output:** 7
    **Explanation:** For the subarray [2,2,1,1,5,3,3] of length 7, if we remove nums[4] = 5, we will get [2,2,1,1,3,3], so that each number will appear exactly twice.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,2,2,2,3,3,3,4,4,4,5]
    **Output:** 13
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Java with buckets — [`Solution1224_MaximumEqualFrequency_Approach1.java`](./Solution1224_MaximumEqualFrequency_Approach1.java)

```java
import java.util.*;

public class Solution1224_MaximumEqualFrequency_Approach1 {
    public int maxEqualFreq(int[] nums) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        int[] freqBuckets = new int[nums.length + 1];
        int ans = 0;
        int maxFreq = 0;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int freq = freqMap.getOrDefault(num, 0) + 1;
            freqBuckets[freq - 1]--;
            freqBuckets[freq]++;
            freqMap.put(num, freq);
            maxFreq = Math.max(maxFreq, freq);

            if (maxFreq == 1 || // <-- Case 1: All nums have frequency of 1
                freqBuckets[1] == 1 && freqBuckets[maxFreq] * maxFreq + 1 == i + 1 || // <-- Case 2: One num has frequency of 1. All other nums have frequency of maxFreq
                freqBuckets[maxFreq] == 1 && freqBuckets[maxFreq - 1] * (maxFreq - 1) + maxFreq == i + 1) // <-- Case 3: One num has frequency of maxFreq. All other nums have frequency of maxFreq - 1
                {
                    ans = i + 1;
                }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Easy counting based solution [freq map + inverse freq map] by Pui Pui — [`Solution1224_MaximumEqualFrequency_Approach2.java`](./Solution1224_MaximumEqualFrequency_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n+m)$$
n -> number of elements
m -> highest element in the arr

_Explanation source: [original post](https://leetcode.com/problems/maximum-equal-frequency/solutions/6416267/)_

```java
import java.util.*;

public class Solution1224_MaximumEqualFrequency_Approach2 {

    public int maxEqualFreq(int[] nums) {
        // we can create a hashmap where the key will be the occurrence
        // and the value will be the count of the element.
        // we will also need to create another hashmap, which will contain
        // the frequency of the element in the nums array

        // was able to convert this frequency hashmap to a count array
        // for both inverse frequency map and frequency map

        // let me find the maximum element in nums
        int maxElement = 0;
        for (int el : nums) {
            maxElement = Math.max(maxElement, el);
        }

        int totalNums = nums.length;

        // this will store the frequency of each element in the map
        int[] frequencyMap = new int[maxElement + 1];

        // this will store the number of elements having the given frequency
        int[] inverseFrequencyMap = new int[totalNums + 1];


        int minFreq = Integer.MAX_VALUE, maxFreq = 0;

        // by default there will be at least a 1-length array
        // where if we remove the element from the array
        // the array will become empty and it can be considered
        // as if every number appeared 0 number of times.
        int bestLength = 1;

        int count = 0;  // count of unique frequencies in the arary

        for (int i = 0; i < totalNums; i++) {
            // let us update the hashMap
            int currentNumber = nums[i];

            // we get existing frequency of the current number
            int existingFreq = frequencyMap[currentNumber];
            frequencyMap[currentNumber]++;

            if (existingFreq > 0) {
                // we need to update the inverseFrequencyMap
                inverseFrequencyMap[existingFreq]--;
                // if frequency becomes 0, then we reduce count by 1
                if (inverseFrequencyMap[existingFreq] == 0) {
                    // here we update the minimum frequency
                    // because currently there are no elements
                    // that have frequency equal to the current minimum
                    // frequency, and it will be updated to the next existing frequency
                    if (existingFreq == minFreq) {
                        minFreq = existingFreq + 1;
                    }
                    count--;
                }
            }

            int newFreq = existingFreq + 1;
            // let us update the frequency map and inverseFrequency map with the new frequency
            if (inverseFrequencyMap[newFreq] == 0) {
                // we have encountered new frequency, so we increment count by 1
                count++;
            }

            // we update the inverse frequency by 1
            inverseFrequencyMap[newFreq]++;

            // we calculate the minimum and the maximum frequency
            minFreq = Math.min(minFreq, newFreq);
            maxFreq = Math.max(maxFreq, newFreq);
            
            // now there are 2 scenarios
            // if count is 1, then there are two cases
            // case 1: there are multiple elements, each unique element having frequency of 1 -> maxFrequency is 1
            // case 2: there is only one unique element in the array -> number of elements having maxFrequency is 1.
            if (count == 1 && (maxFreq == 1 || inverseFrequencyMap[maxFreq] == 1)) {
                bestLength = i + 1;
            } else if (count == 2) {
                // in case when the count is 2, which means there are two unique frequencies present.
                // then the following cases are considered.
                // case 1:  There is only one element having frequency of 1, so if I remove that element
                //          I get back all the elements, having the same frequency.
                // case 2:  There is only one element having max frequency `max`, and removing that element
                //          will lead to an introduction of a new frequency `max - 1`. Now this new frequency
                //          should be equal to `min`, so that after removal, all the unique elements in 
                //          the array have the same frequency.
                if (inverseFrequencyMap[1] == 1 
                        || inverseFrequencyMap[maxFreq] == 1 && maxFreq == minFreq + 1) {
                            // update the length here/
                    bestLength = i + 1;
                }
            }
        }

        // returning the length;
        return bestLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1224_MaximumEqualFrequency_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1224_maximum_equal_frequency/java/Solution1224_MaximumEqualFrequency_Approach1Test.java)
- [`Solution1224_MaximumEqualFrequency_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1224_maximum_equal_frequency/java/Solution1224_MaximumEqualFrequency_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
