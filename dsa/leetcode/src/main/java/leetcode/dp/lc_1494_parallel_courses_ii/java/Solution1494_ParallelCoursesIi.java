package leetcode.dp.lc_1494_parallel_courses_ii.java;

// Problem: Parallel Courses II
// Approach 1/1: Dynamic Programming with Bitmasking [Easy to understand] 
// Source: https://leetcode.com/problems/parallel-courses-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1494 - Parallel Courses II (Hard)
 *
 * You are given an integer n, which indicates that there are n courses labeled from 1 to n. You are also
 * given an array relations where relations[i] = [prevCourse_i, nextCourse_i], representing a prerequisite
 * relationship between course prevCourse_i and course nextCourse_i: course prevCourse_i has to be taken
 * before course nextCourse_i. Also, you are given the integer k.
 *
 * In one semester, you can take at most k courses as long as you have taken all the prerequisites in the
 * previous semesters for the courses you are taking.
 *
 * Return the minimum number of semesters needed to take all courses. The testcases will be generated such
 * that it is possible to take every course.
 *
 * Example 1:
 *
 * Input: n = 4, relations = [[2,1],[3,1],[1,4]], k = 2
 * Output: 3
 * Explanation: The figure above represents the given graph.
 * In the first semester, you can take courses 2 and 3.
 * In the second semester, you can take course 1.
 * In the third semester, you can take course 4.
 *
 * Example 2:
 *
 * Input: n = 5, relations = [[2,1],[3,1],[4,1],[1,5]], k = 2
 * Output: 4
 * Explanation: The figure above represents the given graph.
 * In the first semester, you can only take courses 2 and 3 since you cannot take more than two per semester.
 * In the second semester, you can take course 4.
 * In the third semester, you can take course 1.
 * In the fourth semester, you can take course 5.
 *
 * Constraints:
 *
 * - 1 <= n <= 15
 *
 * - 1 <= k <= n
 *
 * - 0 <= relations.length <= n * (n-1) / 2
 *
 * - relations[i].length == 2
 *
 * - 1 <= prevCourse_i, nextCourse_i <= n
 *
 * - prevCourse_i != nextCourse_i
 *
 * - All the pairs [prevCourse_i, nextCourse_i] are unique.
 *
 * - The given graph is a directed acyclic graph.
 */
public class Solution1494_ParallelCoursesIi {
    private List<List<Integer>> graph;
    int []inDegree;
    int []cache;
    private void buildGraph(int n, int [][]relations) {
        for(int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for(int []relation : relations) {
            int from = relation[0] - 1, to = relation[1] - 1;
            inDegree[to] += 1;
            graph.get(from).add(to);
        }
    }

    List<List<Integer>> kCombinations;
    // Generates K combinations for courses
    private void generateKCombinations(int index, List<Integer> courses, int k, List<Integer> buckets) {
        if(k >= courses.size()) { kCombinations.add(new ArrayList<>(courses)); return; }
        if(buckets.size() == k) { kCombinations.add(new ArrayList<>(buckets)); return; }
        
        for(int i = index; i < courses.size(); i += 1) {
            buckets.add(courses.get(i));
            generateKCombinations(i + 1, courses, k, buckets);
            buckets.remove(buckets.size() - 1);
        } 
    }

    private int minNumberOfSemesters(int currentMask, int []inDegree, int n, int k) {
        // Base case: none of the courses are available
        if((currentMask + 1) == (1 << n)) return 0;
        if(cache[currentMask] != -1) return cache[currentMask];
        List<Integer> availableCourses = new ArrayList<>();
        for(int i = 0; i < n; i += 1) {
            // if course is available and inDegree is 0
            if(inDegree[i] == 0 && ((currentMask >> i) & 1) == 0) {  availableCourses.add(i); }
        }
        int minSemesters = Integer.MAX_VALUE;
        kCombinations = new ArrayList<>();
        generateKCombinations(0, availableCourses, k, new ArrayList<>());
        for(List<Integer> combinations : kCombinations) {
            int newMask = currentMask;
            int []newIndegree = new int[n];
            for(int i = 0; i < n; i += 1) { newIndegree[i] = inDegree[i]; }
            for(int combination : combinations) {
                newMask |= (1 << combination);
                for(int child : graph.get(combination)) {
                    newIndegree[child] -= 1;
                }
            }
            minSemesters = Math.min(minSemesters, 1 + minNumberOfSemesters(newMask, newIndegree, n, k));
        }
        return cache[currentMask] = minSemesters;
    }



    public int minNumberOfSemesters(int n, int[][] relations, int k) {
        graph = new ArrayList<>();
        inDegree = new int[n];
        cache = new int[1 << n];
        Arrays.fill(cache, -1);
        buildGraph(n, relations);
        int currentMask = 0; // 0 => all courses are available
        return minNumberOfSemesters(currentMask, inDegree, n, k);
    }
}
