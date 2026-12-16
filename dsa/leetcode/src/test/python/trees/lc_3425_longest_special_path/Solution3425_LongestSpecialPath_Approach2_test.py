import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3425_longest_special_path/python'))

import pytest

from Solution3425_LongestSpecialPath_Approach2 import Solution3425_LongestSpecialPath_Approach2


def test_example1():
    assert Solution3425_LongestSpecialPath_Approach2().longestSpecialPath([[0, 1, 2], [1, 2, 3], [1, 3, 5], [1, 4, 4], [2, 5, 6]], [2, 1, 2, 1, 3, 1]) == [6, 2]


def test_example2():
    assert Solution3425_LongestSpecialPath_Approach2().longestSpecialPath([[1, 0, 8]], [2, 2]) == [0, 1]
