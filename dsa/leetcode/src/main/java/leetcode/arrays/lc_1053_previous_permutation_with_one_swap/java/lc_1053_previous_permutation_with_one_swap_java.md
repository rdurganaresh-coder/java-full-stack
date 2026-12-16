<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1053 — Previous Permutation With One Swap

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1053** | 🟡 Medium | Array, Greedy | [`Solution1053_PreviousPermutationWithOneSwap_Approach1.java`](./Solution1053_PreviousPermutationWithOneSwap_Approach1.java) · [`Solution1053_PreviousPermutationWithOneSwap_Approach2.java`](./Solution1053_PreviousPermutationWithOneSwap_Approach2.java) · [`Solution1053_PreviousPermutationWithOneSwap_Approach3.java`](./Solution1053_PreviousPermutationWithOneSwap_Approach3.java) | [Open Problem](https://leetcode.com/problems/previous-permutation-with-one-swap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of positive integers `arr` (not necessarily distinct), return _the_ _lexicographically_ _largest permutation that is smaller than_ `arr`, that can be **made with exactly one swap**. If it cannot be done, then return the same array.

**Note** that a _swap_ exchanges the positions of two numbers `arr[i]` and `arr[j]`

**Example 1:**
    
    
    **Input:** arr = [3,2,1]
    **Output:** [3,1,2]
    **Explanation:** Swapping 2 and 1.
    

**Example 2:**
    
    
    **Input:** arr = [1,1,5]
    **Output:** [1,1,5]
    **Explanation:** This is already the smallest permutation.
    

**Example 3:**
    
    
    **Input:** arr = [1,9,4,6,7]
    **Output:** [1,7,4,6,9]
    **Explanation:** Swapping 9 and 7.
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `1 <= arr[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: using pq — [`Solution1053_PreviousPermutationWithOneSwap_Approach1.java`](./Solution1053_PreviousPermutationWithOneSwap_Approach1.java)

```java
import java.util.*;

public class Solution1053_PreviousPermutationWithOneSwap_Approach1 {
    public int[] prevPermOpt1(int[] arr) {
        int n= arr.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->
        {
            if(a[0]==b[0]){
                return Integer.compare(a[1],b[1]);
            }
            return Integer.compare(b[0],a[0]);
        });
        pq.offer(new int[]{arr[n-1],n-1});
        for(int i=n-2;i>=0;i--){
            if(arr[i]>arr[i+1]){
                while(!pq.isEmpty()&&arr[i]<=pq.peek()[0]){
                    pq.poll();
                }
                if(pq.isEmpty())continue;
                int t = arr[i];
                arr[i]=pq.peek()[0];
                arr[pq.peek()[1]]=t;
                break;
            }
            pq.offer(new int[]{arr[i],i});    
        }
        return arr;
    }
}
```

### 💡 Approach 2: One Pass Monotonic Stack O(n) — [`Solution1053_PreviousPermutationWithOneSwap_Approach2.java`](./Solution1053_PreviousPermutationWithOneSwap_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/previous-permutation-with-one-swap/solutions/7222135/)_

```java
import java.util.*;

public class Solution1053_PreviousPermutationWithOneSwap_Approach2 {
    static int[] stack = new int[(int) 1e4];
    static int r;

    public int[] prevPermOpt1(int[] arr) {
        int n = arr.length;
        int index = -1;
        r = 0;
        for (int i = n-1; i >= 0; i--) {
            while (r > 0 && arr[stack[r-1]] <= arr[i]){
                if(arr[stack[r-1]] == arr[i]){
                    r--;
                    continue;
                }
                index = stack[--r];
            }
            if(index != -1){
                int t = arr[i];
                arr[i] = arr[index];
                arr[index] = t;
                return arr;
            }
            stack[r++] = i;
        }
        return arr;
    }
}
```

### 💡 Approach 3: Previous Permutation Logic — [`Solution1053_PreviousPermutationWithOneSwap_Approach3.java`](./Solution1053_PreviousPermutationWithOneSwap_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(2N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/previous-permutation-with-one-swap/solutions/6995028/)_

```java
import java.util.*;

public class Solution1053_PreviousPermutationWithOneSwap_Approach3 {
    public int[] prevPermOpt1(int[] arr) {
        int l = arr.length, index = -1,min=Integer.MAX_VALUE,n=-1;
        for (int i = l - 1; i > 0; i--) {
            if (arr[i] < arr[i - 1]) {
                index = i - 1;
                break;
            }
        }
        if (index == -1)
            return arr;
        else {
            for (int i = index+1; i < l; i++) {
                if (arr[i] < arr[index] && min>arr[index]-arr[i]) {
                    min=arr[index]-arr[i];
                    n=i;
                }
            }
            int temp=arr[n];
            arr[n]=arr[index];
            arr[index]=temp;
        }
        return arr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1053_PreviousPermutationWithOneSwap_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1053_previous_permutation_with_one_swap/java/Solution1053_PreviousPermutationWithOneSwap_Approach1Test.java)
- [`Solution1053_PreviousPermutationWithOneSwap_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1053_previous_permutation_with_one_swap/java/Solution1053_PreviousPermutationWithOneSwap_Approach2Test.java)
- [`Solution1053_PreviousPermutationWithOneSwap_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1053_previous_permutation_with_one_swap/java/Solution1053_PreviousPermutationWithOneSwap_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
