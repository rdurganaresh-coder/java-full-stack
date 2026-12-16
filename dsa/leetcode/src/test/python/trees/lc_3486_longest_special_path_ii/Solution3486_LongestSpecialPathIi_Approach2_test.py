import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3486_longest_special_path_ii/python'))

import pytest

from Solution3486_LongestSpecialPathIi_Approach2 import Solution3486_LongestSpecialPathIi_Approach2


def test_example1():
    assert Solution3486_LongestSpecialPathIi_Approach2().longestSpecialPath([[0, 1, 1], [1, 2, 3], [1, 3, 1], [2, 4, 6], [4, 7, 2], [3, 5, 2], [3, 6, 5], [6, 8, 3]], [1, 1, 0, 3, 1, 2, 1, 1, 0]) == [9, 3]


def test_example2():
    assert Solution3486_LongestSpecialPathIi_Approach2().longestSpecialPath([[1, 0, 3], [0, 2, 4], [0, 3, 5]], [1, 1, 0, 2]) == [5, 2]
