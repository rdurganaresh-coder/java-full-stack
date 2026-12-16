<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1792 — Maximum Average Pass Ratio

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1792** | 🟡 Medium | Array, Greedy, Heap (Priority Queue) | [`Solution1792_MaximumAveragePassRatio_Approach1.java`](./Solution1792_MaximumAveragePassRatio_Approach1.java) · [`Solution1792_MaximumAveragePassRatio_Approach2.java`](./Solution1792_MaximumAveragePassRatio_Approach2.java) · [`Solution1792_MaximumAveragePassRatio_Approach3.java`](./Solution1792_MaximumAveragePassRatio_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-average-pass-ratio/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1792_MaximumAveragePassRatio_Approach1.java`](./Solution1792_MaximumAveragePassRatio_Approach1.java)

```java
import java.util.*;

public class Solution1792_MaximumAveragePassRatio_Approach1 {

    public double maxAverageRatio(int[][] classes, int extraStudents) {
        List<Double> passRatios = new ArrayList<>();

        // Calculate initial pass ratios
        for (int classIndex = 0; classIndex < classes.length; classIndex++) {
            double initialRatio =
                (double) classes[classIndex][0] / classes[classIndex][1];
            passRatios.add(initialRatio);
        }

        while (extraStudents > 0) {
            List<Double> updatedRatios = new ArrayList<>();

            // Calculate updated pass ratios if an extra student is added
            for (
                int classIndex = 0;
                classIndex < classes.length;
                classIndex++
            ) {
                double newRatio =
                    (double) (classes[classIndex][0] + 1) /
                    (classes[classIndex][1] + 1);
                updatedRatios.add(newRatio);
            }

            int bestClassIndex = 0;
            double maximumGain = 0;

            // Find the class that gains the most from an extra student
            for (
                int classIndex = 0;
                classIndex < updatedRatios.size();
                classIndex++
            ) {
                double gain =
                    updatedRatios.get(classIndex) - passRatios.get(classIndex);
                if (gain > maximumGain) {
                    bestClassIndex = classIndex;
                    maximumGain = gain;
                }
            }

            // Update the selected class
            passRatios.set(bestClassIndex, updatedRatios.get(bestClassIndex));
            classes[bestClassIndex][0]++;
            classes[bestClassIndex][1]++;

            extraStudents--;
        }

        // Calculate the total average pass ratio
        double totalPassRatio = 0;
        for (double passRatio : passRatios) {
            totalPassRatio += passRatio;
        }

        return totalPassRatio / classes.length;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1792_MaximumAveragePassRatio_Approach2.java`](./Solution1792_MaximumAveragePassRatio_Approach2.java)

```java
import java.util.*;

public class Solution1792_MaximumAveragePassRatio_Approach2 {

    public double maxAverageRatio(int[][] classes, int extraStudents) {
        // Lambda to calculate the gain of adding an extra student
        PriorityQueue<double[]> maxHeap = new PriorityQueue<>((a, b) ->
            Double.compare(b[0], a[0])
        );

        for (int[] singleClass : classes) {
            int passes = singleClass[0];
            int totalStudents = singleClass[1];
            double gain = calculateGain(passes, totalStudents);
            maxHeap.offer(new double[] { gain, passes, totalStudents });
        }

        // Distribute extra students
        while (extraStudents-- > 0) {
            double[] current = maxHeap.poll();
            double currentGain = current[0];
            int passes = (int) current[1];
            int totalStudents = (int) current[2];
            maxHeap.offer(
                new double[] {
                    calculateGain(passes + 1, totalStudents + 1),
                    passes + 1,
                    totalStudents + 1,
                }
            );
        }

        // Calculate the final average pass ratio
        double totalPassRatio = 0;
        while (!maxHeap.isEmpty()) {
            double[] current = maxHeap.poll();
            int passes = (int) current[1];
            int totalStudents = (int) current[2];
            totalPassRatio += (double) passes / totalStudents;
        }

        return totalPassRatio / classes.length;
    }

    private double calculateGain(int passes, int totalStudents) {
        return (
            (double) (passes + 1) / (totalStudents + 1) -
            (double) passes / totalStudents
        );
    }
}
```

### 💡 Approach 3: Most Efficient | Beat 100 % | Easy | Java | Python | C++ | JavaScript | Go | C# | TypeScript  — [`Solution1792_MaximumAveragePassRatio_Approach3.java`](./Solution1792_MaximumAveragePassRatio_Approach3.java)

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

```java
import java.util.*;

public class Solution1792_MaximumAveragePassRatio_Approach3 {
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        PriorityQueue<double[]> pq = new PriorityQueue<>(new Comparator<double[]>() {
            public int compare(double[] a, double[] b) {
                if (a[0] < b[0]) return 1;
                if (a[0] > b[0]) return -1;
                return 0;
            }
        });

        for (int i = 0; i < classes.length; i++) {
            double pass = classes[i][0];
            double total = classes[i][1];
            double inc = (pass + 1.0) / (total + 1.0) - pass / total;
            pq.offer(new double[]{inc, pass, total});
        }

        while (extraStudents > 0) {
            double[] top = pq.poll();
            double pass = top[1] + 1;
            double total = top[2] + 1;
            double inc = (pass + 1.0) / (total + 1.0) - pass / total;
            pq.offer(new double[]{inc, pass, total});
            extraStudents--;
        }

        double sum = 0.0;
        Object[] arr = pq.toArray();
        for (int i = 0; i < arr.length; i++) {
            double[] c = (double[]) arr[i];
            sum += c[1] / c[2];
        }

        return sum / classes.length;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1792_MaximumAveragePassRatio_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1792_maximum_average_pass_ratio/java/Solution1792_MaximumAveragePassRatio_Approach1Test.java)
- [`Solution1792_MaximumAveragePassRatio_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1792_maximum_average_pass_ratio/java/Solution1792_MaximumAveragePassRatio_Approach2Test.java)
- [`Solution1792_MaximumAveragePassRatio_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1792_maximum_average_pass_ratio/java/Solution1792_MaximumAveragePassRatio_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
