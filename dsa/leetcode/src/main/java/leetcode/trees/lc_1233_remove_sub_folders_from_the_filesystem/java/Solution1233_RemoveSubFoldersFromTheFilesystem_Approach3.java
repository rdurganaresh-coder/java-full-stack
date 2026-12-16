package leetcode.trees.lc_1233_remove_sub_folders_from_the_filesystem.java;

// Problem: Remove Sub-Folders from the Filesystem
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/remove-sub-folders-from-the-filesystem/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1233 - Remove Sub-Folders from the Filesystem (Medium)
 *
 * Given a list of folders folder, return the folders after removing all sub-folders in those folders. You
 * may return the answer in any order.
 *
 * If a folder[i] is located within another folder[j], it is called a sub-folder of it. A sub-folder of
 * folder[j] must start with folder[j], followed by a "/". For example, "/a/b" is a sub-folder of "/a", but
 * "/b" is not a sub-folder of "/a/b/c".
 *
 * The format of a path is one or more concatenated strings of the form: '/' followed by one or more
 * lowercase English letters.
 *
 * - For example, "/leetcode" and "/leetcode/problems" are valid paths while an empty string and "/" are not.
 *
 * Example 1:
 *
 * Input: folder = ["/a","/a/b","/c/d","/c/d/e","/c/f"]
 * Output: ["/a","/c/d","/c/f"]
 * Explanation: Folders "/a/b" is a subfolder of "/a" and "/c/d/e" is inside of folder "/c/d" in our filesystem.
 *
 * Example 2:
 *
 * Input: folder = ["/a","/a/b/c","/a/b/d"]
 * Output: ["/a"]
 * Explanation: Folders "/a/b/c" and "/a/b/d" will be removed because they are subfolders of "/a".
 *
 * Example 3:
 *
 * Input: folder = ["/a/b/c","/a/b/ca","/a/b/d"]
 * Output: ["/a/b/c","/a/b/ca","/a/b/d"]
 *
 * Constraints:
 *
 * - 1 <= folder.length <= 4 * 10^4
 *
 * - 2 <= folder[i].length <= 100
 *
 * - folder[i] contains only lowercase letters and '/'.
 *
 * - folder[i] always starts with the character '/'.
 *
 * - Each folder name is unique.
 */
public class Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3 {

    static class TrieNode {

        boolean isEndOfFolder;
        HashMap<String, TrieNode> children;

        TrieNode() {
            this.isEndOfFolder = false;
            this.children = new HashMap<>();
        }
    }

    TrieNode root;

    Solution1233_RemoveSubFoldersFromTheFilesystem_Approach3() {
        this.root = new TrieNode();
    }

    public List<String> removeSubfolders(String[] folder) {
        // Build Trie from folder paths
        for (String path : folder) {
            TrieNode currentNode = root;
            String[] folderNames = path.split("/");

            for (String folderName : folderNames) {
                // Skip empty folder names
                if (folderName.equals("")) continue;
                // Create new node if it doesn't exist
                if (!currentNode.children.containsKey(folderName)) {
                    currentNode.children.put(folderName, new TrieNode());
                }
                currentNode = currentNode.children.get(folderName);
            }
            // Mark the end of the folder path
            currentNode.isEndOfFolder = true;
        }

        // Check each path for subfolders
        List<String> result = new ArrayList<>();
        for (String path : folder) {
            TrieNode currentNode = root;
            String[] folderNames = path.split("/");
            boolean isSubfolder = false;

            for (int i = 0; i < folderNames.length; i++) {
                // Skip empty folder names
                if (folderNames[i].equals("")) continue;

                TrieNode nextNode = currentNode.children.get(folderNames[i]);
                // Check if the current folder path is a subfolder of an
                // existing folder
                if (nextNode.isEndOfFolder && i != folderNames.length - 1) {
                    isSubfolder = true;
                    break; // Found a sub-folder
                }

                currentNode = nextNode;
            }
            // If not a sub-folder, add to the result
            if (!isSubfolder) result.add(path);
        }

        return result;
    }
}
