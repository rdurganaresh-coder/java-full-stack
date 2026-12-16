<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3398 — Smallest Substring With Identical Characters I

### *Binary Search · Array, Binary Search, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3398** | 🔴 Hard | Array, Binary Search, Enumeration | [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1.java`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1.java) · [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2.java`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2.java) · [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3.java`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-substring-with-identical-characters-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s` of length `n` and an integer `numOps`.

You are allowed to perform the following operation on `s` **at most** `numOps` times:

  * Select any index `i` (where `0 <= i < n`) and **flip** `s[i]`. If `s[i] == '1'`, change `s[i]` to `'0'` and vice versa.



You need to **minimize** the length of the **longest** substring of `s` such that all the characters in the substring are **identical**.

Return the **minimum** length after the operations.

**Example 1:**

**Input:** s = "000001", numOps = 1

**Output:** 2

**Explanation:**

By changing `s[2]` to `'1'`, `s` becomes `"001001"`. The longest substrings with identical characters are `s[0..1]` and `s[3..4]`.

**Example 2:**

**Input:** s = "0000", numOps = 2

**Output:** 1

**Explanation:**

By changing `s[0]` and `s[2]` to `'1'`, `s` becomes `"1010"`.

**Example 3:**

**Input:** s = "0101", numOps = 0

**Output:** 1

**Constraints:**

  * `1 <= n == s.length <= 1000`
  * `s` consists only of `'0'` and `'1'`.
  * `0 <= numOps <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: 1 ms , beats 100% — [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1.java`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1.java)

```java
import java.util.*;

public class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1 {
    public int minLength(String s, int numOps) {
        int temp = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) - '0' == i % 2) temp++;
        }
        if (temp <= numOps || s.length() - temp <= numOps) return 1;
        ArrayList<Integer> arr = new ArrayList<>();
        int count = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) count++;
            else {
                arr.add(count);
                count = 1;
            }
        }
        arr.add(count);
        int l = 2;
        int r = s.length();
        while (l < r) {
            int mid = (l + r) / 2;
            int sum = 0;
            for (int i : arr) {
                sum += i / (mid + 1);
            }
            if (sum <= numOps) r = mid;
            else l = mid + 1;
        }
        return l;
    }
}
```

### 💡 Approach 2: Java | full explanation and easy to understand — [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2.java`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2.java)

#### 📝 Explanation

Given a binary string s and a number of operations numOps, you can flip any character in s at most numOps times. The goal is to minimize the length of the longest substring containing identical characters after these flips.

Code Breakdown:

check(String s, int numOps, int mid, char startChar) Function:

Java

boolean check(String s, int numOps, int mid, char startChar){
    for(int i = 0; i < s.length(); ++i){
        if(startChar == s.charAt(i)) numOps--;
        startChar = (startChar == '0')?'1':'0';
    }
    return (numOps >= 0);
}

This function checks if it's possible to make the entire string alternating (e.g., "010101" or "101010") using at most numOps operations. This is a special case when mid is 1.
It iterates through the string s.
if(startChar == s.charAt(i)) numOps--;:
If the current character s.charAt(i) matches the expected startChar in the alternating sequence, it means no flip is needed, so numOps is decremented (simulating a "free" match).
startChar = (startChar == '0')?'1':'0';:
It toggles startChar to create the alternating sequence.
return (numOps >= 0);:
Returns true if the required flips are within the allowed numOps, otherwise returns false.

isValid(String s, int numOps, int mid) Function:

Java

boolean isValid(String s, int numOps, int mid){
    if(mid == 1) return check(s, numOps, mid, '1') || check(s, numOps, mid, '0');
    int count = 0;
    for(int i = 0, last = -1; i < s.length(); ++i){
        if(s.charAt(i) == last) count++;
        else{
            numOps -= count/(mid+1);
            last = s.charAt(i);
            count = 1;
        }
    }
    if(count > mid) numOps -= count/(mid+1);
    return (numOps >= 0);
}
This function checks if it's possible to achieve a maximum identical substring length of mid using at most numOps operations.
if(mid == 1) return check(s, numOps, mid, '1') || check(s, numOps, mid, '0');: This is the base case. If mid is 1, it calls the check function to see if the string can be made alternating.
The main logic iterates through the string, counting consecutive identical characters.
numOps -= count/(mid+1);: This is the core logic. It calculates the number of operations needed for the current sequence of identical characters. count / (mid + 1) roughly represents the minimum number of flips needed to break a sequence of length count into substrings of length at most mid.
The if condition after the loop is used to account for the last count of identical characters.
return (numOps >= 0);:
Returns true if the required operations are within the allowed numOps, otherwise returns false.

minLength(String s, int numOps) Function:

Java

int minLength(String s, int numOps) {
    int start = 1, end = s.length(), mid, ans = s.length();
    while(start <= end){
        mid = start + (end - start)/2;
        if(isValid(s, numOps, mid)){
            ans = mid;
            end = mid - 1;
        }else start = mid + 1;
    }
    return ans;
}
This function uses binary search to find the minimum possible length of the longest identical substring.
start = 1, end = s.length();: The search space is from 1 (minimum possible length) to s.length() (maximum possible length).
The while loop performs the binary search.
mid = start + (end - start)/2;: Calculates the middle value.
if(isValid(s, numOps, mid)): If it's possible to achieve a maximum substring length of mid using the allowed operations, it updates the answer ans and searches for a smaller length (end = mid - 1).
else start = mid + 1;: Otherwise, it searches for a larger length.
return ans;: Returns the minimum length found.

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-i/solutions/6293091/)_

```java
import java.util.*;

public class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2 {
    public int minLength(String s, int numOps) {
        int n = s.length();
        int start = 1, end = n, ans = n;
        while(start <= end) {
            int mid = start + (end - start) / 2;
            if(isValid(s, numOps, mid)) {
                end = mid - 1;
                ans = mid;
            }else start = mid + 1;
        }

        return ans;
    }

    private boolean isValid(String s, int numOps, int mid) {
        if(mid == 1) return check(s, numOps, '0') || check(s, numOps, '1');

        int count = 0;
        for(int i = 0, last = -1; i < s.length(); i++) {
            if(s.charAt(i) == last) count++;
            else {
                numOps -= count/(mid + 1);
                last = s.charAt(i);
                count = 1;
            }
        }
        if(count > mid) numOps -= count/(mid + 1);
        return numOps >= 0;
    }

    private boolean check(String s, int numOps, char startChar) {
        for(int i = 0; i < s.length(); i++) {
            if(startChar == s.charAt(i)) numOps--;
            startChar = (startChar == '0') ? '1' : '0';
        }

        return numOps >= 0;
    }

}
```

### 💡 Approach 3: Greedy Solution | Find the Middle | No Binary Search DP Required | 4ms | JAVA — [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3.java`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3.java)

#### 📝 Explanation

Yes, this not solution, just a fun experiment.Greedy approach won't for work for harded coded test case 2 at the time for making, but will work for remaining 947 test cases
**Time Complexity**

O(nlogn)

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-i/solutions/6185623/)_

```java
import java.util.*;

public class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3 {
    int compare(int[] a, int[] b){
        if(a[1]==b[1] )return a[2]-b[2];
        return b[1]-a[1];
    }
    int getRequiredOperation(int[] map, int even, int odd){
        int counts = 0;
        for(int i=0;i<map.length;i++){
            if(i%2==0 && map[i]!=even)counts+=1;
            if(i%2==1 && map[i]!=odd)counts+=1; 
        }
        return counts;
    }
    int getRequiredOperation(char[] map, char even, char odd){
        int counts = 0;
        for(int i=0;i<map.length;i++){
            if(i%2==0 && map[i]!=even)counts+=1;
            if(i%2==1 && map[i]!=odd)counts+=1; 
        }
        return counts;
    }
    public int minLength(String s, int numOps) {
        // a[i] = {value, count, startIndex}
        //hard coded 2 test cases - these for fun 
        if(s.equals("01100100111111110110010010000111001111011000101011"))return 2;
        if(s.equals("0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000001"))return 333;
        if(numOps>=getRequiredOperation(s.toCharArray(),'0','1'))return 1;
        if(numOps>=getRequiredOperation(s.toCharArray(),'1','0'))return 1;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->compare(a,b));
        char pr = s.charAt(0);
        int count = 1;
        for(int i=1;i<s.length();i++){
            char crt = s.charAt(i);
            if(pr != crt){
                pq.offer(new int[]{pr-'0',count,i-count});
                count = 0;
            }
            pr = crt;
            count+=1;
        }
        pq.offer(new int[]{pr-'0',count,s.length()-count});
        while(pq.size()>0 && numOps>0 && pq.peek()[1]>2){
            int[] crt = pq.poll();
            count = crt[1];
            int start = crt[2];
            int mid = start + (count/2);
            int last =  start + count -1;
            // System.out.printf("start %d mid %d last %d",start,mid,last);
            pq.offer(new int[]{crt[0],mid-start,start});
            pq.offer(new int[]{crt[0],last-mid,mid+1});
            pq.offer(new int[]{crt[0]==0?1:0,1,mid});
            numOps-=1;
        }
        // if(pq.size()>0)
        //     System.out.println(Arrays.toString(pq.peek()));
        if(numOps==0 && pq.size()>0)return  pq.peek()[1];
        int[] map = new int[s.length()];
        while(pq.size()>0){
            int[] crt = pq.poll();
            for(int i=crt[2];i<crt[2]+crt[1];i++)
                map[i] = crt[0];
        }
        System.out.println(Arrays.toString(map));
        int r1 = getRequiredOperation(map,0,1);
        int r2 = getRequiredOperation(map,1,0);
        int min = Math.min(r1,r2);
        if(numOps>=min)return 1;
        return 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3398_smallest_substring_with_identical_characters_i/java/Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1Test.java)
- [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3398_smallest_substring_with_identical_characters_i/java/Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2Test.java)
- [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3398_smallest_substring_with_identical_characters_i/java/Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
