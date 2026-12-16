package leetcode.graphs.lc_1203_sort_items_by_groups_respecting_dependencies.java;

// Problem: Sort Items by Groups Respecting Dependencies
// Approach 3/3: 🌟 99ms | Beats 21.98% || Easy Approach || C++, Java, JavaScript, TypeScript, Python3, Go
// Source: https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1203 - Sort Items by Groups Respecting Dependencies (Hard)
 *
 * There are n items each belonging to zero or one of m groups where group[i] is the group that the i-th
 * item belongs to and it's equal to -1 if the i-th item belongs to no group. The items and the groups are
 * zero indexed. A group can have no item belonging to it.
 *
 * Return a sorted list of the items such that:
 *
 * - The items that belong to the same group are next to each other in the sorted list.
 *
 * - There are some relations between these items where beforeItems[i] is a list containing all the items
 * that should come before the i-th item in the sorted array (to the left of the i-th item).
 *
 * Return any solution if there is more than one solution and return an empty list if there is no solution.
 *
 * Example 1:
 *
 * Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
 * Output: [6,3,4,1,5,2,0,7]
 *
 * Example 2:
 *
 * Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3],[],[4],[]]
 * Output: []
 * Explanation: This is the same as example 1 except that 4 needs to be before 6 in the sorted list.
 *
 * Constraints:
 *
 * - 1 <= m <= n <= 3 * 10^4
 *
 * - group.length == beforeItems.length == n
 *
 * - -1 <= group[i] <= m - 1
 *
 * - 0 <= beforeItems[i].length <= n - 1
 *
 * - 0 <= beforeItems[i][j] <= n - 1
 *
 * - i != beforeItems[i][j]
 *
 * - beforeItems[i] does not contain duplicates elements.
 */
public class Solution1203_SortItemsByGroupsRespectingDependencies_Approach3 {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int newGroup = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = newGroup++;
        }
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < newGroup; i++) groupGraph.add(new ArrayList<>());
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        int[] groupInd = new int[newGroup];
        int[] itemInd = new int[n];
        List<List<Integer>> groupItems = new ArrayList<>();
        for (int i = 0; i < newGroup; i++) groupItems.add(new ArrayList<>());
        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
            for (int pre : beforeItems.get(i)) {
                if (group[pre] == group[i]) {
                    itemGraph.get(pre).add(i);
                    itemInd[i]++;
                } else {
                    groupGraph.get(group[pre]).add(group[i]);
                    groupInd[group[i]]++;
                }
            }
        }
        List<Integer> allGroups = new ArrayList<>();
        for (int i = 0; i < newGroup; i++) allGroups.add(i);
        List<Integer> groupOrder = topo(groupGraph, groupInd, allGroups);
        if (groupOrder.isEmpty()) return new int[0];
        List<Integer> ans = new ArrayList<>();
        for (int g : groupOrder) {
            List<Integer> items = groupItems.get(g);
            List<Integer> itemOrder = topo(itemGraph, itemInd, items);
            if (itemOrder.size() != items.size()) return new int[0];
            ans.addAll(itemOrder);
        }
        int[] res = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) res[i] = ans.get(i);
        return res;
    }
    private List<Integer> topo(List<List<Integer>> g, int[] ind, List<Integer> nodes) {
        Queue<Integer> q = new LinkedList<>();
        for (int u : nodes) if (ind[u] == 0) q.offer(u);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : g.get(u)) {
                if (--ind[v] == 0) q.offer(v);
            }
        }
        return order.size() == nodes.size() ? order : new ArrayList<>();
    }
}
