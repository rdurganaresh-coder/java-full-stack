[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1093 — Statistics from a Large Sample (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1093_StatisticsFromALargeSample_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1093_statistics_from_a_large_sample/Solution1093_StatisticsFromALargeSample_Approach1_test.py) · [`Solution1093_StatisticsFromALargeSample_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1093_statistics_from_a_large_sample/Solution1093_StatisticsFromALargeSample_Approach2_test.py) · [`Solution1093_StatisticsFromALargeSample_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1093_statistics_from_a_large_sample/Solution1093_StatisticsFromALargeSample_Approach3_test.py)

### 🐍 Python 1: Easiest Solution . seperate function for finding median — [`Solution1093_StatisticsFromALargeSample_Approach1.py`](./Solution1093_StatisticsFromALargeSample_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/statistics-from-a-large-sample/solutions/8236858/)_

```python
class Solution1093_StatisticsFromALargeSample_Approach1:
    def sampleStats(self, count: List[int]) -> List[float]:
        minimum=float('inf')
        maximum=float('-inf')
        mode=0
        frequency=0
        total=0
        samples=sum(count)
        for i,val in enumerate(count): #i is number and val is it's freqency
            if val!=0: #if number present in sample choose minimum and maximum
                minimum=min(minimum,i)
                maximum=max(maximum,i)
                if val>frequency: #if frequency of current number is larger then set mode as i
                    mode=i
                    frequency=val
                total+=i*val  #compute total sum 
        mean=total/samples #compute mean

        def median_search(median):
            for i,val in enumerate(count):
                if val!=0:
                    median-=val
                if median<=0:
                    return i
                    break
        if samples%2==1: #if odd number of sample only one median 
            median=median_search(samples//2 +1)
        else:
            median=(median_search(samples//2) + median_search(samples//2 + 1))/2 #if even samples then take avgrage of two median
        return [minimum,maximum,mean,median,mode]
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution1093_StatisticsFromALargeSample_Approach2.py`](./Solution1093_StatisticsFromALargeSample_Approach2.py)

```python
class Solution1093_StatisticsFromALargeSample_Approach2:
    def sampleStats(self, count: list[int]) -> list[float]:
        def kth(k):
            acc = 0
            for v, c in enumerate(count):
                acc += c
                if acc >= k:
                    return v

        tot, cnt = 0, 0
        mini, maxi = None, None
        mode, modeCnt = 0, 0

        for v, c in enumerate(count):
            if c:
                if mini is None:
                    mini = v
                maxi = v
                tot += c
                cnt += v * c
                if c > modeCnt:
                    modeCnt = c
                    mode = v

        if tot%2 == 1:
            m = kth(tot // 2 + 1)
        else:
            m = (kth(tot // 2) + kth(tot // 2 + 1)) / 2

        return [float(mini), float(maxi), cnt / tot, float(m), float(mode)]
```

### 🐍 Python 3: 1093. Statistics from a Large Sample — [`Solution1093_StatisticsFromALargeSample_Approach3.py`](./Solution1093_StatisticsFromALargeSample_Approach3.py)

```python
class Solution1093_StatisticsFromALargeSample_Approach3:
    def sampleStats(self, count):
        n = sum(count)
        mi = next(i for i in range(256) if count[i]) * 1.0
        ma = next(i for i in range(255, -1, -1) if count[i]) * 1.0
        mean = sum(i * v for i, v in enumerate(count)) * 1.0 / n
        mode = count.index(max(count)) * 1.0
        for i in range(255):
            count[i + 1] += count[i]
        median1 = bisect.bisect(count, (n - 1) / 2)
        median2 = bisect.bisect(count, n / 2)
        median = (median1 + median2) / 2.0
        return [mi, ma, mean, median, mode]
```
