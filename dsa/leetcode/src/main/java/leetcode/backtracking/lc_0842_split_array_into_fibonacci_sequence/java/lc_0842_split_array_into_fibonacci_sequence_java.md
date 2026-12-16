<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #842 — Split Array into Fibonacci Sequence

### *Backtracking · String, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#842** | 🟡 Medium | String, Backtracking | [`Solution0842_SplitArrayIntoFibonacciSequence.java`](./Solution0842_SplitArrayIntoFibonacciSequence.java) | [Open Problem](https://leetcode.com/problems/split-array-into-fibonacci-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string of digits `num`, such as `"123456579"`. We can split it into a Fibonacci-like sequence `[123, 456, 579]`.

Formally, a **Fibonacci-like** sequence is a list `f` of non-negative integers such that:

  * `0 <= f[i] < 2^31`, (that is, each integer fits in a **32-bit** signed integer type),
  * `f.length >= 3`, and
  * `f[i] + f[i + 1] == f[i + 2]` for all `0 <= i < f.length - 2`.



Note that when splitting the string into pieces, each piece must not have extra leading zeroes, except if the piece is the number `0` itself.

Return any Fibonacci-like sequence split from `num`, or return `[]` if it cannot be done.

**Example 1:**
    
    
    **Input:** num = "1101111"
    **Output:** [11,0,11,11]
    **Explanation:** The output [110, 1, 111] would also be accepted.
    

**Example 2:**
    
    
    **Input:** num = "112358130"
    **Output:** []
    **Explanation:** The task is impossible.
    

**Example 3:**
    
    
    **Input:** num = "0123"
    **Output:** []
    **Explanation:** Leading zeroes are not allowed, so "01", "2", "3" is not valid.
    

**Constraints:**

  * `1 <= num.length <= 200`
  * `num` contains only digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0842_SplitArrayIntoFibonacciSequence.java`](./Solution0842_SplitArrayIntoFibonacciSequence.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

```
class Solution {
    List<Integer> list=new ArrayList<>();
    public List<Integer> splitIntoFibonacci(String num) {

        if(backtrack(num,0)) return list;
        else return new ArrayList();

    }
    boolean backtrack(String num,int index){
        if(index==num.length()) return list.size()>2;

        int n=0;
        for(int i=index;i<num.length();i++){
            n=n*10+(num.charAt(i)-\'0\');
            if(n<0) return false;
            if(list.size()<2 || list.get(list.size()-1)+list.get(list.size()-2)==n){
                list.add(n);
                if(backtrack(num,i+1)) return true;
            list.remove(list.size()-1);
            }

            if(i==index && num.charAt(i)==\'0\') return false;
        }
        return false;
    }

}

_Explanation source: [original post](https://leetcode.com/problems/split-array-into-fibonacci-sequence/solutions/1253064/)_

```java
import java.util.*;

public class Solution0842_SplitArrayIntoFibonacciSequence {
    public List<Integer> splitIntoFibonacci(String S) {
        int N = S.length();
        for (int i = 0; i < Math.min(10, N); ++i) {
            if (S.charAt(0) == '0' && i > 0) break;
            long a = Long.valueOf(S.substring(0, i+1));
            if (a >= Integer.MAX_VALUE) break;

            search: for (int j = i+1; j < Math.min(i+10, N); ++j) {
                if (S.charAt(i+1) == '0' && j > i+1) break;
                long b = Long.valueOf(S.substring(i+1, j+1));
                if (b >= Integer.MAX_VALUE) break;

                List<Integer> fib = new ArrayList();
                fib.add((int) a);
                fib.add((int) b);

                int k = j + 1;
                while (k < N) {
                    long nxt = fib.get(fib.size() - 2) + fib.get(fib.size() - 1);
                    String nxtS = String.valueOf(nxt);

                    if (nxt <= Integer.MAX_VALUE && S.substring(k).startsWith(nxtS)) {
                        k += nxtS.length();
                        fib.add((int) nxt);
                    }
                    else continue search;
                }
                if (fib.size() >= 3) return fib;
            }
        }

        return new ArrayList<Integer>();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0842_SplitArrayIntoFibonacciSequenceTest.java`](../../../../../../test/java/leetcode/backtracking/lc_0842_split_array_into_fibonacci_sequence/java/Solution0842_SplitArrayIntoFibonacciSequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
