<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1394 — Find Lucky Integer in an Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1394** | 🟢 Easy | Array, Hash Table, Counting | [`Solution1394_FindLuckyIntegerInAnArray_Approach1.java`](./Solution1394_FindLuckyIntegerInAnArray_Approach1.java) · [`Solution1394_FindLuckyIntegerInAnArray_Approach2.java`](./Solution1394_FindLuckyIntegerInAnArray_Approach2.java) · [`Solution1394_FindLuckyIntegerInAnArray_Approach3.java`](./Solution1394_FindLuckyIntegerInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-lucky-integer-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`, a **lucky integer** is an integer that has a frequency in the array equal to its value.

Return _the largest**lucky integer** in the array_. If there is no **lucky integer** return `-1`.

**Example 1:**
    
    
    **Input:** arr = [2,2,3,4]
    **Output:** 2
    **Explanation:** The only lucky number in the array is 2 because frequency[2] == 2.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,2,3,3,3]
    **Output:** 3
    **Explanation:** 1, 2 and 3 are all lucky numbers, return the largest of them.
    

**Example 3:**
    
    
    **Input:** arr = [2,2,2,3,3]
    **Output:** -1
    **Explanation:** There are no lucky numbers in the array.
    

**Constraints:**

  * `1 <= arr.length <= 500`
  * `1 <= arr[i] <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: 99,94% Beats | ♦️ 4 LINES ♦️ | With Iterations in Tables and Step-by-Step Explanations — [`Solution1394_FindLuckyIntegerInAnArray_Approach1.java`](./Solution1394_FindLuckyIntegerInAnArray_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**The Gist:**

This code's a detective on a mission! 🕵️‍♀️ It's hunting for a "lucky" number in a lineup of numbers. A lucky number is one that appears *exactly* as many times as its own value. So, if the number 3 shows up thrice, BOOM, it's lucky! The code’s job is to find the biggest lucky number in the gang. If there are no lucky numbers, it's sad times and the code returns -1. 😢

**Code:**

❗**501 is the largest number used in the tests.**

**Iteration Table:**

Let's say our number lineup is `numbers = {2, 2, 3, 4, 3, 3}`

| Step   | Variable       | Value                               | Explanation                                                                                                      |
| :----- | :------------- | :---------------------------------- | :--------------------------------------------------------------------------------------------------------------- |
| 1      | `freq`         | `[0, 0, 2, 3, 1, 0, ... 0]`        | After counting all numbers, our "shelf" looks like this: 2's counter is 2, 3's counter is 3, 4's counter is 1 |
| 2      | `i`            | 500, 4, 3                          | Code is going from the highest possible num down trying to find "luck"                                                              |
| 3      | `i == freq[i]` | 4 != `freq[4]`(1), 3 == `freq[3]` (3)                     | Found a match. Returns `3` as the biggest lucky number!                                                                  |

**Actions:**

1.  **Setup the Stage**: The code creates an array (`freq`) to count how often each number shows up.
2.  **Count the Numbers**: Then, it goes through the given number lineup and fills up that counter array.
3.  **Find the Lucky Dude**: Next, it scans the counter array from the *highest* possible number down to 1. When it finds a number whose count matches its value, that's the lucky number, and it shouts it out (returns it)!
4.  **Oh, no Luck**: If the search ends without finding any lucky numbers, it solemnly returns -1.

_Explanation source: [original post](https://leetcode.com/problems/find-lucky-integer-in-an-array/solutions/6922249/)_

```java
import java.util.*;

public class Solution1394_FindLuckyIntegerInAnArray_Approach1 {
    public static int findLucky(int[] numbers) {  // 🎣 Let's start our lucky number hunt!
        int[] freq = new int[501];             // 📦 This is our frequency counter! Think of it like a shelf for each number from 0 to 500.

        for (int num : numbers) freq[num]++;   // 🚶‍♀️ We're strolling through our number line-up...
                                               //    ...and for each number, we bump up its counter on our frequency shelf.

        for (int i = 500; i > 0; i--)         // 🔎 Okay, time to check from biggest to smallest if anyone's lucky!
            if (i == freq[i]) return i;      // 🍀 Found a lucky one! This number (i) appears exactly i times!

        return -1;                              // 💔 Aww, no lucky numbers this time. Returning -1.
    }
}
```

### 💡 Approach 2: 2 Methods: QuickSort(O(nLogn)) <-- Slower and CountSort(O(n+k))<--Faster — [`Solution1394_FindLuckyIntegerInAnArray_Approach2.java`](./Solution1394_FindLuckyIntegerInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution1394_FindLuckyIntegerInAnArray_Approach2 {
    public int findLucky(int[] arr) {
/* Method 1: Quick Sort

        Arrays.sort(arr);
        int curr = 0, count = 0;

        for(int i=arr.length-1;i>=0;i--){
            if(i == arr.length-1){
                curr = arr[i];
                count = 1;
            } else {
                if(arr[i] != curr){
                    if(count == curr)return count;
                    curr = arr[i];
                    count = 1;
                } else count++;
            }

            System.out.println(curr + " " + count);
        }
        
        if(count == curr)return count;

        return -1;
        */

/* Method 2: Counting Sort
        if(arr == null || arr.length == 0)return -1;

        int[]freq = new int[501];
        int max = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            freq[arr[i]]++;
            max = Math.max(max, arr[i]);
        }

        for(int i = max;i>=1;i--){
            if(freq[i] == i)return i;
        }

        return -1;
*/
    }
}
```

### 💡 Approach 3: Optimal Using Only Arrays || Begineer Friendly || JAVA by Mkarthick — [`Solution1394_FindLuckyIntegerInAnArray_Approach3.java`](./Solution1394_FindLuckyIntegerInAnArray_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

To find a "lucky" number, we need to count how many times each number appears in the array.
If a number appears exactly the same number of times as its own value, then it's considered a lucky number.

Since the values in the array range from 1 to 500, we can use a fixed-size array instead of a HashMap to store frequencies.
Once the frequencies are calculated, we just need to search for the largest number `x` such that `frequency[x] == x`.

---

**⚙️ Approach**

1. Initialize an array `freq` of size 501 to count the occurrences of each number in the input array.
2. Iterate through the input array and increment `freq[num]` for each number `num`.
3. Loop backward from 500 to 1:
   - If `freq[i] == i`, then `i` is a lucky number.
   - Return `i` immediately (we go from high to low to ensure the largest is returned first).
4. If no such number is found, return `-1`.

---
**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-lucky-integer-in-an-array/solutions/6921892/)_

```java
import java.util.*;

public class Solution1394_FindLuckyIntegerInAnArray_Approach3 {
    public int findLucky(int[] arr) {
        int[] output = new int[501];
        for( int value : arr ){
            output[value] += 1;
        }
        for( int i = 500; i > 0; i-- ){
            if( output[i] == i ){
                return i;
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1394_FindLuckyIntegerInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1394_find_lucky_integer_in_an_array/java/Solution1394_FindLuckyIntegerInAnArray_Approach1Test.java)
- [`Solution1394_FindLuckyIntegerInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1394_find_lucky_integer_in_an_array/java/Solution1394_FindLuckyIntegerInAnArray_Approach2Test.java)
- [`Solution1394_FindLuckyIntegerInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1394_find_lucky_integer_in_an_array/java/Solution1394_FindLuckyIntegerInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
