<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1700 — Number of Students Unable to Eat Lunch

### *Stacks & Queues · Array, Stack, Queue, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1700** | 🟢 Easy | Array, Stack, Queue, Simulation | [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach1.java`](./Solution1700_NumberOfStudentsUnableToEatLunch_Approach1.java) · [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach2.java`](./Solution1700_NumberOfStudentsUnableToEatLunch_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The school cafeteria offers circular and square sandwiches at lunch break, referred to by numbers `0` and `1` respectively. All students stand in a queue. Each student either prefers square or circular sandwiches.

The number of sandwiches in the cafeteria is equal to the number of students. The sandwiches are placed in a **stack**. At each step:

  * If the student at the front of the queue **prefers** the sandwich on the top of the stack, they will **take it** and leave the queue.
  * Otherwise, they will **leave it** and go to the queue's end.



This continues until none of the queue students want to take the top sandwich and are thus unable to eat.

You are given two integer arrays `students` and `sandwiches` where `sandwiches[i]` is the type of the `i^​​​​​​th` sandwich in the stack (`i = 0` is the top of the stack) and `students[j]` is the preference of the `j^​​​​​​th` student in the initial queue (`j = 0` is the front of the queue). Return _the number of students that are unable to eat._

**Example 1:**
    
    
    **Input:** students = [1,1,0,0], sandwiches = [0,1,0,1]
    **Output:** 0**Explanation:**
    - Front student leaves the top sandwich and returns to the end of the line making students = [1,0,0,1].
    - Front student leaves the top sandwich and returns to the end of the line making students = [0,0,1,1].
    - Front student takes the top sandwich and leaves the line making students = [0,1,1] and sandwiches = [1,0,1].
    - Front student leaves the top sandwich and returns to the end of the line making students = [1,1,0].
    - Front student takes the top sandwich and leaves the line making students = [1,0] and sandwiches = [0,1].
    - Front student leaves the top sandwich and returns to the end of the line making students = [0,1].
    - Front student takes the top sandwich and leaves the line making students = [1] and sandwiches = [1].
    - Front student takes the top sandwich and leaves the line making students = [] and sandwiches = [].
    Hence all students are able to eat.
    

**Example 2:**
    
    
    **Input:** students = [1,1,1,0,0,1], sandwiches = [1,0,0,0,1,1]
    **Output:** 3
    

**Constraints:**

  * `1 <= students.length, sandwiches.length <= 100`
  * `students.length == sandwiches.length`
  * `sandwiches[i]` is `0` or `1`.
  * `students[i]` is `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach1.java`](./Solution1700_NumberOfStudentsUnableToEatLunch_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach #1**
The question states that *"This(the queue) continues until none of the queue students want to take the top sandwich and are thus unable to eat."*. And that\'s what you might want to do!!!
Create a queue and run a loop until
1). either all the sandwiches are taken up *(then return zero)* or
2). no one in the queue is ready to take the top sandwich *(then return the number of students left in the queue)*.

**Approach #2**
Diving a bit into the question, the repetition of the queue indicates a circular fashion. So to check if the sandwich at the top of the stack is going to be consumed we only need to check that if there is a student anywhere in the queue who wants a sandwich of the same type or not.

Also, thinking about the above explanation in **Approach#1**, the point at which we are going to meet the 2nd condition is when there is no student in the queue who wants the sandwich at the top of the stack i.e. either the condition that sandwich of type **1** is at the top and all students in the queue want a sandwich of type **0** or vice versa is true.

Keeping the above two in mind, all we need to do is calculate the no. of students who need the sandwich of type0 and type1 separately, then for every `sandwich[i]` check if there is a student in the queue who need the sandwich of the same type. If yes allocate the sandwich to him and decrease the count of students who want the sandwich of the same type. Else as there is no one in the queue who wants the sandwich, all the remaining students will not be able to eat lunch!

P.S. This was my first post.
Hope you\'ll find the solution useful.
**Happy Coding :)**

_Explanation source: [original post](https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/solutions/987708/)_

```java
import java.util.*;

public class Solution1700_NumberOfStudentsUnableToEatLunch_Approach1 {
    public int countStudents(int[] students, int[] sandwiches) {
        int len = students.length; // Sandwiches will be the same length
        Queue<Integer> studentQueue = new LinkedList<>();
        Stack<Integer> sandwichStack = new Stack<>();
        
        // Add students and sandwiches to the queue and stack
        for (int i = 0; i < len; i++) {
            sandwichStack.push(sandwiches[len - i - 1]);
            studentQueue.offer(students[i]);
        }

        // Simulate the lunch process by serving sandwiches 
        // or sending students to the back of the queue.
        int lastServed = 0;
        while (studentQueue.size() > 0 && lastServed < studentQueue.size()) {
            if (sandwichStack.peek() == studentQueue.peek()) {
                sandwichStack.pop(); // Serve sandwich
                studentQueue.poll(); // Student leaves queue
                lastServed = 0;
            } else {
                // Student moves to back of queue
                studentQueue.offer(studentQueue.poll()); 
                lastServed++;
            }
        }

        // Remaining students in queue are unserved students
        return studentQueue.size();    
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach2.java`](./Solution1700_NumberOfStudentsUnableToEatLunch_Approach2.java)

```java
import java.util.*;

public class Solution1700_NumberOfStudentsUnableToEatLunch_Approach2 {
    public int countStudents(int[] students, int[] sandwiches) {
        int circleStudentCount = 0;
        int squareStudentCount = 0;

        // Count the number of students who want each type of sandwich
        for (int student : students) {
            if (student == 0) {
                circleStudentCount++;
            } else {
                squareStudentCount++;
            }
        }

        // Serve sandwiches to students
        for (int sandwich : sandwiches) {
            // No student wants the circle sandwich on top of the stack
            if (sandwich == 0 && circleStudentCount == 0) {
                return squareStudentCount;
            }
            // No student wants the square sandwich on top of the stack
            if (sandwich == 1 && squareStudentCount == 0) {
                return circleStudentCount;
            }
            // Decrement the count of the served sandwich type
            if (sandwich == 0) {
                circleStudentCount--;
            } else {
                squareStudentCount--;
            }
        }
        // Every student received a sandwich
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1700_number_of_students_unable_to_eat_lunch/java/Solution1700_NumberOfStudentsUnableToEatLunch_Approach1Test.java)
- [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1700_number_of_students_unable_to_eat_lunch/java/Solution1700_NumberOfStudentsUnableToEatLunch_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
