package leetcode.trees.lc_1948_delete_duplicate_folders_in_system.java;

// Problem: Delete Duplicate Folders in System
// Approach 3/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
// Source: https://leetcode.com/problems/delete-duplicate-folders-in-system/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1948 - Delete Duplicate Folders in System (Hard)
 *
 * Due to a bug, there are many duplicate folders in a file system. You are given a 2D array paths, where
 * paths[i] is an array representing an absolute path to the i^th folder in the file system.
 *
 * - For example, ["one", "two", "three"] represents the path "/one/two/three".
 *
 * Two folders (not necessarily on the same level) are identical if they contain the same non-empty set of
 * identical subfolders and underlying subfolder structure. The folders do not need to be at the root level
 * to be identical. If two or more folders are identical, then mark the folders as well as all their
 * subfolders.
 *
 * - For example, folders "/a" and "/b" in the file structure below are identical. They (as well as their
 * subfolders) should all be marked:
 *
 * - /a
 *
 * - /a/x
 *
 * - /a/x/y
 *
 * - /a/z
 *
 * - /b
 *
 * - /b/x
 *
 * - /b/x/y
 *
 * - /b/z
 *
 * - However, if the file structure also included the path "/b/w", then the folders "/a" and "/b" would not
 * be identical. Note that "/a/x" and "/b/x" would still be considered identical even with the added folder.
 *
 * Once all the identical folders and their subfolders have been marked, the file system will delete all of
 * them. The file system only runs the deletion once, so any folders that become identical after the initial
 * deletion are not deleted.
 *
 * Return the 2D array ans containing the paths of the remaining folders after deleting all the marked
 * folders. The paths may be returned in any order.
 *
 * Example 1:
 *
 * Input: paths = [["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]
 * Output: [["d"],["d","a"]]
 * Explanation: The file structure is as shown.
 * Folders "/a" and "/c" (and their subfolders) are marked for deletion because they both contain an empty
 * folder named "b".
 *
 * Example 2:
 *
 * Input: paths = [["a"],["c"],["a","b"],["c","b"],["a","b","x"],["a","b","x","y"],["w"],["w","y"]]
 * Output: [["c"],["c","b"],["a"],["a","b"]]
 * Explanation: The file structure is as shown.
 * Folders "/a/b/x" and "/w" (and their subfolders) are marked for deletion because they both contain an
 * empty folder named "y".
 * Note that folders "/a" and "/c" are identical after the deletion, but they are not deleted because they
 * were not marked beforehand.
 *
 * Example 3:
 *
 * Input: paths = [["a","b"],["c","d"],["c"],["a"]]
 * Output: [["c"],["c","d"],["a"],["a","b"]]
 * Explanation: All folders are unique in the file system.
 * Note that the returned array can be in a different order as the order does not matter.
 *
 * Constraints:
 *
 * - 1 <= paths.length <= 2 * 10^4
 *
 * - 1 <= paths[i].length <= 500
 *
 * - 1 <= paths[i][j].length <= 10
 *
 * - 1 <= sum(paths[i][j].length) <= 2 * 10^5
 *
 * - path[i][j] consists of lowercase English letters.
 *
 * - No two paths lead to the same folder.
 *
 * - For any folder not at the root level, its parent folder will also be in the input.
 */
public class Solution1948_DeleteDuplicateFoldersInSystem_Approach3 {
    static class Node {
        Map<String, Node> children = new TreeMap<>();
        boolean deleted = false;
    }

    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Node root = new Node();

        for (List<String> path : paths) {
            Node curr = root;
            for (String name : path) {
                curr = curr.children.computeIfAbsent(name, k -> new Node());
            }
        }

        Map<String, List<Node>> map = new HashMap<>();
        encode(root, map);

        for (List<Node> group : map.values()) {
            if (group.size() > 1) {
                for (Node n : group) {
                    n.deleted = true;
                }
            }
        }

        List<List<String>> result = new ArrayList<>();
        collect(root, new ArrayList<>(), result);
        return result;
    }

    private String encode(Node node, Map<String, List<Node>> map) {
        if (node.children.isEmpty()) return "()";

        List<String> parts = new ArrayList<>();
        for (Map.Entry<String, Node> entry : node.children.entrySet()) {
            String sub = encode(entry.getValue(), map);
            parts.add(entry.getKey() + sub);
        }
        Collections.sort(parts);
        String sign = "(" + String.join("", parts) + ")";
        map.computeIfAbsent(sign, k -> new ArrayList<>()).add(node);
        return sign;
    }

    private void collect(Node node, List<String> path, List<List<String>> res) {
        for (Map.Entry<String, Node> entry : node.children.entrySet()) {
            if (entry.getValue().deleted) continue;
            path.add(entry.getKey());
            res.add(new ArrayList<>(path));
            collect(entry.getValue(), path, res);
            path.remove(path.size() - 1);
        }
    }
}
