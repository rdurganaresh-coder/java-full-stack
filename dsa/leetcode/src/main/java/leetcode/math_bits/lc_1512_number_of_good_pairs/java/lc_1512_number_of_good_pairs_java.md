<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1512 — Number of Good Pairs

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1512** | 🟢 Easy | Array, Hash Table, Math, Counting | [`Solution1512_NumberOfGoodPairs_Approach1.java`](./Solution1512_NumberOfGoodPairs_Approach1.java) · [`Solution1512_NumberOfGoodPairs_Approach2.java`](./Solution1512_NumberOfGoodPairs_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-good-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums`, return _the number of**good pairs**_.

A pair `(i, j)` is called _good_ if `nums[i] == nums[j]` and `i` < `j`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1,1,3]
    **Output:** 4
    **Explanation:** There are 4 good pairs (0,3), (0,4), (3,4), (2,5) 0-indexed.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1]
    **Output:** 6
    **Explanation:** Each pair in the array are _good_.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】How we think about a solution - Python, JavaScript, Java, C++ — [`Solution1512_NumberOfGoodPairs_Approach1.java`](./Solution1512_NumberOfGoodPairs_Approach1.java)

#### 📝 Explanation

Welcome to my post! This post starts with "How we think about a solution". In other words, that is my thought process to solve the question. This post explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope it is helpful for someone.

**Intuition**

Using HashMap

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

■ Timeline of the video
`0:00` Read the question of Number of Good Pairs
`0:17` How we think about a solution
`1:54` Demonstrate solution with an example.
`4:48` Coding
`6:05` Time Complexity and Space Complexity

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

I think the simplest way to solve this question is brute force like this.

Space compelxity is $$O(1)$$ but time complexity is $$O(n^2)$$. Actually this brute force passed all test cases and got success.

In real interview, $$O(n^2)$$ is not good for the most cases. Can we improve time complexity? That's how I started thinking $$O(n)$$ time.

To improve time,  I thought I need to keep number of occurrence of each previous number. In that case, what data structure do you use?

---
⭐️ Points

My answer is to use `HashMap` to keep number of occurrence of each previous number. Key is each number and value is the cumulative numbers of each value that I found before.

- Why do we need cumulative numbers of each value?

That's because when we find new same number in later index, we are sure we can create number of occurrence of the same number pairs with the number we found this time.

---

Let's think about a simple example.

From `index 0`, we can create two pairs `(0, 1)` and `(0, 2)` and from `index 1`, we can create one pair `(1, 2)`. That's why we should return `3`(pairs).

Let's see inside of `HashMap`

We are now `index 0`

If we have the same key in `HashMap`, calculate `count`(return value) with `cumulative numbers of current value so far`

then add `current value` as a key and `cumulative numbers of current value so far + 1` as a value

`+1` is coming from a current value, because we found it this time.

At `index 1`, we have `1` in `HashMap`, so calculate `count` with `cumulative numbers of current value so far`.

This indicates `(1, 1)` coming from `index 0` and `index 1`

then add `current value` as a key and `cumulative numbers of current value so far + 1` as a value

At `index 2`, we have `1` in `HashMap`, so calculate `count` with `cumulative numbers of current value so far`.

This indicates `(1, 1)` coming from `index 0` and `index 2` and `(1, 1)` coming from `index 1` and `index 2`

Although I was thinking of providing more examples, I believe this should be sufficient for understanding. Let's proceed to review a real algorithm.

**Algorithm Overview**

1. Create a dictionary `pairs` to store the counts of occurrences of each number.
2. Initialize a variable `count` to 0 to keep track of the number of good pairs.
3. Iterate through the input array `nums`.
4. For each element in `nums`, check if it's already in the `pairs` dictionary.
5. If the element is in `pairs`, update the `count` by adding the current count of that element from the `pairs` dictionary.
6. Update the count of the current element in the `pairs` dictionary.
7. Return the total count of good pairs.

**Detailed Explanation**

1. Create an empty dictionary `pairs` to keep track of the counts of each number.
2. Initialize a variable `count` to 0, which will store the count of good pairs.
3. Iterate through the input array `nums` using a `for` loop, using the loop variable `i` to index the elements.
4. Inside the loop, check if the current element `nums[i]` is already a key in the `pairs` dictionary.
5. If `nums[i]` is a key in `pairs`, increment the `count` by the value associated with `nums[i]` in the `pairs` dictionary. This is because for every occurrence of `nums[i]`, it forms a good pair with each previous occurrence.
6. Update the count of occurrences of the current element `nums[i]` in the `pairs` dictionary using `pairs.get(nums[i], 0) + 1`. If `nums[i]` is not a key in `pairs`, this sets its count to 1. If it's already a key, it increments its count.
7. After processing all elements in `nums`, return the total count of good pairs, which is stored in the `count` variable.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$
For `HashMap`. It depends on size of input array.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/number-of-good-pairs/solutions/6280078/)_

```java
import java.util.*;

public class Solution1512_NumberOfGoodPairs_Approach1 {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> pairs = new HashMap<>();
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (pairs.containsKey(nums[i])) {
                count += pairs.get(nums[i]);
            }
            pairs.put(nums[i], pairs.getOrDefault(nums[i], 0) + 1);
        }

        return count;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1512_NumberOfGoodPairs_Approach2.java`](./Solution1512_NumberOfGoodPairs_Approach2.java)

```java
import java.util.*;

/*    Brute Force (Method 1)
-----------------------------
  Time Complexity: O(n^2)
  Space Complexity: O(1)
----------------------------*/
public class Solution1512_NumberOfGoodPairs_Approach2 {
   public int numIdenticalPairs(int[] nums) {
        int i=0,j=0,c=0;     
        for(i=0;i<nums.length;i++){
            for(j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j])
                    c++;;
            }
        }
        return c;
    }
}

/*   Combinations (Method 2)
---------------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
---------------------------------*/
class Solution {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(int n: nums)
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        int res = 0;
        for(int c : freq.values()){
            res += c*(c-1)/2;    // Combination formula nC2 = n*n(n-1)/2
        }
        return res;    
    }
}

/*         Method 3
----------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
---------------------------*/
class Solution {
    public int numIdenticalPairs(int[] nums) {
        int res = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        for(int n : nums){
            if(freq.containsKey(n)){
                res += freq.get(n);
                freq.put(n, freq.get(n)+1);
            }
            else
                freq.put(n, 1);
        }
        return res;   
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1512_NumberOfGoodPairs_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1512_number_of_good_pairs/java/Solution1512_NumberOfGoodPairs_Approach1Test.java)
- [`Solution1512_NumberOfGoodPairs_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1512_number_of_good_pairs/java/Solution1512_NumberOfGoodPairs_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
