<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1449 — Form Largest Integer With Digits That Add up to Target

### *Dynamic Programming · Array, Dynamic Programming, Knapsack Problem, Complete Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1449** | 🔴 Hard | Array, Dynamic Programming, Knapsack Problem, Complete Knapsack | [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1.java`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1.java) · [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2.java`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2.java) · [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3.java`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3.java) | [Open Problem](https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `cost` and an integer `target`, return _the**maximum** integer you can paint under the following rules_:

  * The cost of painting a digit `(i + 1)` is given by `cost[i]` (**0-indexed**).
  * The total cost used must be equal to `target`.
  * The integer does not have `0` digits.



Since the answer may be very large, return it as a string. If there is no way to paint any integer given the condition, return `"0"`.

**Example 1:**
    
    
    **Input:** cost = [4,3,2,5,6,7,2,5,5], target = 9
    **Output:** "7772"
    **Explanation:** The cost to paint the digit '7' is 2, and the digit '2' is 3. Then cost("7772") = 2*3+ 3*1 = 9. You could also paint "977", but "7772" is the largest number.
    **Digit    cost**
      1  ->   4
      2  ->   3
      3  ->   2
      4  ->   5
      5  ->   6
      6  ->   7
      7  ->   2
      8  ->   5
      9  ->   5
    

**Example 2:**
    
    
    **Input:** cost = [7,6,5,5,5,6,8,7,8], target = 12
    **Output:** "85"
    **Explanation:** The cost to paint the digit '8' is 7, and the digit '5' is 5. Then cost("85") = 7 + 5 = 12.
    

**Example 3:**
    
    
    **Input:** cost = [2,4,6,2,4,6,4,4,4], target = 5
    **Output:** "0"
    **Explanation:** It is impossible to paint any integer with total cost equal to target.
    

**Constraints:**

  * `cost.length == 9`
  * `1 <= cost[i], target <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Java DP + Greedy backtracking — [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1.java`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1.java)

#### 📝 Explanation

**Intuition**

First use DP to record the maximum possible lengths of digits achievable by using exactly each budget value, then from there greedily backtrack to form the largest number possible.

**Complexity**

- Time complexity: $$O(target)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(target)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/solutions/8545487/)_

```java
import java.util.*;

public class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1 {
    public String largestNumber(int[] cost, int target) {
        // Initialize memoization structure
        // dp[i] indicates the maximum digits to paint at total cost i
        int[] dp = new int[target + 1];
        Arrays.fill(dp, Integer.MIN_VALUE);

        // Base case as cost[i] >= 1
        dp[0] = 0;

        // DP to find maximum length of digits at target
        for (int i = 1; i <= target; i++) {
            for (int j = 0; j < 9; j++) {
                if (i >= cost[j]) {
                    dp[i] = Math.max(dp[i], dp[i - cost[j]] + 1);
                }
            }
        }

        // Edge case where the target budget cannot be spent perfectly
        if (dp[target] < 0) {
            return "0";
        }

        // Greedily walk backward from target to collect the largest digits since now we know the max lengths
        StringBuilder sb = new StringBuilder();
        int currentBudget = target;

        while (currentBudget > 0) {
            for (int i = 8; i >= 0; i--) {
                // Check if this digit is afforable without compromising the potential max length of the answer
                if (currentBudget >= cost[i] && dp[currentBudget] == dp[currentBudget - cost[i]] + 1) {
                    sb.append(i + 1);
                    currentBudget -= cost[i];
                    break;
                }
            }
        }

        return sb.toString();
    }
}
```

### 💡 Approach 2: Easy JAVA SOLUTION — [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2.java`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/solutions/7449921/)_

```java
import java.util.*;

public class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2 {
    int n;
    String dp[][];
    String helper(int cost[],int target,ArrayList<Integer> list,int idx){
        if(target==0){
            StringBuilder st=new StringBuilder();
            for(int i:list){
                st.append(i);
            }
            return st.toString();
        }
        if(dp[target][idx]!=null) return dp[target][idx];
        String res="";
        for(int i=n-1;i>=0;i--){
            if(target-cost[i]<0) continue;
            list.add(i+1);
            String r=helper(cost,target-cost[i],list,idx+1);
            if(res.length()<r.length() || (res.compareTo(r)<0 && res.length()==r.length()))res=r;
            list.remove(list.size()-1);
        }
        return dp[target][idx]=res;
    }
    public String largestNumber(int[] cost, int target) {
       n=cost.length;
       dp=new String[target+1][target+1];
       String ans=helper(cost,target,new ArrayList<>(),0);
       return ans=="" ? "0":ans; 
    }
}
```

### 💡 Approach 3: Memoization Java Solution — [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3.java`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/solutions/6229084/)_

```java
import java.util.*;

public class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3 {

    private String getMax(int [] cost, int target, int i, String [][] dp) {
    
      if(target == 0) return "";
      if(i == 0) return "0";
        
    if(dp[target][i] != null) return dp[target][i];

      String result = "0";
      if(cost[i - 1] <= target) {
      String pick = getMax(cost, target - cost[i - 1], i, dp);
      if(!pick.equals("0")){
        result = i + pick;
      }

      }
      String notpick = getMax(cost, target , i - 1, dp);
              if(notpick.length() > result.length() || (notpick.length() == result.length() && notpick.compareTo(result) > 0)){
                      result = notpick;
              } 


      return dp[target][i] = result;



    }

    public String largestNumber(int[] cost, int target) {
        String[][] dp = new String[target+1][10];
        return getMax(cost, target, 9, dp);

        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1449_form_largest_integer_with_digits_that_add_up_to_target/java/Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1Test.java)
- [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1449_form_largest_integer_with_digits_that_add_up_to_target/java/Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2Test.java)
- [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1449_form_largest_integer_with_digits_that_add_up_to_target/java/Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
