<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2232 — Minimize Result by Adding Parentheses to Expression

### *Strings · String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2232** | 🟡 Medium | String, Enumeration | [`Solution2232_MinimizeResultByAddingParenthesesToExpression.java`](./Solution2232_MinimizeResultByAddingParenthesesToExpression.java) | [Open Problem](https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `expression` of the form `"<num1>+<num2>"` where `<num1>` and `<num2>` represent positive integers.

Add a pair of parentheses to `expression` such that after the addition of parentheses, `expression` is a **valid** mathematical expression and evaluates to the **smallest** possible value. The left parenthesis **must** be added to the left of `'+'` and the right parenthesis **must** be added to the right of `'+'`.

Return `expression` _after adding a pair of parentheses such that_`expression` _evaluates to the**smallest** possible value._ If there are multiple answers that yield the same result, return any of them.

The input has been generated such that the original value of `expression`, and the value of `expression` after adding any pair of parentheses that meets the requirements fits within a signed 32-bit integer.

**Example 1:**
    
    
    **Input:** expression = "247+38"
    **Output:** "2(47+38)"
    **Explanation:** The expression evaluates to 2 * (47 + 38) = 2 * 85 = 170.
    Note that "2(4)7+38" is invalid because the right parenthesis must be to the right of the '+'.
    It can be shown that 170 is the smallest possible value.
    

**Example 2:**
    
    
    **Input:** expression = "12+34"
    **Output:** "1(2+3)4"
    **Explanation:** The expression evaluates to 1 * (2 + 3) * 4 = 1 * 5 * 4 = 20.
    

**Example 3:**
    
    
    **Input:** expression = "999+999"
    **Output:** "(999+999)"
    **Explanation:** The expression evaluates to 999 + 999 = 1998.
    

**Constraints:**

  * `3 <= expression.length <= 10`
  * `expression` consists of digits from `'1'` to `'9'` and `'+'`.
  * `expression` starts and ends with digits.
  * `expression` contains exactly one `'+'`.
  * The original value of `expression`, and the value of `expression` after adding any pair of parentheses that meets the requirements fits within a signed 32-bit integer.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2232_MinimizeResultByAddingParenthesesToExpression.java`](./Solution2232_MinimizeResultByAddingParenthesesToExpression.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Suppose we have expression  "247+38"
for this we try to produce every possible string

like
1. (247+3)8
1. (247+38)
1. 2(47+3)8
1. 2(47+38)
1. 24(7+3)8
1. 24(7+38)

after generating every possible string ,
it get converted into 4 differnt numbers

* a-> before the \'(\'
* b-> after \'(\' before \'+\'
* c-> after \'+\' before \')\'
* d-> after \')\'

then we know our ans will be a*(b+c)*d

but we know there is one **edge case **
(247+38)  in this a=d=0 , then we have to update a and d value to 1

**JAVA SOLUTION **

**C++ SOLUTION**
```

string minimizeResult(string str) {
        int n=str.length();
        int idx=0;
        while(idx<n && str[idx]!=\'+\') idx++;
        idx++;
        int ans=1000000000;
        string res="";
        for(int i=0;i<idx-1;i++){
            for(int j=idx;j<n;j++){
                string sb=str.substr(0,i) + "(" + str.substr(i,j+1-i) + ")" +str.substr(j+1,n);

                int a=0,b=0,c=0,d=0,k=0;
                for(;sb[k]!=\'(\';k++){
                    a=a*10+(sb[k]-\'0\');
                }
                k++;
                for(;sb[k]!=\'+\';k++){
                    b=b*10+(sb[k]-\'0\');
                }
                k++;
                for(;sb[k]!=\')\';k++){
                    c=c*10+(sb[k]-\'0\');
                }
                k++;
                for(;k<sb.length();k++){
                    d=d*10+(sb[k]-\'0\');
                }
                b=b+c;
                if(a==0) a=1;
                if(d==0) d=1;

                int abc=a*b*d;
                if(abc<ans){
                    res=sb;
                    ans=abc;
                }
            }
        }
        return res;
    }

_Explanation source: [original post](https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/solutions/1931124/)_

```java
import java.util.*;

public class Solution2232_MinimizeResultByAddingParenthesesToExpression {
    public String minimizeResult(String expression) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2232_MinimizeResultByAddingParenthesesToExpressionTest.java`](../../../../../../test/java/leetcode/strings/lc_2232_minimize_result_by_adding_parentheses_to_expression/java/Solution2232_MinimizeResultByAddingParenthesesToExpressionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
