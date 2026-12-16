[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1792 — Maximum Average Pass Ratio (Python)

## 📖 Problem Statement

There is a school that has classes of students and each class will be having a final exam. You are given a 2D integer array `classes`, where `classes[i] = [pass_i, total_i]`. You know beforehand that in the `i^th` class, there are `total_i` total students, but only `pass_i` number of students will pass the exam.

You are also given an integer `extraStudents`. There are another `extraStudents` brilliant students that are **guaranteed** to pass the exam of any class they are assigned to. You want to assign each of the `extraStudents` students to a class in a way that **maximizes** the **average** pass ratio across **all** the classes.

The **pass ratio** of a class is equal to the number of students of the class that will pass the exam divided by the total number of students of the class. The **average pass ratio** is the sum of pass ratios of all the classes divided by the number of the classes.

Return _the**maximum** possible average pass ratio after assigning the _`extraStudents` _students._ Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** classes = [[1,2],[3,5],[2,2]], extraStudents = 2
    **Output:** 0.78333
    **Explanation:** You can assign the two extra students to the first class. The average pass ratio will be equal to (3/4 + 3/5 + 2/2) / 3 = 0.78333.
    

**Example 2:**
    
    
    **Input:** classes = [[2,4],[3,9],[4,5],[2,10]], extraStudents = 4
    **Output:** 0.53485
    

**Constraints:**

  * `1 <= classes.length <= 10^5`
  * `classes[i].length == 2`
  * `1 <= pass_i <= total_i <= 10^5`
  * `1 <= extraStudents <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1792_MaximumAveragePassRatio_Approach1_test.py`](../../../../../../test/python/heaps/lc_1792_maximum_average_pass_ratio/Solution1792_MaximumAveragePassRatio_Approach1_test.py) · [`Solution1792_MaximumAveragePassRatio_Approach2_test.py`](../../../../../../test/python/heaps/lc_1792_maximum_average_pass_ratio/Solution1792_MaximumAveragePassRatio_Approach2_test.py) · [`Solution1792_MaximumAveragePassRatio_Approach3_test.py`](../../../../../../test/python/heaps/lc_1792_maximum_average_pass_ratio/Solution1792_MaximumAveragePassRatio_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1792_MaximumAveragePassRatio_Approach1.py`](./Solution1792_MaximumAveragePassRatio_Approach1.py)

```python
class Solution1792_MaximumAveragePassRatio_Approach1:
    def maxAverageRatio(
        self, classes: List[List[int]], extraStudents: int
    ) -> float:
        pass_ratios = []

        # Calculate initial pass ratios
        for class_ in classes:
            initial_ratio = class_[0] / class_[1]
            pass_ratios.append(initial_ratio)

        while extraStudents > 0:
            updated_ratios = []

            # Calculate updated pass ratios if an extra student is added
            for class_ in classes:
                new_ratio = (class_[0] + 1) / (class_[1] + 1)
                updated_ratios.append(new_ratio)

            best_class_index = 0
            maximum_gain = 0

            # Find the class that gains the most from an extra student
            for i in range(len(updated_ratios)):
                gain = updated_ratios[i] - pass_ratios[i]
                if gain > maximum_gain:
                    best_class_index = i
                    maximum_gain = gain

            # Update the selected class
            pass_ratios[best_class_index] = updated_ratios[best_class_index]
            classes[best_class_index][0] += 1
            classes[best_class_index][1] += 1

            extraStudents -= 1

        # Calculate the total average pass ratio
        total_pass_ratio = sum(pass_ratios)
        return total_pass_ratio / len(classes)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1792_MaximumAveragePassRatio_Approach2.py`](./Solution1792_MaximumAveragePassRatio_Approach2.py)

```python
class Solution1792_MaximumAveragePassRatio_Approach2:
    def maxAverageRatio(
        self, classes: List[List[int]], extraStudents: int
    ) -> float:
        # Lambda to calculate the gain of adding an extra student
        def _calculate_gain(passes, total_students):
            return (passes + 1) / (total_students + 1) - passes / total_students

        # Max heap to store (-gain, passes, total_students)
        max_heap = []
        for passes, total_students in classes:
            gain = _calculate_gain(passes, total_students)
            max_heap.append((-gain, passes, total_students))

        # Use heapify to transform the list into a valid heap in O(n)
        heapq.heapify(max_heap)

        # Distribute extra students
        for _ in range(extraStudents):
            current_gain, passes, total_students = heapq.heappop(max_heap)
            heapq.heappush(
                max_heap,
                (
                    -_calculate_gain(passes + 1, total_students + 1),
                    passes + 1,
                    total_students + 1,
                ),
            )

        # Calculate the final average pass ratio
        total_pass_ratio = sum(
            passes / total_students for _, passes, total_students in max_heap
        )
        return total_pass_ratio / len(classes)
```

### 🐍 Python 3: Most Efficient | Beat 100 % | Easy | Java | Python | C++ | JavaScript | Go | C# | TypeScript  — [`Solution1792_MaximumAveragePassRatio_Approach3.py`](./Solution1792_MaximumAveragePassRatio_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Each class has a pass ratio = pass / total.

- Adding one student (who always passes) increases the ratio, but the amount of improvement (gain) is different for each class.

- The gain is:

> (pass + 1) / (total + 1) - pass / total

- To maximize the overall average, always give the next extra student to the class that gets the highest gain from it.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. For each class, compute its initial gain.

2. Store all classes in a max-heap (priority queue) based on their current gain.

3. While extra students remain:

- Take the class with the highest gain.

- Add one passing student to it (increase pass and total).

- Recalculate its new gain and push it back into the heap.

4. After distributing all students, calculate the average pass ratio across all classes.
**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-average-pass-ratio/solutions/7143071/)_

```python
class Solution1792_MaximumAveragePassRatio_Approach3:
    def maxAverageRatio(
        self, classes: List[List[int]], extraStudents: int
    ) -> float:
        # Lambda to calculate the gain of adding an extra student
        def _calculate_gain(passes, total_students):
            return (passes + 1) / (total_students + 1) - passes / total_students

        # Max heap to store (-gain, passes, total_students)
        max_heap = []
        for passes, total_students in classes:
            gain = _calculate_gain(passes, total_students)
            max_heap.append((-gain, passes, total_students))

        # Use heapify to transform the list into a valid heap in O(n)
        heapq.heapify(max_heap)

        # Distribute extra students
        for _ in range(extraStudents):
            current_gain, passes, total_students = heapq.heappop(max_heap)
            heapq.heappush(
                max_heap,
                (
                    -_calculate_gain(passes + 1, total_students + 1),
                    passes + 1,
                    total_students + 1,
                ),
            )

        # Calculate the final average pass ratio
        total_pass_ratio = sum(
            passes / total_students for _, passes, total_students in max_heap
        )
        return total_pass_ratio / len(classes)
    def maxAverageRatio(self, classes, extraStudents):
        def gain(p, t):
            return (p + 1) / (t + 1) - p / t
        pq = [(-gain(p, t), p, t) for p, t in classes]
        heapq.heapify(pq)
        for _ in range(extraStudents):
            g, p, t = heapq.heappop(pq)
            p, t = p + 1, t + 1
            heapq.heappush(pq, (-gain(p, t), p, t))
        return sum(p / t for _, p, t in pq) / len(classes)
```
