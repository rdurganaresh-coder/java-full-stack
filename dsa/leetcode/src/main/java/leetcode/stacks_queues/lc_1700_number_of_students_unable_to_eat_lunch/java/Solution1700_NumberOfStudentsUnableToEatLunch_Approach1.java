package leetcode.stacks_queues.lc_1700_number_of_students_unable_to_eat_lunch.java;

// Problem: Number of Students Unable to Eat Lunch
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1700 - Number of Students Unable to Eat Lunch (Easy)
 *
 * The school cafeteria offers circular and square sandwiches at lunch break, referred to by numbers 0 and 1
 * respectively. All students stand in a queue. Each student either prefers square or circular sandwiches.
 *
 * The number of sandwiches in the cafeteria is equal to the number of students. The sandwiches are placed
 * in a stack. At each step:
 *
 * - If the student at the front of the queue prefers the sandwich on the top of the stack, they will take
 * it and leave the queue.
 *
 * - Otherwise, they will leave it and go to the queue's end.
 *
 * This continues until none of the queue students want to take the top sandwich and are thus unable to eat.
 *
 * You are given two integer arrays students and sandwiches where sandwiches[i] is the type of the i^th
 * sandwich in the stack (i = 0 is the top of the stack) and students[j] is the preference of the j^th
 * student in the initial queue (j = 0 is the front of the queue). Return the number of students that are
 * unable to eat.
 *
 * Example 1:
 *
 * Input: students = [1,1,0,0], sandwiches = [0,1,0,1]
 * Output: 0
 * Explanation:
 * - Front student leaves the top sandwich and returns to the end of the line making students = [1,0,0,1].
 * - Front student leaves the top sandwich and returns to the end of the line making students = [0,0,1,1].
 * - Front student takes the top sandwich and leaves the line making students = [0,1,1] and sandwiches = [1,0,1].
 * - Front student leaves the top sandwich and returns to the end of the line making students = [1,1,0].
 * - Front student takes the top sandwich and leaves the line making students = [1,0] and sandwiches = [0,1].
 * - Front student leaves the top sandwich and returns to the end of the line making students = [0,1].
 * - Front student takes the top sandwich and leaves the line making students = [1] and sandwiches = [1].
 * - Front student takes the top sandwich and leaves the line making students = [] and sandwiches = [].
 * Hence all students are able to eat.
 *
 * Example 2:
 *
 * Input: students = [1,1,1,0,0,1], sandwiches = [1,0,0,0,1,1]
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= students.length, sandwiches.length <= 100
 *
 * - students.length == sandwiches.length
 *
 * - sandwiches[i] is 0 or 1.
 *
 * - students[i] is 0 or 1.
 */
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
