<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2614 — Prime In Diagonal

### *Matrices & Grids · Array, Math, Matrix, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2614** | 🟢 Easy | Array, Math, Matrix, Number Theory | [`Solution2614_PrimeInDiagonal_Approach1.java`](./Solution2614_PrimeInDiagonal_Approach1.java) · [`Solution2614_PrimeInDiagonal_Approach2.java`](./Solution2614_PrimeInDiagonal_Approach2.java) | [Open Problem](https://leetcode.com/problems/prime-in-diagonal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 0-indexed two-dimensional integer array `nums`.

Return _the largest**prime** number that lies on at least one of the **diagonals** of _`nums`. In case, no prime is present on any of the diagonals, return _0._

Note that:

  * An integer is **prime** if it is greater than `1` and has no positive integer divisors other than `1` and itself.
  * An integer `val` is on one of the **diagonals** of `nums` if there exists an integer `i` for which `nums[i][i] = val` or an `i` for which `nums[i][nums.length - i - 1] = val`.



![](./images/lc_2614_prime_in_diagonal_img1.png)

In the above diagram, one diagonal is **[1,5,9]** and another diagonal is**[3,5,7]**.

**Example 1:**
    
    
    **Input:** nums = [[1,2,3],[5,6,7],[9,10,11]]
    **Output:** 11
    **Explanation:** The numbers 1, 3, 6, 9, and 11 are the only numbers present on at least one of the diagonals. Since 11 is the largest prime, we return 11.
    

**Example 2:**
    
    
    **Input:** nums = [[1,2,3],[5,17,7],[9,11,10]]
    **Output:** 17
    **Explanation:** The numbers 1, 3, 9, 10, and 17 are all present on at least one of the diagonals. 17 is the largest prime, so we return 17.
    

**Constraints:**

  * `1 <= nums.length <= 300`
  * `nums.length == nums_i.length`
  * `1 <= nums[i][j] <= 4*10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Diagonal Prime approach  — [`Solution2614_PrimeInDiagonal_Approach1.java`](./Solution2614_PrimeInDiagonal_Approach1.java)

#### 📝 Explanation

**Intuition**

To find the all prime numbers and store in the array.

**Approach**

Think of it like this: the code first learns how to recognize a prime number by immediately rejecting anything that’s 1 or smaller and then trying to divide bigger numbers only up to their square root to see if they can be broken. After that, it looks at the matrix but doesn’t bother with every element—its attention is only on the two diagonals: one running from top-left to bottom-right and the other from top-right to bottom-left. Whenever it lands on a diagonal position, it picks up that number and ignores the rest. Once all diagonal numbers are gathered, the code checks them one by one, keeps only the ones that are prime, and remembers the biggest prime it has seen so far. Finally, it returns that biggest prime number, and if none of the diagonal numbers turn out to be prime, it simply returns 0.

**Complexity**

- Time complexity:
o(n^2)

- Space complexity:
o(n)

_Explanation source: [original post](https://leetcode.com/problems/prime-in-diagonal/solutions/7571042/)_

```java
import java.util.*;

public class Solution2614_PrimeInDiagonal_Approach1 {
    public boolean isPrime(int n){
       if(n<=1) return false;
       for(int i = 2;i*i<=n;i++){
           if(n % i == 0) return false;
       }
       return true;
    }
    public int diagonalPrime(int[][] nums) {
        int [] diags = new int[2*nums.length];
        int idxI = 0;
        
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if((i==j) || (i+j)==nums.length-1){
                   diags[idxI] = nums[i][j];
                   idxI++;
                }
                
            }
            
        }
        int maxPrime = 0;
        for(int i=0;i<idxI;i++){
            if(isPrime(diags[i])) {maxPrime = Math.max(diags[i],maxPrime);}
        }
        return maxPrime;
    }
}
```

### 💡 Approach 2: Easy 100% 1 ms ✅ for Beginners (In Java) ✅ — [`Solution2614_PrimeInDiagonal_Approach2.java`](./Solution2614_PrimeInDiagonal_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
At first, I try to solve it by just checking if it is prime or not , but after submitting i realised why are we checking the checked prime number again and again , so i decided to store the prime numbers and search from that list if it is smaller than the max prime number present in the list , if not then i will check it for prime number and then store it to that list to reduce future calculation.
**Complexity**

- Time complexity: O(N * sqrt(M))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-in-diagonal/solutions/7144680/)_

```java
import java.util.*;

public class Solution2614_PrimeInDiagonal_Approach2 {
    static ArrayList<Integer> list = new ArrayList<>();
    public int diagonalPrime(int[][] nums) {
        list.add(2);
        int j= nums.length-1; int max =0; int k=0;
        for(int i =0; i<nums.length; i++){
            boolean rtoLeft = check_prime(nums[i][j]);            
            boolean ltoRight = check_prime(nums[i][i]);
            if(ltoRight) {
                if(nums[i][i]>max) max = nums[i][i];
            }
            if(rtoLeft) {
                if(nums[i][j]>max) max = nums[i][j];
            }
            j--;
        }
        return max;        
    }
    boolean check_prime(int n ){
        if(n<2) return false;
        if(list.get(list.size()-1)>=n){
            int start = 0; int end = list.size()-1;
            while(start<=end){
                int mid = start +(end - start)/2;
                if(list.get(mid)==n) return true;
                else if(list.get(mid)>n) end = mid-1;
                else start = mid+1;
            }
            return false;
        }else{
            for(int i=2; i<=Math.sqrt(n);i++){
                if(n%i==0) return false;
            }
            list.add(n);
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2614_PrimeInDiagonal_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2614_prime_in_diagonal/java/Solution2614_PrimeInDiagonal_Approach1Test.java)
- [`Solution2614_PrimeInDiagonal_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2614_prime_in_diagonal/java/Solution2614_PrimeInDiagonal_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
