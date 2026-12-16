<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #805 — Split Array With Same Average

### *Dynamic Programming · Array, Hash Table, Math, Dynamic Programming, Bit Manipulation, Meet in the Middle, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#805** | 🔴 Hard | Array, Hash Table, Math, Dynamic Programming, Bit Manipulation, Meet in the Middle, Bitmask | [`Solution0805_SplitArrayWithSameAverage.java`](./Solution0805_SplitArrayWithSameAverage.java) | [Open Problem](https://leetcode.com/problems/split-array-with-same-average/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

You should move each element of `nums` into one of the two arrays `A` and `B` such that `A` and `B` are non-empty, and `average(A) == average(B)`.

Return `true` if it is possible to achieve that and `false` otherwise.

**Note** that for an array `arr`, `average(arr)` is the sum of all the elements of `arr` over the length of `arr`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7,8]
    **Output:** true
    **Explanation:** We can split the array into [1,4,5,8] and [2,3,6,7], and both of them have an average of 4.5.
    

**Example 2:**
    
    
    **Input:** nums = [3,1]
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 30`
  * `0 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: I’m Offering You a Choice: Meet-in-the-Middle or Walk Away — [`Solution0805_SplitArrayWithSameAverage.java`](./Solution0805_SplitArrayWithSameAverage.java)

#### 📝 Explanation

**Intuition**

**Intuition**

Suppose we have an array:

    nums = [a1, a2, ..., an]

Let the total sum of the array be:

    S = a1 + a2 + ... + an

and the average of the array is:

    avg = S / n

We want to split the array into two non-empty subsets whose averages are equal to the array’s average. Let’s say we pick a subset of size k (where 1 <= k <= n-1). Let the sum of that subset be s.

If the average of the subset equals the overall array average, then:

    s / k = S / n

Multiplying both sides by k gives:

    s = (S * k) / n

So, we must find an integer s such that:

- s can be formed as the sum of exactly k elements from the array.
- s is an integer (so (S * k) must be divisible by n).

Hence, for each subset size k, we check if:

    (S * k) % n == 0

and look for a subset of size k whose sum equals:

    T = (S * k) / n

If such a subset exists, then the average of that subset equals the average of the whole array.

Thus, the entire problem reduces to searching for subset sums of various sizes that satisfy:

    subset_sum = (total_sum * subset_size) / array_length

**Approach**

- Calculate the total sum S and length n of the array.
- Iterate k from 1 to n-1.
    - For each k, check if (S * k) is divisible by n.
    - If not divisible, skip this k.
    - Otherwise, compute the target sum T = (S * k) / n.
- Split the array into two halves:
    - Generate all possible subset sums for the left half, grouped by the number of elements used.
    - Generate all possible subset sums for the right half, grouped by the number of elements used.
- For each subset size combination (left_size + right_size = k):
    - Check if any combination of sums from the left and right halves adds up to T.
- If we find such a combination, return true.
- Otherwise, return false.

**Complexity**

- Time complexity: **O(2^(n/2) * n)**

- Space complexity: **O(2^(n/2))**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/split-array-with-same-average/solutions/6950298/)_

```java
import java.util.*;

public class Solution0805_SplitArrayWithSameAverage {

    private Map<Integer, TreeSet<Integer>> generator(int[] nums, int start, int end) {
        Map<Integer,TreeSet<Integer>> result = new HashMap<>();
        int n=end-start+1;
        int total=1<<n; // total subsets = 2^n

        for(int mask=0;mask<total;mask++){
            int sum=0;
            int count=0;
            for(int j=0;j<n;j++){
                if((mask & (1<<j))!=0){
                    sum+=nums[start+j];
                    count++;
                }
            }
            if(!result.containsKey(count)){
                result.put(count,new TreeSet<>());
            }
            result.get(count).add(sum);
        }
        return result;
    }

    public boolean splitArraySameAverage(int[] nums) {
        int n=nums.length;
        if(n==1){
            return false;
        }
        if(n==2){
            return nums[0]==nums[1];
        }

        int sum=Arrays.stream(nums).sum();

        Map<Integer,TreeSet<Integer>> subset1=new HashMap<>();
        Map<Integer,TreeSet<Integer>> subset2=new HashMap<>();

        subset1=generator(nums,0,n/2);
        subset2=generator(nums,n/2+1,n-1);


        for(int count=1;count<=n-1;count++){
            if((sum*count)%n!=0){
                continue;
            }       
            int T=(sum*count)/n;
            for(Integer key : subset1.keySet()) {
                if(key>count){
                    break;
                }
                int remainingEle=count-key;
                Set<Integer> s1=subset1.get(key);
                Set<Integer> s2=subset2.get(remainingEle);
                if(s2==null){
                    continue;
                }
                for(Integer x: s1){
                    int compl=T-x;
                    if(s2.contains(compl)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0805_SplitArrayWithSameAverageTest.java`](../../../../../../test/java/leetcode/dp/lc_0805_split_array_with_same_average/java/Solution0805_SplitArrayWithSameAverageTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
