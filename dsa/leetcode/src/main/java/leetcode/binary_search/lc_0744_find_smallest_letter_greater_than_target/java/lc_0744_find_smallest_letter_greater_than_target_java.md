<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #744 — Find Smallest Letter Greater Than Target

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#744** | 🟢 Easy | Array, Binary Search | [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach1.java`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach1.java) · [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach2.java`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach2.java) · [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach3.java`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-smallest-letter-greater-than-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of characters `letters` that is sorted in **non-decreasing order** , and a character `target`. There are **at least two different** characters in `letters`.

Return _the smallest character in_`letters` _that is lexicographically greater than_`target`. If such a character does not exist, return the first character in `letters`.

**Example 1:**
    
    
    **Input:** letters = ["c","f","j"], target = "a"
    **Output:** "c"
    **Explanation:** The smallest character that is lexicographically greater than 'a' in letters is 'c'.
    

**Example 2:**
    
    
    **Input:** letters = ["c","f","j"], target = "c"
    **Output:** "f"
    **Explanation:** The smallest character that is lexicographically greater than 'c' in letters is 'f'.
    

**Example 3:**
    
    
    **Input:** letters = ["x","x","y","y"], target = "z"
    **Output:** "x"
    **Explanation:** There are no characters in letters that is lexicographically greater than 'z' so we return letters[0].
    

**Constraints:**

  * `2 <= letters.length <= 10^4`
  * `letters[i]` is a lowercase English letter.
  * `letters` is sorted in **non-decreasing** order.
  * `letters` contains at least two different characters.
  * `target` is a lowercase English letter.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution | Beats 100% | Time: O(n) — [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach1.java`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach1.java)

```java
import java.util.*;

public class Solution0744_FindSmallestLetterGreaterThanTarget_Approach1 {
    public char nextGreatestLetter(char[] letters, char target) {
        char res = letters[0];
        boolean flag = false;

        for(char ch : letters){
            if(!flag){
                if(ch > target){
                    res = ch;
                    flag = !flag;
                }
            } else {
                if(ch > target && ch < res)res = ch;
            }
        }

        return res;
    }
}
```

### 💡 Approach 2: simple explanation — [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach2.java`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It finds the smallest letter in the sorted array letters that is strictly greater than the given target letter. If no such letter exists meaning all letters are less than or equal to target, it returns the first letter in the array .

**Approach**

<!-- Describe your approach to solving the problem. -->
You have a list of letters sorted in order. You want to find the smallest letter that is bigger than a given letter called target.

The way the code works is:

It looks in the middle of the list.

If the middle letter is bigger than target, it remembers this letter and then looks to the left side to see if there’s a smaller letter that is still bigger than target.

If the middle letter is not bigger, it looks to the right side.

It keeps doing this until it can’t search anymore.

If it found a letter bigger than target, it returns that letter.

If it didn’t find any bigger letter, it returns the first letter in the list.

**Complexity**

- Time complexity:uses binary search, which divides the search space in half every step.
So, the time complexity is O(log n), where n is the length of the letters array.

- Space complexity:  space complexity is O(1) constant space
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-smallest-letter-greater-than-target/solutions/6985721/)_

```java
import java.util.*;

public class Solution0744_FindSmallestLetterGreaterThanTarget_Approach2 {
    public char nextGreatestLetter(char[] letters, char target) {
        int low=0, high=letters.length -1;
        int mid;
        int pos=-1;
        while(low<=high)
        {
            mid = (low+high)/2;
            if(letters[mid]>target)
            {
                pos=mid;
                high = mid-1;
            }
            else
            {
                low=mid+1;
            }
        }
      return pos == -1 ? letters[0] : letters[pos];

    }
}
```

### 💡 Approach 3: Linear & Binary Approach+Simulation | Beats 100% — [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach3.java`](./Solution0744_FindSmallestLetterGreaterThanTarget_Approach3.java)

#### 📝 Explanation

**Intuition**

The core intuition behind the problem relies on the **sorted property** of the input array:
1. **Sorted Order**: Because the characters are already arranged from smallest to largest (non-decreasing), we don't need to search randomly.
2. **First Match Wins**: The moment we encounter a character that is strictly greater than the `target`, we know it is the smallest valid candidate. We don't need to check any further elements because any subsequent character will be equal to or larger than the one we just found.
3. **Circular Wrap-around**: If we check every character and none are greater than the `target`, it implies the `target` is the "largest" (or equal to the largest) in the sequence. In this specific circular scenario, the answer defaults to the first element (the smallest in the array).

**Note : We can optimise the solution by using Binary Search but since the constraints are small in this problem, it won't make much difference. Alhough, I have provided the Binary Search solution as well**

---

**Code : Linear Search**

---

**Code: Binary Search**

---

**Complexity Analysis**

* Time Complexity: $O(N)$ in Linear Search, $O(logN)$ in Binary Search

* Space Complexity: $O(1)$

**Note: For the Linear Search Solution , we are getting more optimisation in space because we dont have to create even the left and right pointer.**

_Explanation source: [original post](https://leetcode.com/problems/find-smallest-letter-greater-than-target/solutions/7538289/)_

```java
import java.util.*;

public class Solution0744_FindSmallestLetterGreaterThanTarget_Approach3 {
    public char nextGreatestLetter(char[] letters, char target) {
        for (char letter : letters) {
            if (letter > target) {
                return letter;
            }
        }
        return letters[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0744_find_smallest_letter_greater_than_target/java/Solution0744_FindSmallestLetterGreaterThanTarget_Approach1Test.java)
- [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0744_find_smallest_letter_greater_than_target/java/Solution0744_FindSmallestLetterGreaterThanTarget_Approach2Test.java)
- [`Solution0744_FindSmallestLetterGreaterThanTarget_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0744_find_smallest_letter_greater_than_target/java/Solution0744_FindSmallestLetterGreaterThanTarget_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
