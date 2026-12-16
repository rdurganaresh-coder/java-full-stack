package leetcode.trees.lc_1233_remove_sub_folders_from_the_filesystem.java;

// Problem: Remove Sub-Folders from the Filesystem
// Approach 2/3: Official Editorial #2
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
public class Solution1233_RemoveSubFoldersFromTheFilesystem_Approach2 {

    public List<String> removeSubfolders(String[] folder) {
        // Sort the folders alphabetically
        Arrays.sort(folder);

        // Initialize the result list and add the first folder
        List<String> result = new ArrayList<>();
        result.add(folder[0]);

        // Iterate through each folder and check if it's a sub-folder of the last added folder in the result
        for (int i = 1; i < folder.length; i++) {
            String lastFolder = result.get(result.size() - 1);
            lastFolder += '/';

            // Check if the current folder starts with the last added folder path
            if (!folder[i].startsWith(lastFolder)) {
                result.add(folder[i]);
            }
        }

        // Return the result containing only non-sub-folders
        return result;
    }
}
