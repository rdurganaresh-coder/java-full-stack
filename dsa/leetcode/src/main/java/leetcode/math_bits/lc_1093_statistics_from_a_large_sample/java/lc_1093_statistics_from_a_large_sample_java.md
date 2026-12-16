<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1093 — Statistics from a Large Sample

### *Bit Manipulation & Math · Array, Math, Probability and Statistics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1093** | 🟡 Medium | Array, Math, Probability and Statistics | [`Solution1093_StatisticsFromALargeSample_Approach1.java`](./Solution1093_StatisticsFromALargeSample_Approach1.java) · [`Solution1093_StatisticsFromALargeSample_Approach2.java`](./Solution1093_StatisticsFromALargeSample_Approach2.java) · [`Solution1093_StatisticsFromALargeSample_Approach3.java`](./Solution1093_StatisticsFromALargeSample_Approach3.java) | [Open Problem](https://leetcode.com/problems/statistics-from-a-large-sample/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a large sample of integers in the range `[0, 255]`. Since the sample is so large, it is represented by an array `count` where `count[k]` is the **number of times** that `k` appears in the sample.

Calculate the following statistics:

  * `minimum`: The minimum element in the sample.
  * `maximum`: The maximum element in the sample.
  * `mean`: The average of the sample, calculated as the total sum of all elements divided by the total number of elements.
  * `median`: 
    * If the sample has an odd number of elements, then the `median` is the middle element once the sample is sorted.
    * If the sample has an even number of elements, then the `median` is the average of the two middle elements once the sample is sorted.
  * `mode`: The number that appears the most in the sample. It is guaranteed to be **unique**.



Return _the statistics of the sample as an array of floating-point numbers_`[minimum, maximum, mean, median, mode]`_. Answers within_`10^-5` _of the actual answer will be accepted._

**Example 1:**
    
    
    **Input:** count = [0,1,3,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]
    **Output:** [1.00000,3.00000,2.37500,2.50000,3.00000]
    **Explanation:** The sample represented by count is [1,2,2,2,3,3,3,3].
    The minimum and maximum are 1 and 3 respectively.
    The mean is (1+2+2+2+3+3+3+3) / 8 = 19 / 8 = 2.375.
    Since the size of the sample is even, the median is the average of the two middle elements 2 and 3, which is 2.5.
    The mode is 3 as it appears the most in the sample.
    

**Example 2:**
    
    
    **Input:** count = [0,4,3,2,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]
    **Output:** [1.00000,4.00000,2.18182,2.00000,1.00000]
    **Explanation:** The sample represented by count is [1,1,1,1,2,2,2,3,3,4,4].
    The minimum and maximum are 1 and 4 respectively.
    The mean is (1+1+1+1+2+2+2+3+3+4+4) / 11 = 24 / 11 = 2.18181818... (for display purposes, the output shows the rounded number 2.18182).
    Since the size of the sample is odd, the median is the middle element 2.
    The mode is 1 as it appears the most in the sample.
    

**Constraints:**

  * `count.length == 256`
  * `0 <= count[i] <= 10^9`
  * `1 <= sum(count) <= 10^9`
  * The mode of the sample that `count` represents is **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Fast Java Solution of 1093. Statistics from a Large Sample — [`Solution1093_StatisticsFromALargeSample_Approach1.java`](./Solution1093_StatisticsFromALargeSample_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/statistics-from-a-large-sample/solutions/8626932/)_

```java
import java.util.*;

public class Solution1093_StatisticsFromALargeSample_Approach1 {
    public double[] sampleStats(int[] count) {
        int min = -1;
        int max = -1;
        long totalSum = 0; // Use long to prevent integer overflow
        int totalCount = 0;
        int mode = 0;

        // Pass 1: Find min, max, totalSum, totalCount, and mode
        for (int i = 0; i < 256; i++) {
            if (count[i] > 0) {
                if (min == -1) {
                    min = i; // First non-zero frequency is the minimum
                }
                max = i; // Last non-zero frequency will be the maximum
                totalSum += (long) i * count[i];
                totalCount += count[i];
                
                if (count[i] > count[mode]) {
                    mode = i;
                }
            }
        }

        double mean = (double) totalSum / totalCount;

        // Pass 2: Find the median using cumulative frequency
        int leftTarget = (totalCount + 1) / 2;
        int rightTarget = (totalCount + 2) / 2;
        int currentCount = 0;
        int leftMedian = -1;
        int rightMedian = -1;

        for (int i = 0; i < 256; i++) {
            if (count[i] > 0) {
                currentCount += count[i];
                if (leftMedian == -1 && currentCount >= leftTarget) {
                    leftMedian = i;
                }
                if (rightMedian == -1 && currentCount >= rightTarget) {
                    rightMedian = i;
                    break; // Both median elements found, exit early
                }
            }
        }

        double median = (leftMedian + rightMedian) / 2.0;

        return new double[]{min, max, mean, median, mode};
    }
}
```

### 💡 Approach 2: Easiest Java Solution!!! — [`Solution1093_StatisticsFromALargeSample_Approach2.java`](./Solution1093_StatisticsFromALargeSample_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/statistics-from-a-large-sample/solutions/8549760/)_

```java
import java.util.*;

public class Solution1093_StatisticsFromALargeSample_Approach2 {
    public double[] sampleStats(int[] count) {
        double res[]=new double[5];
        for(int i=0;i<256;i++)
        {
            if(count[i]!=0)
            {
                res[0]=(double)i;
                break;
            }
        }
        for(int i=255;i>=0;i--)
        {
            if(count[i]!=0)
            {
                res[1]=(double)i;
                break;
            }
        }
        long sum=0;
        long total=0;
        for(int i=0;i<256;i++)
        {
            sum+=(long)i*count[i];
            total+=count[i];
        }
        res[2]=(double)sum/total;
        long pos1 = (total+1)/2;
        long pos2 = (total+2)/2;
        long median1=0;
        long median2=0;
        long cur=0;
        for(int i=0;i<256;i++)
        {
            cur+=count[i];
            if(median1==0 && cur>=pos1)
            {
                median1 = i;
            }
            if(cur>=pos2)
            {
                median2=i;
                break;
            }
        }
        res[3]=(median1+median2)/2.0;
        int maxi = 0;
        for(int i=0;i<256;i++)
        {
            if(count[i]>maxi)
            {
                maxi = count[i];
                res[4]=(double)i;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: Simple Java Solution || Beat 98% — [`Solution1093_StatisticsFromALargeSample_Approach3.java`](./Solution1093_StatisticsFromALargeSample_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/statistics-from-a-large-sample/solutions/8437856/)_

```java
import java.util.*;

public class Solution1093_StatisticsFromALargeSample_Approach3 {
    public double[] sampleStats(int[] count) {
        double[] res = new double[5];
        res[0] = -1;res[4] = -1;
        double sum=0;
        double quan = 0;
        
        for(int i=0;i<count.length;i++){
            if(count[i] > 0 ){
                if(res[0] == -1) res[0] = i;
                res[1] = i;
                sum+=((long)count[i]*i);
                quan+=count[i];
                if(res[4] == -1 || count[(int)res[4]] < count[i]) res[4] = i;
            }
        }
        res[2] = sum/quan;

        double r1=0,r2=0;

        int x=0;
        for(int i=0;i<count.length;i++){
            if(x+count[i] >= quan/2){
                r1=i;
                if(x+count[i] != quan/2) r2=i;
                else {
                    i++;
                    while(i<256 && count[i] == 0) i++;
                    r2 =i;
                }
                break;
            }

            if(i>255) break;
            x+=count[i];
            if(x>quan/2) break;
        }

        if(quan %2 ==0) res[3] = (r1+r2)/2;
        else res[3] = r1;
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1093_StatisticsFromALargeSample_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1093_statistics_from_a_large_sample/java/Solution1093_StatisticsFromALargeSample_Approach1Test.java)
- [`Solution1093_StatisticsFromALargeSample_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1093_statistics_from_a_large_sample/java/Solution1093_StatisticsFromALargeSample_Approach2Test.java)
- [`Solution1093_StatisticsFromALargeSample_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1093_statistics_from_a_large_sample/java/Solution1093_StatisticsFromALargeSample_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
