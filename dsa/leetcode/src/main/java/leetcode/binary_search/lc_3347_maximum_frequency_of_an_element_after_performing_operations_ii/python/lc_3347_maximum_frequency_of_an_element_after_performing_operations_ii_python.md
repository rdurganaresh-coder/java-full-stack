[← Back to Binary Search](../../README.md)

# 🧩 #3347 — Maximum Frequency of an Element After Performing Operations II (Python)

## 📖 Problem Statement

You are given an integer array `nums` and two integers `k` and `numOperations`.

You must perform an **operation** `numOperations` times on `nums`, where in each operation you:

  * Select an index `i` that was **not** selected in any previous operations.
  * Add an integer in the range `[-k, k]` to `nums[i]`.



Return the **maximum** possible frequency of any element in `nums` after performing the **operations**.

**Example 1:**

**Input:** nums = [1,4,5], k = 1, numOperations = 2

**Output:** 2

**Explanation:**

We can achieve a maximum frequency of two by:

  * Adding 0 to `nums[1]`, after which `nums` becomes `[1, 4, 5]`.
  * Adding -1 to `nums[2]`, after which `nums` becomes `[1, 4, 4]`.



**Example 2:**

**Input:** nums = [5,11,20,20], k = 5, numOperations = 1

**Output:** 2

**Explanation:**

We can achieve a maximum frequency of two by:

  * Adding 0 to `nums[1]`.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`
  * `0 <= numOperations <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii/Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1_test.py) · [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii/Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2_test.py) · [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii/Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1.py`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1.py)

```python
class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1:
    def maxFrequency(self, nums: List[int], k: int, numOperations: int) -> int:
        nums.sort()
        ans = 0
        num_count = defaultdict(int)
        modes = set()

        def add_mode(value):
            modes.add(value)
            if value - k >= nums[0]:
                modes.add(value - k)
            if value + k <= nums[-1]:
                modes.add(value + k)

        last_num_index = 0
        for i in range(len(nums)):
            if nums[i] != nums[last_num_index]:
                num_count[nums[last_num_index]] = i - last_num_index
                ans = max(ans, i - last_num_index)
                add_mode(nums[last_num_index])
                last_num_index = i

        num_count[nums[last_num_index]] = len(nums) - last_num_index
        ans = max(ans, len(nums) - last_num_index)
        add_mode(nums[last_num_index])

        for mode in sorted(modes):
            l = bisect.bisect_left(nums, mode - k)
            r = bisect.bisect_right(nums, mode + k) - 1
            if mode in num_count:
                temp_ans = min(r - l + 1, num_count[mode] + numOperations)
            else:
                temp_ans = min(r - l + 1, numOperations)
            ans = max(ans, temp_ans)

        return ans
```

### 🐍 Python 2: Thinking out of the box: story of a hard problem turned medium — [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2.py`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2.py)

#### 📝 Explanation

Welcome one and all to listen to a humble tale of computer logic and human nature.
For this is not a solution. This is a story; a story about mistakes and about dreams, about perseverance and about redemption. Also kittens.
(*I'm kidding, don't skip. This is an actual solution*, which retraces the original step-by-step thinking process to turn this hard problem into a medium)

**Chapter 1: Yesterday**

At that age of youth of naivety, I was given a problem, [#3346](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-i/description/?envType=daily-question&envId=2025-10-21) as they so affectionately called it.
The key to it was to **enumerate all possible target values** that the array elements could potentially be turned into. Once you do that, it becomes really quite easy to determine how many array elements you can turn into every specific value.
I will not go further into the details of that solution (but you should really check it out if you haven't already). I will just note this: **this approach was only made possible because there were very few possible candidates values**. This previous problem artifically constrained the values on `nums[i]` and `k` to make the enumeration possible.
And I contemplated my fresh victory, and I pondered upon it. And after many an hour lost in thoughts, I reached a solemn conclusion, and I thought to myself:

`dang bro, what a shite solution`

For it was, indeed, a shite solution. The complexity of it depended on *the values of the array*, which doesn't make any sense in any serious context. If you feed billions of data points into an algorithm and it takes a while to process them, that's fair enough. But if you feed it 10 data points and it still takes an hour just because the range of the values is a few billions wide, that's just complete bullcrap.

I hated that solution.
And that was totally not a coping mechanism cause it took me an hour to even think of enumerating the possible values.
Totally not.

**Chapter 2: Today**

Today, same problem, except the artificial constraints were gone! The values of the array are finally free to be ridiculously big and cause all sorts of TLE if your try to enumerate them. Hurray!
So, you know, I got to work and did the whole pondering thing again and I thought to myself:

`What... a f@cking NIGHTMARE`

Because I could not stop thinking of a sliding window approach that was almost working except for the fact that it was not at all.
To explain what I mean, let's take a look at an easier subproblem, and see what makes our current problem much harder: what if there is no limit on the number of operations?

**Chapter 3: The dream world: unbounded operations**

Ahh, what a beautiful world it is! We can do as many operations as we want! We can, without restriction, turn any 2 number into the same one if they are less than $2k$ apart (by adding to the small one and/or substracting to the big one).
So there's a very simple **greedy sliding window** approach here:
1. sort the array
2. have a sliding window from index `start` to index `end`, increasing `end` until `nums[end]>nums[start]+2*k`. Since this subarray is sorted, everything inside that window (end excluded) can be turned into the same value!
3. Once `nums[end]>nums[start]+2*k`, move the starting point to the right until that is fixed.
4. Keep going and record the maximum length of the sliding window as you go

Easy! But when we limit the number of operations... Everything breaks apart:

**Chapter 4: Back to reality: the problem with counting operations**

You'd think it'd be easy, right? You could do the same as above, just keeping track of the number of operations and stop the window expansion if it ever exceeds the number of operations.
Wrong.
It's actually tricky to count the number of operations, because of pre-existing array values. Take this example
`nums = [0,10,10,10,20], k=10, numOperations = 2`
Even though we only have 2 operations, the answer is 5, because you can turn the first and last elements into $10$. The middle elements are *already* $10$ and need no operation. That's a headache.
Since our proposed sliding window solution simply batches numbers by intervals, it has no idea what specific number to turn them into to minimize the number of operations. It suddenly becomes very tricky to properly count the number of operations required when we try to take advantage of the values that already exist in the array.

So tricky in fact that I never figured it out.
Damn. I wish there was a way of getting rid of those few specific values that already exist in the array cause they make counting so hard...

And then... I remembered

**Chapter 5 : an old enemy, a new friend (daym, it's getting poignant)**

Maybe there **is** a way to get rid of those annoying values that already exist in the array, and maybe it's why we went through chapter 1.
Maybe, yesterday, we learned about a shite solution which **only works when there are but a few target values to turn the elements into**. And maybe that's all we need.

Imagine this:
1. Take the solution to yesterday's problem and apply it **by only targetting the few specific values that already exist inside the array** and which make operation-counting so hard. That's one easy way (well, medium way) to deal with them!
2. Then, to account for the other possible values that are not in the starting array... We can just apply our sliding window algorithm and **assume that every single number requires an operation because... it does now!** All the target values pre-existing in the array have been taken care of already, so we only care for target values that *are not* in the array, meaning that every element for sure needs an operation to be turned into those target values. Now it becomes easy to track the number of operations and to stop the window if we exceed the limit!
3. Take the max result of those two and you're done!

**Moral of the story**

Stop coping when you fail or strugle on a problem. There is no bad problem, no disappinting solution, no terrible statement, no excuses, no redemption to be found by whining in the comments: you just found yet another way to be bad at problem-solving, all on your own. And that's fine. Embrace it and learn from it.
Cause the solution you think is shite today might come in handy as a building block for a very satisfying modular solution tomorrow.

**Time complexity**

$O(nlogn)$
The sorting alone puts that lower bound on the complexity. The solution from yesterday's problem that I chose to implement also uses a binary search for every target value and is $O(nlogn)$ as well. The final sliding window is $O(n)$

P.S.: No, there were no kittens in the story. That was clickbait. It worked? Good.

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/solutions/7291264/)_

```python
class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2:


    def maxFrequency(self, nums: List[int], k: int, numOperations: int) -> int:

        nums.sort()

        # this part implements yesterday's solution to deal with in-array target values

        arrayValMaxFreq = self.maxFrequencyOfArrayVal(nums, k , numOperations) 


        #sliding window solution assuming every element requires an operation:

        left = 0 

        otherValMaxFreq = 0

        for right in range(len(nums)):

            # we adjust the starting point until the sorted subarray is valid

            while nums[right] > nums[left] + 2*k:

                left += 1

            #recording current window length

            otherValMaxFreq = max(otherValMaxFreq, right - left + 1)

            #if the length exceeds the number of operations, we have reached the longest possible window

            if otherValMaxFreq >= numOperations:

                otherValMaxFreq = numOperations

                break


        return max(arrayValMaxFreq, otherValMaxFreq)



    # this is the solution from yesterday's problem, used to solve for the values present in the original array

    def maxFrequencyOfArrayVal(self, nums, k, numOperations):

        # NB: nums is already sorted

        count = Counter(nums)


        maxFreq = 0

        # we enumerate the values existing in the original array and deal with them

        for val in count.keys():

            left = bisect_left(nums, val - k)

            right = bisect_right(nums, val + k) - 1

            freq = min(right - left + 1, numOperations + count[val])

            maxFreq = max(maxFreq, freq)


        return maxFreq
```

### 🐍 Python 3: Clear Explaination || Binary Search || C++ || Java || Python — [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3.py`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3.py)

#### 📝 Explanation

**Intuition**

The goal is to maximize the frequency of any number in the array after performing at most `numOperations`, where in each operation we can add or subtract any value between `-k` and `k` to a distinct element.
Essentially, we want to make as many numbers as possible equal (or within a range that can be made equal using the allowed modifications).

**Approach**

1. **Sorting**:
   First, sort the array `nums` to efficiently find numbers within a given range using binary search.

2. **Checking frequency around each number**:
   For every number `n` in the sorted array, we find how many elements can be converted to `n` using at most `numOperations` operations, with each operation changing a value within the range `[-k, k]`.

3. **Binary search for range**:
   - Using `lower_bound` and `upper_bound`, we find the indices of numbers within `[n - k, n + k]`.
   - The number of elements that can be changed to `n` depends on how many are already equal to `n`, and how many nearby values fall within the allowable range (limited by the remaining operations).

4. **Maximize answer**:
   We test this logic for three cases for each number:
   - Using `n` itself as the target value.
   - Using `n - k` as the potential lower target.
   - Using `n + k` as the potential higher target.

   The result is the maximum frequency achievable.

**Complexity**

- **Time complexity:**
  Sorting takes \(O(n \log n)\), and for each element, binary search operations take \(O(\log n)\).
  Overall: **\(O(n \log n)\)**

- **Space complexity:**
  Only a few extra variables are used, so **\(O(1)\)** additional space.

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/solutions/7291056/)_

```python
from bisect import bisect_left, bisect_right

class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3:
    def check(self, nums, n, t, m):
        nL = n
        tL = t
        l = bisect_left(nums, nL)
        h = bisect_right(nums, nL)
        ll = bisect_left(nums, nL - tL)
        hh = bisect_right(nums, nL + tL)
        res = (hh - h) + (l - ll)
        return min(m, res) + (h - l)

    def maxFrequency(self, nums, k, numOperations):
        m = numOperations
        nums.sort()
        ans = 1
        for i in range(len(nums) - 1):
            ans = max(ans, self.check(nums, nums[i], k, m))
            ans = max(ans, self.check(nums, nums[i] - k, k, m))
            ans = max(ans, self.check(nums, nums[i] + k, k, m))
        return ans
```
