<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1356 — Sort Integers by The Number of 1 Bits

### *Bit Manipulation & Math · Array, Bit Manipulation, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1356** | 🟢 Easy | Array, Bit Manipulation, Sorting, Counting | [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach1.java`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach1.java) · [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach2.java`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach2.java) · [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach3.java`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach3.java) | [Open Problem](https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `arr`. Sort the integers in the array in ascending order by the number of `1`'s in their binary representation and in case of two or more integers have the same number of `1`'s you have to sort them in ascending order.

Return _the array after sorting it_.

**Example 1:**
    
    
    **Input:** arr = [0,1,2,3,4,5,6,7,8]
    **Output:** [0,1,2,4,8,3,5,6,7]
    **Explantion:** [0] is the only integer with 0 bits.
    [1,2,4,8] all have 1 bit.
    [3,5,6] have 2 bits.
    [7] has 3 bits.
    The sorted array by bits is [0,1,2,4,8,3,5,6,7]
    

**Example 2:**
    
    
    **Input:** arr = [1024,512,256,128,64,32,16,8,4,2,1]
    **Output:** [1,2,4,8,16,32,64,128,256,512,1024]
    **Explantion:** All integers have 1 bit in the binary representation, you should just sort them in ascending order.
    

**Constraints:**

  * `1 <= arr.length <= 500`
  * `0 <= arr[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach1.java`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Description**

Given an integer array, **arrange** the integers in **ascending** order based on the **count** of `1s` in their **binary** representation.
In case of a **tie** (two or more integers with the **same** number of 1s), sort them in `ascending numerical order`. Return the **sorted** array.

- Constraints:
    - `1 <= arr.length <= 500`
    - `0 <= arr[i] <= 10e4`

---

**Intuition**

Hi there,\uD83D\uDE00

Let\'s take a look\uD83D\uDC40 on our today\'s problem.

- We are required today to sort a list of integers based on some rules:
    - **Ascending** order based on the **count** of `1s` in their **binary** representation.
    - If there\'s a tie, sort in `ascending numerical order`.

Seems easy !\uD83D\uDE80
Easiest solution to do here is to use **built-in sorting** funtion in the language that you use **instead** of implementing sorting algorithm from the scratch, then we will use a **comparator** to specify the **rules** of the sorting that we want.

Great now we are on a solid ground.\uD83E\uDDCD\u200D\u2642\uFE0F\uD83E\uDDCD\u200D\u2640\uFE0F
- How we **specify** the comparator ?\uD83E\uDD14
    - Make **comparator** class or function based on your language.
    - **Count** number of one bits when comparing two integers.
    - **Compare** them based on **number** of ones bits
    - If number of one bits is **equal** then compare them based on **numerical** order.

This was straight forward !\uD83D\uDCAA
Now, how to count number of one bits in any integer ?\uD83E\uDD14
This is the neat part.\uD83E\uDD2F

There are many ways to do that but we will discuss two interesting approaches which are using **Built-in Functions** based on the language you are using or using **Brian Kerninghan\'s Algorithm**.

- For using **Built-in Functions**, Many languages have their own functions to count the number of one bits in the binary representation in any integer:
    - For **C++**, It uses `__builtin_popcount()` the great part here that it is not a built-in function in **C++** itself\uD83E\uDD28 but it is built-in function in **GCC** compiler of **C++**. It tries to use CPU `specific instructions` to count number of one bits since modern CPUs can count it in **one cycle**.\uD83E\uDD2F
    - For **Java**, It uses `Integer.bitCount()` which does some operations internally to calculate the number of one bits.
    - For **Python**, It uses `bin()` which loops over all bits of the integer and count its `1\'s`.
    - Unfortunately, **C** does not have built-in function.\uD83D\uDE14

Is there another way than using built-in functions?\uD83E\uDD14
Actually there are. There are many algorithms one of them is **Brian Kerninghan\'s Algorithm**.\uD83E\uDD29
What does this algorithm do?
It only loops over the one\'s in the binary representation of an integer not over all the bits.\u2753

How does it work?\uD83E\uDD14
For eavery **two consecutive** numbers, we are sure that there are `(n - 1)` `1\'s` which are **common** between the two numbers where `n` is the total number of `1\'s` in the **larger** number.
Let\'s see this example for number `11`.

The algorithm utilizes this observation and loop according to it.

**Note about space complexity.**

- The **space complexity** depends on the **implementation** of the Sorting algorithm in each language:
    - Within the realm of **Java**, `Arrays.sort()` using variant of quick sort called `Dual-Pivot Quicksort`, featuring a space complexity denoted as `O(log(N))`.
    - In the domain of **C++**, the `sort()` function within the Standard Template Library (STL) blends Quick Sort, Heap Sort, and Insertion Sort Called `Intro Sort` exhibiting a space complexity of `O(log(N))`.
    - In **Python**, the `sort()` function using the `Timsort algorithm`, and its space complexity in the worst-case scenario is `O(N)`.
    - In **C**, `qsort()` function uses internally `Quick Sort` algorithm, and its space complexity is `O(log(N))` since it is calling `O(log(N))` stack frames.

And this is the solution for our today\'S problem I hope that you understood it\uD83D\uDE80\uD83D\uDE80

---

**Approach**

**1. Built-in Functions**

1. Define a custom comparison function `compare` that takes two integers, `a` and `b`.
2. Inside the `compare` function, count the number of set bits (1s) in the binary representations of `a` and `b` using the build-in function - `__builtin_popcount` in case if C++ -:
    - If the number of set bits is the **same** for `a` and `b`, compare them numerically by checking if `a` is **less** than `b`.
    - If the set bit counts are different, sort the integers in **ascending** order based on the number of set bits.
3. **Sort** the elements of the array using the `compare` function and return the sorted vector.

**Complexity**

- **Time complexity:** $O(N * log(N))$
The sorting algotirhm takes it self $O(N * log(N))$ and to compute its complexuty using custom comparator it should be `N * log(N) * comparator_time` but since the comparator is counting bits in numbers that have fixed number of bits which is `31` bits -since there\'s reserverd bit for the sign- then we can consider it as a constant. So total complexity is $O(N * log(N))$.
Where `N` is number of elements in the vector to be sorted.
- **Space complexity:** $O(N) or O(log(N))$
The space complexity depends on the implementation of the sorting algorithm in each programming language.

---

**2. Brian Kerninghan\'s Algorithm**

1. Implement a function `countBits` that calculates the **number** of set bits (1s) in the binary representation of a number using **Brian Kerninghan\'s Algorithm**.
2. Inside the `compare` function, count the number of set bits (1s) in the binary representations of `a` and `b` using `countBits` function :
    - If the number of set bits is the **same** for `a` and `b`, compare them numerically by checking if `a` is **less** than `b`.
    - If the set bit counts are different, sort the integers in **ascending** order based on the number of set bits.
3. **Sort** the elements of the array using the `compare` function and return the sorted vector.

**Complexity**

- **Time complexity:** $O(N * log(N))$
The sorting algotirhm takes it self $O(N * log(N))$ and to compute its complexuty using custom comparator it should be `N * log(N) * comparator_time` but since the comparator is counting bits in numbers that have fixed number of bits which is `31` bits -since there\'s reserverd bit for the sign- then we can consider it as a constant. So total complexity is $O(N * log(N))$.
Where `N` is number of elements in the vector to be sorted.
- **Space complexity:** $O(N) or O(log(N))$
The space complexity depends on the implementation of the sorting algorithm in each programming language.

---

**1. Built-in Functions**

---

**2. Brian Kerninghan\'s Algorithm**

_Explanation source: [original post](https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/solutions/4224485/)_

```java
import java.util.*;

public class Solution1356_SortIntegersByTheNumberOf1Bits_Approach1 {
    public int[] sortByBits(int[] arr) {
        Integer[] nums = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Comparator<Integer> comparator = new CustomComparator();
        Arrays.sort(nums, comparator);
        return Arrays.stream(nums).mapToInt(Integer::intValue).toArray();
    }
}

class CustomComparator implements Comparator<Integer> {
    @Override
    public int compare(Integer a, Integer b) {
        if (Integer.bitCount(a) == Integer.bitCount(b)) {
            return a - b;
        }
        
        return Integer.bitCount(a) - Integer.bitCount(b);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach2.java`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach2.java)

```java
import java.util.*;

public class Solution1356_SortIntegersByTheNumberOf1Bits_Approach2 {
    public int[] sortByBits(int[] arr) {
        Integer[] nums = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Comparator<Integer> comparator = new CustomComparator();
        Arrays.sort(nums, comparator);
        return Arrays.stream(nums).mapToInt(Integer::intValue).toArray();
    }
}

class CustomComparator implements Comparator<Integer> {
    private int findWeight(int num) {
        int mask = 1;
        int weight = 0;
        
        while (num > 0) {
            if ((num & mask) > 0) {
                weight++;
                num ^= mask;
            }
            
            mask <<= 1;
        }
        
        return weight;
    }
    
    @Override
    public int compare(Integer a, Integer b) {
        if (findWeight(a) == findWeight(b)) {
            return a - b;
        }
        
        return findWeight(a) - findWeight(b);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach3.java`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach3.java)

```java
import java.util.*;

public class Solution1356_SortIntegersByTheNumberOf1Bits_Approach3 {
    public int[] sortByBits(int[] arr) {
        Integer[] nums = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Comparator<Integer> comparator = new CustomComparator();
        Arrays.sort(nums, comparator);
        return Arrays.stream(nums).mapToInt(Integer::intValue).toArray();
    }
}

class CustomComparator implements Comparator<Integer> {
    private int findWeight(int num) {
        int weight = 0;
        
        while (num > 0) {
            weight++;
            num &= (num - 1);
        }
        
        return weight;
    }
    
    @Override
    public int compare(Integer a, Integer b) {
        if (findWeight(a) == findWeight(b)) {
            return a - b;
        }
        
        return findWeight(a) - findWeight(b);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1356_sort_integers_by_the_number_of_1_bits/java/Solution1356_SortIntegersByTheNumberOf1Bits_Approach1Test.java)
- [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1356_sort_integers_by_the_number_of_1_bits/java/Solution1356_SortIntegersByTheNumberOf1Bits_Approach2Test.java)
- [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1356_sort_integers_by_the_number_of_1_bits/java/Solution1356_SortIntegersByTheNumberOf1Bits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
