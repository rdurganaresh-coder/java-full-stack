package leetcode.graphs.lc_1462_course_schedule_iv.java;

// Problem: Course Schedule IV
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/course-schedule-iv/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1462 - Course Schedule IV (Medium)
 *
 * There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1. You are given
 * an array prerequisites where prerequisites[i] = [a_i, b_i] indicates that you must take course a_i first
 * if you want to take course b_i.
 *
 * - For example, the pair [0, 1] indicates that you have to take course 0 before you can take course 1.
 *
 * Prerequisites can also be indirect. If course a is a prerequisite of course b, and course b is a
 * prerequisite of course c, then course a is a prerequisite of course c.
 *
 * You are also given an array queries where queries[j] = [u_j, v_j]. For the j^th query, you should answer
 * whether course u_j is a prerequisite of course v_j or not.
 *
 * Return a boolean array answer, where answer[j] is the answer to the j^th query.
 *
 * Example 1:
 *
 * Input: numCourses = 2, prerequisites = [[1,0]], queries = [[0,1],[1,0]]
 * Output: [false,true]
 * Explanation: The pair [1, 0] indicates that you have to take course 1 before you can take course 0.
 * Course 0 is not a prerequisite of course 1, but the opposite is true.
 *
 * Example 2:
 *
 * Input: numCourses = 2, prerequisites = [], queries = [[1,0],[0,1]]
 * Output: [false,false]
 * Explanation: There are no prerequisites, and each course is independent.
 *
 * Example 3:
 *
 * Input: numCourses = 3, prerequisites = [[1,2],[1,0],[2,0]], queries = [[1,0],[1,2]]
 * Output: [true,true]
 *
 * Constraints:
 *
 * - 2 <= numCourses <= 100
 *
 * - 0 <= prerequisites.length <= (numCourses * (numCourses - 1) / 2)
 *
 * - prerequisites[i].length == 2
 *
 * - 0 <= a_i, b_i <= numCourses - 1
 *
 * - a_i != b_i
 *
 * - All the pairs [a_i, b_i] are unique.
 *
 * - The prerequisites graph has no cycles.
 *
 * - 1 <= queries.length <= 10^4
 *
 * - 0 <= u_i, v_i <= numCourses - 1
 *
 * - u_i != v_i
 */
public class Solution1462_CourseScheduleIv_Approach2 {

    // Iterate over each node and perform BFS starting from it.
    // Mark the starting node as a prerequisite to all the nodes in the BFS
    // traversal.
    private void preprocess(
        int numCourses,
        int[][] prerequisites,
        Map<Integer, List<Integer>> adjList,
        boolean[][] isPrerequisite
    ) {
        for (int i = 0; i < numCourses; i++) {
            Queue<Integer> q = new LinkedList<>();
            q.offer(i);

            while (!q.isEmpty()) {
                int node = q.poll();

                for (int adj : adjList.getOrDefault(node, new ArrayList<>())) {
                    // If we have marked i as a prerequisite of adj it implies we
                    // have visited it. This is equivalent to using a visited
                    // array.
                    if (!isPrerequisite[i][adj]) {
                        isPrerequisite[i][adj] = true;
                        q.offer(adj);
                    }
                }
            }
        }
    }

    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries
    ) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for (int[] edge : prerequisites) {
            adjList
                .computeIfAbsent(edge[0], k -> new ArrayList<>())
                .add(edge[1]);
        }

        boolean[][] isPrerequisite = new boolean[numCourses][numCourses];
        preprocess(numCourses, prerequisites, adjList, isPrerequisite);

        List<Boolean> answer = new ArrayList<>();
        for (int[] query : queries) {
            answer.add(isPrerequisite[query[0]][query[1]]);
        }

        return answer;
    }
}
