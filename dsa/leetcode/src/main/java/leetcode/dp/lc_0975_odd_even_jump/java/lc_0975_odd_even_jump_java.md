<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #975 — Odd Even Jump

### *Dynamic Programming · Array, Dynamic Programming, Stack, Sorting, Monotonic Stack, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#975** | 🔴 Hard | Array, Dynamic Programming, Stack, Sorting, Monotonic Stack, Ordered Set | [`Solution0975_OddEvenJump.java`](./Solution0975_OddEvenJump.java) | [Open Problem](https://leetcode.com/problems/odd-even-jump/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `arr`. From some starting index, you can make a series of jumps. The (1^st, 3^rd, 5^th, ...) jumps in the series are called **odd-numbered jumps** , and the (2^nd, 4^th, 6^th, ...) jumps in the series are called **even-numbered jumps**. Note that the **jumps** are numbered, not the indices.

You may jump forward from index `i` to index `j` (with `i < j`) in the following way:

  * During **odd-numbered jumps** (i.e., jumps 1, 3, 5, ...), you jump to the index `j` such that `arr[i] <= arr[j]` and `arr[j]` is the smallest possible value. If there are multiple such indices `j`, you can only jump to the **smallest** such index `j`.
  * During **even-numbered jumps** (i.e., jumps 2, 4, 6, ...), you jump to the index `j` such that `arr[i] >= arr[j]` and `arr[j]` is the largest possible value. If there are multiple such indices `j`, you can only jump to the **smallest** such index `j`.
  * It may be the case that for some index `i`, there are no legal jumps.



A starting index is **good** if, starting from that index, you can reach the end of the array (index `arr.length - 1`) by jumping some number of times (possibly 0 or more than once).

Return _the number of**good** starting indices_.

**Example 1:**
    
    
    **Input:** arr = [10,13,12,14,15]
    **Output:** 2
    **Explanation:** 
    From starting index i = 0, we can make our 1st jump to i = 2 (since arr[2] is the smallest among arr[1], arr[2], arr[3], arr[4] that is greater or equal to arr[0]), then we cannot jump any more.
    From starting index i = 1 and i = 2, we can make our 1st jump to i = 3, then we cannot jump any more.
    From starting index i = 3, we can make our 1st jump to i = 4, so we have reached the end.
    From starting index i = 4, we have reached the end already.
    In total, there are 2 different starting indices i = 3 and i = 4, where we can reach the end with some number of
    jumps.
    

**Example 2:**
    
    
    **Input:** arr = [2,3,1,1,4]
    **Output:** 3
    **Explanation:** 
    From starting index i = 0, we make jumps to i = 1, i = 2, i = 3:
    During our 1st jump (odd-numbered), we first jump to i = 1 because arr[1] is the smallest value in [arr[1], arr[2], arr[3], arr[4]] that is greater than or equal to arr[0].
    During our 2nd jump (even-numbered), we jump from i = 1 to i = 2 because arr[2] is the largest value in [arr[2], arr[3], arr[4]] that is less than or equal to arr[1]. arr[3] is also the largest value, but 2 is a smaller index, so we can only jump to i = 2 and not i = 3
    During our 3rd jump (odd-numbered), we jump from i = 2 to i = 3 because arr[3] is the smallest value in [arr[3], arr[4]] that is greater than or equal to arr[2].
    We can't jump from i = 3 to i = 4, so the starting index i = 0 is not good.
    In a similar manner, we can deduce that:
    From starting index i = 1, we jump to i = 4, so we reach the end.
    From starting index i = 2, we jump to i = 3, and then we can't jump anymore.
    From starting index i = 3, we jump to i = 4, so we reach the end.
    From starting index i = 4, we are already at the end.
    In total, there are 3 different starting indices i = 1, i = 3, and i = 4, where we can reach the end with some
    number of jumps.
    

**Example 3:**
    
    
    **Input:** arr = [5,1,3,4,2]
    **Output:** 3
    **Explanation:** We can reach the end from starting indices 1, 2, and 4.
    

**Constraints:**

  * `1 <= arr.length <= 2 * 10^4`
  * `0 <= arr[i] < 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: भोजपुरी | JAVA | 68 ms Beats 56.53% | Easy Understanding — [`Solution0975_OddEvenJump.java`](./Solution0975_OddEvenJump.java)

#### 📝 Explanation

**Intuition**

<!-- समस्या के हल करे के पहिला सोचना -->
इस समस्या में, हम देखतानी कि कइसे **odd (विषम) jump** आ **even (सम (even) jump** के सहारे अंतिम index तक पहुँचल जा सकेला। अगर odd jump से last index तक पहुँचल जा सकेला, त ऊ index **good index** होई।

हमके एखातिर हर index से शुरू करके जाँच करे के पड़ी कि odd jump से चलके ऊ अंतिम index तक पहुँच सकेला कि नाहीं।

**Approach**

<!-- समस्या के हल करे के तरीका -->
1. हम एक **TreeMap (ट्रीमैप)** इस्तेमाल करब, जइसे कि हम जल्दी से **ceiling (ऊपर के सबसे नजदीकी value)** और **floor (नीचे के सबसे नजदीकी value)** निकाल सकीला।
2. ट्रीमैप के सहारे हर index पर valid moves (valid jumps) store करब:
   - Odd jumps खातिर **ceiling value** के खोजब।
   - Even jumps खातिर **floor value** के खोजब।
3. हम **memoization (सहेजे के तरीका)** उपयोग करब, जइसे कि अगर कवनो index से पहले से check कइले बानी, त फेर से calculate ना करे के पड़ी।
4. हर index से odd jump से start करके check करब कि ऊ अंतिम index तक पहुँचल जा सकेला कि नाहीं।

**Complexity**

- **Time complexity (समय जटिलता)**: $$O(n \log n)$$, काहेकि हम हर index पर **TreeMap operations (ट्रीमैप ऑपरेशन)** कर रहल बानी, जे **log(n)** समय लेला।
- **Space complexity (स्थान जटिलता)**: $$O(n)$$, काहेकि हम extra arrays और **TreeMap** इस्तेमाल कर रहल बानी।

_Explanation source: [original post](https://leetcode.com/problems/odd-even-jump/solutions/6515816/)_

```java
import java.util.*;

public class Solution0975_OddEvenJump {
    int[][] validMoves; // हर index से valid odd और even jump store करे के बा
    int arrSize;
    Boolean[][] foundSolution; // Memoization खातिर array
    
    public int oddEvenJumps(int[] arr) {
        validMoves = new int[arr.length][2]; // 0=even, 1=odd
        arrSize = arr.length;
        
        // Value और index के store करे के लिए TreeMap इस्तेमाल हो रहल बा
        TreeMap<Integer, Integer> valueIndexMap = new TreeMap<>();
        
        // पीछे से iterate करके valid moves store करे के बा
        for(int ind = arr.length - 1; ind > -1; ind--) {
            // Even jump (सम jump) के लिए floor value खोजतानी (arr[i] से छोट value में से सबसे बड़)
            Map.Entry<Integer, Integer> floorValueIndexMap = valueIndexMap.floorEntry(arr[ind]);
            validMoves[ind][0] = floorValueIndexMap == null ? -1 : floorValueIndexMap.getValue();

            // Odd jump (विषम jump) के लिए ceiling value खोजतानी (arr[i] से बड़ value में से सबसे छोट)
            Map.Entry<Integer, Integer> ceilingValueIndexMap = valueIndexMap.ceilingEntry(arr[ind]);
            validMoves[ind][1] = ceilingValueIndexMap == null ? -1 : ceilingValueIndexMap.getValue();
            
            // Current value के TreeMap में डाल रहल बानी
            valueIndexMap.put(arr[ind], ind);
        }
        
        foundSolution = new Boolean[arrSize][2]; // Memoization array initialize हो रहल बा
        int totalCount = 0;
        
        // हर index से odd jump से start करके check कर रहल बानी
        for(int ind = 0; ind < arr.length; ind++) {
            if(isGoodIndex(ind, 1)) // Odd jump से शुरुआत
                totalCount++;
        }
        
        return totalCount;
    }

    private boolean isGoodIndex(int index, int jumpType) {
        // Base case: अगर last index तक पहुँच गइल, त true return करी
        if(index == arrSize - 1) {
            return true;
        }
        
        // अगर answer पहले से store बा, त direct return करी
        if(foundSolution[index][jumpType] != null)
            return foundSolution[index][jumpType];

        // अगर jump करे के option ना मिले, त false return करी
        if(validMoves[index][jumpType] == -1) {
            foundSolution[index][jumpType] = false;
            return false;
        }

        // Recursive call: अगला index पर उल्टा jumpType से check करी
        // अगर अभी odd jump (1,3,5..) बा त अगले index पर even jump (2,4,6..) करी
        // अगर अभी even jump बा त अगले index पर odd jump करी
        foundSolution[index][jumpType] = 
            isGoodIndex(validMoves[index][jumpType], jumpType == 0 ? 1 : 0);
        return foundSolution[index][jumpType];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0975_OddEvenJumpTest.java`](../../../../../../test/java/leetcode/dp/lc_0975_odd_even_jump/java/Solution0975_OddEvenJumpTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
