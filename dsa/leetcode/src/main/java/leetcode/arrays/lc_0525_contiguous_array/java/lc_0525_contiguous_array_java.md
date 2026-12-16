<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #525 — Contiguous Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#525** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution0525_ContiguousArray_Approach1.java`](./Solution0525_ContiguousArray_Approach1.java) · [`Solution0525_ContiguousArray_Approach2.java`](./Solution0525_ContiguousArray_Approach2.java) · [`Solution0525_ContiguousArray_Approach3.java`](./Solution0525_ContiguousArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/contiguous-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary array `nums`, return _the maximum length of a contiguous subarray with an equal number of_`0` _and_`1`.

**Example 1:**
    
    
    **Input:** nums = [0,1]
    **Output:** 2
    **Explanation:** [0, 1] is the longest contiguous subarray with an equal number of 0 and 1.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,0]
    **Output:** 2
    **Explanation:** [0, 1] (or [1, 0]) is a longest contiguous subarray with equal number of 0 and 1.
    

**Example 3:**
    
    
    **Input:** nums = [0,1,1,1,1,1,0,0,0]
    **Output:** 6
    **Explanation:** [1,1,1,0,0,0] is the longest contiguous subarray with equal number of 0 and 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0525_ContiguousArray_Approach1.java`](./Solution0525_ContiguousArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

***Let\'s understand this problem with an,***
Example :-
**Input** :- [1, 0, 0, 1, 0, 1, 1]
**Output** :- 6

First, brute-force comes in mind. So, what we do is create 2 pointer\'s **blue pointer & red pointer**. And moving **blue pointer** we will find all the possible subarrays of having equal no. of 1\'s & 0\'s & update the count with that

And we get equal no. of 0\'s & 1\'s subarray, we will update our count as well. But this gives us **time complexity of O(N^2)**. Give us, `time limit exceed`

**Java**

**C++**

ANALYSIS :-
* **Time Complexity :-** BigO(N^2) as We consider every possible subarray by traversing over the complete array for every start point possible.

* **Space Complexity :-** BigO(1) as Only two variables zeros and ones are required

Now what we will do is, convert all the **"0" to "-1"**  in the example, so what we get something like :-  [1, **-1**, **-1**, 1, **-1**, 1, 1]. If you see this, problem is somewhat like return the longest subarray length whose sum is **"ZERO"**
Because equal no. of 1\'s & 0\'s, so we had replace 0 with -1. So, that means the same as well there will be equal no. of 1 & -1.

That\'s the thing, if in any subarray there is equal no. of 1 & -1 there sum will be 0. We have to return that subarray length, whose sum is 0. And we have to find the longest subarray.

Let just see how we will solve this problem using **HashMap**
We will use help of cumulative sum, which means what is the sum from 0th index till 6th index. `Let\'s look at visually`

Using this cumulative sum, we will solve this problem in O(N).
In our hashMap we will have key & value.

* Intially let\'s assume our gain is 0 & we are standing at index -1

* We move forward and get a gain of 1. And in our hashmap for reference we put **key 0 -> -1 value**. Why this because intially we are at no-where & what our gain is 0 & our **final-ans is 0 at index -1**. `Just hold on you will understand`
* At index 0 we get 1. And if we look in our HashMap, do we have key value pair for 1? No, then we will create **key 1 -> 0 value** pair in hashmap. `Our cumulative sum is 0 + 1 = 1`
* Now moving to index 1 we get gain of -1 & lose of 1. Now our gain become 0 because `Our cumulative sum is 1 + (-1) = 0`  so what does it represent is in the Journey from -1th index to 1st index, we found an subarray i.e. [1, 0]. The subarray has equal no. of 0s & 1s. Now to calculate it\'s length is we started the journey from index -1 to index 1. `Thus, 1 - (-1) = 2`.
* So, to trace this **2** we put our intial **key 0 & value -1**. *Now hope you got an idea a bit, anyways*. We will update it\'s `current & final-ans with 2`
* Now moving further & at index 2 we got gain of -1 as `Our cumulative sum is 0 + (-1) = -1` And if we look at hashmap -1 is not present we will make **key-value pair of -1 -> 2**.
* Now moving further & at index 3 we get 1 & our gain become 0 as `Our cumulative sum is 1 + (-1) = 0`. And if we look at hashmap 0 is present with value of -1. Now to calculate it\'s length is we started the journey from index 2 to index 3. `Thus, 3 - (-1) = 4`, then update our `current & final-ans with 4` And  Till now we have found an **subarray of size 4**
* Now moving further & at index 4 we got gain of -1 as `Our cumulative sum is 0 + (-1) = -1`.  And if we look at hashmap -1 is present at **key-value pair of -1 -> 2**. We got one more subarray in the Journey from 3rd index to 4th index. But, if we calculate it\'s length, it will be `4 - (+2) = 2` & update our **current with 2** and compare with **final-ans i.e. 4** which is less, we will not consider it.
* Now moving further & at index 5 we ge 1 & our gain becomes 0 as `Our cumulative sum is 1 + (-1) = 0`. We got one more subarray in the Journey from 4th index to 5th index. calculate it\'s length, it will be `5 - (-1) = 6`, then update our `current & final-ans with 6`.
* Finall moving at index 6th, we get 1 & our gain becomes 1 as `Our cumulative sum is 0 + 1 = 1` . And if we look at hashmap 1 is present at **key-value pair of 1 -> 0**. We got one more subarray in the Journey from 5ht index to 6th index. As we calculate it\'s length, it will be `6 - (0) = 6` & compare with **current & final-ans i.e. 6** which is equal to it.
* In the end we get 2 big subarrays having equal no. of 1s & 0s
* * **[1,0,0,1,0,1]**
* * **[0,0,1,0,1,1]**

*I hope you understood the approach*, **let\'s code it up :-**

**Java**

**C++** `by :-` [@KodeYash](https://leetcode.com/KodeYash/)

ANALYSIS :-
* **Time Complexity :-** BigO(N) as The entire array is traversed only once.

* **Space Complexity :-** BigO(N) as size of the HashMap map will be N

_Explanation source: [original post](https://leetcode.com/problems/contiguous-array/solutions/1743431/)_

```java
import java.util.*;

public class Solution0525_ContiguousArray_Approach1 {

    public int findMaxLength(int[] nums) {
        int maxlen = 0;
        for (int start = 0; start < nums.length; start++) {
            int zeroes = 0, ones = 0;
            for (int end = start; end < nums.length; end++) {
                if (nums[end] == 0) {
                    zeroes++;
                } else {
                    ones++;
                }
                if (zeroes == ones) {
                    maxlen = Math.max(maxlen, end - start + 1);
                }
            }
        }
        return maxlen;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0525_ContiguousArray_Approach2.java`](./Solution0525_ContiguousArray_Approach2.java)

```java
import java.util.*;

public class Solution0525_ContiguousArray_Approach2 {

    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int maxlen = 0, count = 0;
        for (int i = 0; i < nums.length; i++) {
            count = count + (nums[i] == 1 ? 1 : -1);
            if (map.containsKey(count)) {
                maxlen = Math.max(maxlen, i - map.get(count));
            } else {
                map.put(count, i);
            }
        }
        return maxlen;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0525_ContiguousArray_Approach3.java`](./Solution0525_ContiguousArray_Approach3.java)

```java
import java.util.*;

public class Solution0525_ContiguousArray_Approach3 {
    public int findMaxLength(int[] nums) {
        int zero = 0;
        int one = 0;
        int res = 0;

        HashMap<Integer, Integer> diffIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            if (n == 0)
                zero++;
            else
                one++;
            if (diffIndex.get(one - zero) == null)
                diffIndex.put(one - zero, i);

            if (one == zero) {
                res = one + zero;
            } else {
                int idx = diffIndex.getOrDefault(one - zero, 0);
                res = Math.max(res, i - idx);
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0525_ContiguousArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0525_contiguous_array/java/Solution0525_ContiguousArray_Approach1Test.java)
- [`Solution0525_ContiguousArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0525_contiguous_array/java/Solution0525_ContiguousArray_Approach2Test.java)
- [`Solution0525_ContiguousArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0525_contiguous_array/java/Solution0525_ContiguousArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
