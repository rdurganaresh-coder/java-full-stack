<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1589 — Maximum Sum Obtained of Any Permutation

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1589** | 🟡 Medium | Array, Greedy, Sorting, Prefix Sum | [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1.java`](./Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1.java) · [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach2.java`](./Solution1589_MaximumSumObtainedOfAnyPermutation_Approach2.java) · [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach3.java`](./Solution1589_MaximumSumObtainedOfAnyPermutation_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We have an array of integers, `nums`, and an array of `requests` where `requests[i] = [start_i, end_i]`. The `i^th` request asks for the sum of `nums[start_i] + nums[start_i + 1] + ... + nums[end_i - 1] + nums[end_i]`. Both `start_i` and `end_i` are _0-indexed_.

Return _the maximum total sum of all requests**among all permutations** of_ `nums`.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5], requests = [[1,3],[0,1]]
    **Output:** 19
    **Explanation:** One permutation of nums is [2,1,3,4,5] with the following result: 
    requests[0] -> nums[1] + nums[2] + nums[3] = 1 + 3 + 4 = 8
    requests[1] -> nums[0] + nums[1] = 2 + 1 = 3
    Total sum: 8 + 3 = 11.
    A permutation with a higher total sum is [3,5,4,2,1] with the following result:
    requests[0] -> nums[1] + nums[2] + nums[3] = 5 + 4 + 2 = 11
    requests[1] -> nums[0] + nums[1] = 3 + 5  = 8
    Total sum: 11 + 8 = 19, which is the best that you can do.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5,6], requests = [[0,1]]
    **Output:** 11
    **Explanation:** A permutation with the max total sum is [6,5,4,3,2,1] with request sums [11].

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5,10], requests = [[0,2],[1,3],[1,1]]
    **Output:** 47
    **Explanation:** A permutation with the max total sum is [4,10,5,3,2,1] with request sums [19,18,10].

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `1 <= requests.length <= 10^5`
  * `requests[i].length == 2`
  * `0 <= start_i <= end_i < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy JAVA Solution || Written By Beginner Coder. — [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1.java`](./Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:  O( n * logn )
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O( n )
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/solutions/7562216/)_

```java
import java.util.*;

public class Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1 {
    int MOD = 1000000007;
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n = nums.length;
        int[] events = new int[n];
        for( int[] req : requests ) {
            int start = req[0];
            int end = req[1];
            
            events[start] += 1;
            if( end + 1 < n ) {                 // here we take the [start, end] to take the end part also we do the end + 1.
                events[end + 1] -= 1;           //we do end + 1 becuase we include the start and end both. 
            }
        }

        // cumulative sum;
        for( int i = 1; i < n; i++ ) {
            events[i] += events[i - 1];
        }

        long result = 0;
        Arrays.sort( events );    
        Arrays.sort( nums );      

        for( int i = n - 1; i >= 0 ; i-- ) {
            long res = (long) events[i] * nums[i];
            result = ( result + res ) % MOD;
        }
        return (int) result;
    }
}
```

### 💡 Approach 2: Easy Java Solution — [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach2.java`](./Solution1589_MaximumSumObtainedOfAnyPermutation_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(nlogn + m)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/solutions/8481248/)_

```java
import java.util.*;

public class Solution1589_MaximumSumObtainedOfAnyPermutation_Approach2 {
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n = nums.length;
        int[] frequency = new int[n+1];
        for(int[] request : requests){
            frequency[request[0]]++;
            frequency[request[1]+1]--;
        }
        int total = 0;
        for(int i = 0; i < n; i++){
            total += frequency[i];
            frequency[i] = total;
        }
        Arrays.sort(frequency);
        Arrays.sort(nums);
        long maxSum = 0;
        for(int j = n, i = n-1;frequency[j] > 0;j--,i--){
            maxSum = maxSum + ((long)nums[i] * (long)frequency[j]);
        }
        return (int)(maxSum % 1_000_000_007);
    }
}
```

### 💡 Approach 3: Easy to understand | Java | Difference Array + Prefix Sum + Greedy — [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach3.java`](./Solution1589_MaximumSumObtainedOfAnyPermutation_Approach3.java)

#### 📝 Explanation

**Intuition**

Instead of calculating the sum of every request separately, calculate **how many requests use each index**.

For every request `[start, end]`, use a difference array:

After taking the prefix sum of `diff`, we get the frequency with which every index is used.

Now we can permute `nums`.

To maximize the total sum:

* Give the largest number to the index with the largest frequency.
* Give the second-largest number to the second-largest frequency.
* And so on.

Therefore, sort both arrays and multiply corresponding elements.

**Complexity**

* Time: `O(n log n + q)`, where `q = requests.length`
* Space: `O(n)`

**Pattern**

**Difference Array → Prefix Sum → Frequency → Greedy Sorting**

The important observation you found yourself was:

> **Count how many requests cover each index, instead of calculating every request separately.**

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/solutions/8455304/)_

```java
import java.util.*;

public class Solution1589_MaximumSumObtainedOfAnyPermutation_Approach3 {
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n=nums.length;
        int mod=1000000007;

        int[] diff=new int[n+1];

        for(int[] request:requests){
            int start=request[0];
            int end=request[1];

            diff[start]++;
            diff[end+1]--;
        }

        int[] freq=new int[n];
        int curr=0;

        for(int i=0;i<n;i++){
            curr+=diff[i];
            freq[i]=curr;
        }

        Arrays.sort(nums);
        Arrays.sort(freq);

        long ans=0;

        for(int i=0;i<n;i++){
            ans=(ans+(long)nums[i]*freq[i])%mod;
        }

        return (int)ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1589_maximum_sum_obtained_of_any_permutation/java/Solution1589_MaximumSumObtainedOfAnyPermutation_Approach1Test.java)
- [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1589_maximum_sum_obtained_of_any_permutation/java/Solution1589_MaximumSumObtainedOfAnyPermutation_Approach2Test.java)
- [`Solution1589_MaximumSumObtainedOfAnyPermutation_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1589_maximum_sum_obtained_of_any_permutation/java/Solution1589_MaximumSumObtainedOfAnyPermutation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
