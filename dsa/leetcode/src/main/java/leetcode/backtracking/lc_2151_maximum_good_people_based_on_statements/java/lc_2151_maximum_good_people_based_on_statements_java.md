<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2151 — Maximum Good People Based on Statements

### *Backtracking · Array, Backtracking, Bit Manipulation, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2151** | 🔴 Hard | Array, Backtracking, Bit Manipulation, Enumeration | [`Solution2151_MaximumGoodPeopleBasedOnStatements.java`](./Solution2151_MaximumGoodPeopleBasedOnStatements.java) | [Open Problem](https://leetcode.com/problems/maximum-good-people-based-on-statements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are two types of persons:

  * The **good person** : The person who always tells the truth.
  * The **bad person** : The person who might tell the truth and might lie.



You are given a **0-indexed** 2D integer array `statements` of size `n x n` that represents the statements made by `n` people about each other. More specifically, `statements[i][j]` could be one of the following:

  * `0` which represents a statement made by person `i` that person `j` is a **bad** person.
  * `1` which represents a statement made by person `i` that person `j` is a **good** person.
  * `2` represents that **no statement** is made by person `i` about person `j`.



Additionally, no person ever makes a statement about themselves. Formally, we have that `statements[i][i] = 2` for all `0 <= i < n`.

Return _the**maximum** number of people who can be **good** based on the statements made by the _`n` _people_.

**Example 1:**

![](./images/lc_2151_maximum_good_people_based_on_statements_img1.jpg)
    
    
    **Input:** statements = [[2,1,2],[1,2,2],[2,0,2]]
    **Output:** 2
    **Explanation:** Each person makes a single statement.
    - Person 0 states that person 1 is good.
    - Person 1 states that person 0 is good.
    - Person 2 states that person 1 is bad.
    Let's take person 2 as the key.
    - Assuming that person 2 is a good person:
        - Based on the statement made by person 2, person 1 is a bad person.
        - Now we know for sure that person 1 is bad and person 2 is good.
        - Based on the statement made by person 1, and since person 1 is bad, they could be:
            - telling the truth. There will be a contradiction in this case and this assumption is invalid.
            - lying. In this case, person 0 is also a bad person and lied in their statement.
        - **Following that person 2 is a good person, there will be only one good person in the group**.
    - Assuming that person 2 is a bad person:
        - Based on the statement made by person 2, and since person 2 is bad, they could be:
            - telling the truth. Following this scenario, person 0 and 1 are both bad as explained before.
                - **Following that person 2 is bad but told the truth, there will be no good persons in the group**.
            - lying. In this case person 1 is a good person.
                - Since person 1 is a good person, person 0 is also a good person.
                - **Following that person 2 is bad and lied, there will be two good persons in the group**.
    We can see that at most 2 persons are good in the best case, so we return 2.
    Note that there is more than one way to arrive at this conclusion.
    

**Example 2:**

![](./images/lc_2151_maximum_good_people_based_on_statements_img2.jpg)
    
    
    **Input:** statements = [[2,0],[0,2]]
    **Output:** 1
    **Explanation:** Each person makes a single statement.
    - Person 0 states that person 1 is bad.
    - Person 1 states that person 0 is bad.
    Let's take person 0 as the key.
    - Assuming that person 0 is a good person:
        - Based on the statement made by person 0, person 1 is a bad person and was lying.
        - **Following that person 0 is a good person, there will be only one good person in the group**.
    - Assuming that person 0 is a bad person:
        - Based on the statement made by person 0, and since person 0 is bad, they could be:
            - telling the truth. Following this scenario, person 0 and 1 are both bad.
                - **Following that person 0 is bad but told the truth, there will be no good persons in the group**.
            - lying. In this case person 1 is a good person.
                - **Following that person 0 is bad and lied, there will be only one good person in the group**.
    We can see that at most, one person is good in the best case, so we return 1.
    Note that there is more than one way to arrive at this conclusion.
    

**Constraints:**

  * `n == statements.length == statements[i].length`
  * `2 <= n <= 15`
  * `statements[i][j]` is either `0`, `1`, or `2`.
  * `statements[i][i] == 2`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% Intuitive solution after 1 Hr Debugging !!! — [`Solution2151_MaximumGoodPeopleBasedOnStatements.java`](./Solution2151_MaximumGoodPeopleBasedOnStatements.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Try to illustrate if someone who is trusted has made any statement about this person. Bang Thats all!

**Complexity**

- Time complexity: O(2^n) // All possibility for a person good and bad
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-good-people-based-on-statements/solutions/8450704/)_

```java
import java.util.*;

public class Solution2151_MaximumGoodPeopleBasedOnStatements {
    private int maxGood(int[][] statements,int idx,int[] gbd){
        if(idx >= statements.length){return 0;}

        // If this person is nutral we can try with all the possibility
            // make it good and check if all the statements are correct?
        boolean canBeGood = true;
        boolean canBeBad = true;

        int ans = Integer.MIN_VALUE;
        for(int j=0;j<statements.length;j++){
            if(j != idx && (gbd[j] == 1 && statements[j][idx] == 0)){
                canBeGood = false; // as any truth person said truth can't be false
            }
            if(j != idx && (gbd[j] == 1 && statements[j][idx] == 1)){
                canBeBad = false; // as any truth person said truth can't be false
            }
            if(j != idx && (statements[idx][j] < 2 && gbd[j] >= 0) && 
              (statements[idx][j] != gbd[j])){
                    // violation of asumption
             canBeGood = false;
            }
        }
        if(canBeGood){
                // Make him bad and try
            gbd[idx] = 1;
            ans = Math.max(1 + maxGood(statements,idx + 1,gbd) , ans);
            gbd[idx] = -1;
        }
        if(canBeBad){
        // can this person be bad or just asuming this?
            gbd[idx] = 0; // Not Good
            ans = Math.max(ans , maxGood(statements,idx + 1,gbd));
            gbd[idx] = -1;
        }
        if(!canBeGood && !canBeBad){return Integer.MIN_VALUE;}
        return ans;
    }

    public int maximumGood(int[][] statements) {
        int n = statements.length;
        int[] gbd = new int[n];
        Arrays.fill(gbd,-1);
        return maxGood(statements , 0 , gbd);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2151_MaximumGoodPeopleBasedOnStatementsTest.java`](../../../../../../test/java/leetcode/backtracking/lc_2151_maximum_good_people_based_on_statements/java/Solution2151_MaximumGoodPeopleBasedOnStatementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
