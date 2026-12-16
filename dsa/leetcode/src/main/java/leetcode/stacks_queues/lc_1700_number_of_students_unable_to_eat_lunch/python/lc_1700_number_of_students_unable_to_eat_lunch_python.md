[← Back to Stacks & Queues](../../README.md)

# 🧩 #1700 — Number of Students Unable to Eat Lunch (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1700_number_of_students_unable_to_eat_lunch/Solution1700_NumberOfStudentsUnableToEatLunch_Approach1_test.py) · [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1700_number_of_students_unable_to_eat_lunch/Solution1700_NumberOfStudentsUnableToEatLunch_Approach2_test.py) · [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1700_number_of_students_unable_to_eat_lunch/Solution1700_NumberOfStudentsUnableToEatLunch_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach1.py`](./Solution1700_NumberOfStudentsUnableToEatLunch_Approach1.py)

```python
class Solution1700_NumberOfStudentsUnableToEatLunch_Approach1:
    def countStudents(self, students: List[int], sandwiches: List[int]) -> int:
        length = len(students) # Sandwiches will be the same length
        student_queue = deque()
        sandwich_stack = []

        # Add students and sandwiches to the queue and stack
        for i in range(length):
            sandwich_stack.append(sandwiches[length - i - 1])
            student_queue.append(students[i])

        # Simulate the lunch process by serving sandwiches
        # or sending students to the back of the queue.
        last_served = 0
        while len(student_queue) > 0 and last_served < len(student_queue):
            if sandwich_stack[-1] == student_queue[0]:
                sandwich_stack.pop()  # Serve sandwich
                student_queue.popleft()  # Student leaves queue
                last_served = 0
            else:
                # Student moves to back of queue
                student_queue.append(student_queue.popleft())  
                last_served += 1

        # Remaining students in queue are unserved students
        return len(student_queue)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach2.py`](./Solution1700_NumberOfStudentsUnableToEatLunch_Approach2.py)

```python
class Solution1700_NumberOfStudentsUnableToEatLunch_Approach2:
    def countStudents(self, students: List[int], sandwiches: List[int]) -> int:
        circle_student_count = 0
        square_student_count = 0

        # Count the number of students who want each type of sandwich
        for student in students:
            if student == 0:
                circle_student_count += 1
            else:
                square_student_count += 1

        # Serve sandwiches to students
        for sandwich in sandwiches:

            # No student wants the circle sandwich on top of the stack
            if sandwich == 0 and circle_student_count == 0:
                return square_student_count

            # No student wants the square sandwich on top of the stack
            if sandwich == 1 and square_student_count == 0:
                return circle_student_count

            # Decrement the count of the served sandwich type
            if sandwich == 0:
                circle_student_count -= 1
            else:
                square_student_count -= 1

        # Every student received a sandwich
        return 0
```

### 🐍 Python 3: NeetCode Python — [`Solution1700_NumberOfStudentsUnableToEatLunch_Approach3.py`](./Solution1700_NumberOfStudentsUnableToEatLunch_Approach3.py)

```python
class Solution1700_NumberOfStudentsUnableToEatLunch_Approach3:
    def countStudents(self, students: List[int], sandwiches: List[int]) -> int:
        num_of_students_back_in_line = 0
        while num_of_students_back_in_line != len(students):
            curr_student = students.pop(0)
            if curr_student == sandwiches[0]:
                sandwiches.pop(0)
                num_of_students_back_in_line = 0
            else:
                students.append(curr_student)
                num_of_students_back_in_line += 1
        return len(students)
```
