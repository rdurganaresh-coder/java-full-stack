<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #949 — Largest Time for Given Digits

### *Backtracking · Array, String, Backtracking, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#949** | 🟡 Medium | Array, String, Backtracking, Enumeration | [`Solution0949_LargestTimeForGivenDigits_Approach1.java`](./Solution0949_LargestTimeForGivenDigits_Approach1.java) · [`Solution0949_LargestTimeForGivenDigits_Approach2.java`](./Solution0949_LargestTimeForGivenDigits_Approach2.java) | [Open Problem](https://leetcode.com/problems/largest-time-for-given-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `arr` of 4 digits, find the latest 24-hour time that can be made using each digit **exactly once**.

24-hour times are formatted as `"HH:MM"`, where `HH` is between `00` and `23`, and `MM` is between `00` and `59`. The earliest 24-hour time is `00:00`, and the latest is `23:59`.

Return _the latest 24-hour time in`"HH:MM"` format_. If no valid time can be made, return an empty string.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,4]
    **Output:** "23:41"
    **Explanation:** The valid 24-hour times are "12:34", "12:43", "13:24", "13:42", "14:23", "14:32", "21:34", "21:43", "23:14", and "23:41". Of these times, "23:41" is the latest.
    

**Example 2:**
    
    
    **Input:** arr = [5,5,5,5]
    **Output:** ""
    **Explanation:** There are no valid 24-hour times as "55:55" is not valid.
    

**Constraints:**

  * `arr.length == 4`
  * `0 <= arr[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Solution - No Permutations - No Recursion - Simple Conditional Logic — [`Solution0949_LargestTimeForGivenDigits_Approach1.java`](./Solution0949_LargestTimeForGivenDigits_Approach1.java)

#### 📝 Explanation

**Intuition**

No Permutations / Inbuilt libraries used
No Recursion
5 Independent For Loops
Simple Conditional Logic based solution

_Explanation source: [original post](https://leetcode.com/problems/largest-time-for-given-digits/solutions/7136466/)_

```java
import java.util.*;

public class Solution0949_LargestTimeForGivenDigits_Approach1 {
    public String largestTimeFromDigits(int[] arr) {

        HashMap<Integer, Integer> hmap = new HashMap<>();
        for(int i=0; i<arr.length; i++) {
            hmap.put(arr[i], hmap.getOrDefault(arr[i], 0)+1);
        }

        String ans = "";
        
        // solve last most digit -- only valid are 2, 1, 0
        for(int i=2; i>=0 ;i--) {
            if(hmap.containsKey(i)) {
                ans = ans + Integer.toString(i);
                hmap.put(i, hmap.get(i)-1);
                break;
            }
        }
        if(ans.length() == 0) {
            return "";
        }

        // solve second last most digit -- if 1st digit is 2, then 3,2,1,0 are valid
        //                              -- if 1st digit is 1/0, then all 9 to 0 are valid
        for(int i=9; i>=0 ;i--) {
            if(Integer.parseInt(ans) == 2 && i>3) {
                continue;
            }
            if(hmap.containsKey(i) && hmap.get(i) > 0) {
                ans = ans + Integer.toString(i);
                hmap.put(i, hmap.get(i)-1);
                break;
            }
        }
        if(ans.length() < 2) {
            return "";
        }
        ans = ans + ":";

        // solve third last most digit -- only valid are 5,4,3,2,1,0
        for(int i=5; i>=0 ;i-- ) {
            if(hmap.containsKey(i) && hmap.get(i) > 0) {
                ans = ans + Integer.toString(i);
                hmap.put(i, hmap.get(i)-1);
                break;
            }
        }
        
        if(ans.length() < 4) {
            // both remaining numbers are > 5, so we can see if we can move this number to hours 2nd digit as this have larger range (only if the first digit is 2)
            // we should also check the 2nd digit of hours is not 2 or 3, because (26-29) and (36-39) are invalid
            if(ans.charAt(0) == '2' && (ans.charAt(1) == '1' || ans.charAt(1) == '0')) {
                for(int i=9; i>=6; i--) {
                    if(hmap.containsKey(i) && hmap.get(i) > 0) {
                        ans = ans.charAt(1) + Integer.toString(i) + ":" + ans.charAt(0);
                        hmap.put(i, hmap.get(i)-1);
                        break;
                    }
                }
            } else
                return "";
        }

        // solve fourth last most digit -- all digits are valid
        for(int i=9; i>=0 ;i-- ) {
           
            if(hmap.containsKey(i) && hmap.get(i) > 0) {
                ans = ans + Integer.toString(i);
                hmap.put(i, hmap.get(i)-1);
                break;
            }
        }
        
        if(ans.length() < 5) {
            return "";
        }

        return ans;


        
    }
}
```

### 💡 Approach 2: 100% efficient solution — [`Solution0949_LargestTimeForGivenDigits_Approach2.java`](./Solution0949_LargestTimeForGivenDigits_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-time-for-given-digits/solutions/7135437/)_

```java
import java.util.*;

public class Solution0949_LargestTimeForGivenDigits_Approach2 {
    private boolean rearrange(int maxValue,int index,int[] a){
        int max = -1;
		
        for(int i = index; i<a.length;i++) if(a[i]<=maxValue && (max==-1 || a[max]<a[i])) max = i;
        if(max==-1) return false;

        int temp = a[max];
        a[max] = a[index];
        a[index] = temp;
        return true;
    }
    public String largestTimeFromDigits(int[] a) {
        boolean res = (rearrange(2,0,a) && (a[0]==2 ? rearrange(3,1,a) : rearrange(9,1,a)) && rearrange(5,2,a) && rearrange(9,3,a)) || (rearrange(1,0,a) && rearrange(9,1,a) && rearrange(5,2,a) && rearrange(9,3,a));
        
        StringBuilder sb = new StringBuilder();
        
        if(!res) return sb.toString();
        
        return sb.append(String.valueOf(a[0]))
          .append(String.valueOf(a[1]))
          .append(':')
          .append(String.valueOf(a[2]))
          .append(String.valueOf(a[3])).toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0949_LargestTimeForGivenDigits_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0949_largest_time_for_given_digits/java/Solution0949_LargestTimeForGivenDigits_Approach1Test.java)
- [`Solution0949_LargestTimeForGivenDigits_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0949_largest_time_for_given_digits/java/Solution0949_LargestTimeForGivenDigits_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
