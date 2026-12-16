import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2867_count_valid_paths_in_a_tree/python'))

import pytest

from Solution2867_CountValidPathsInATree_Approach2 import Solution2867_CountValidPathsInATree_Approach2


def test_example1():
    assert Solution2867_CountValidPathsInATree_Approach2().countPaths(5, [[1, 2], [1, 3], [2, 4], [2, 5]]) == 4


def test_example2():
    assert Solution2867_CountValidPathsInATree_Approach2().countPaths(6, [[1, 2], [1, 3], [2, 4], [3, 5], [3, 6]]) == 6
