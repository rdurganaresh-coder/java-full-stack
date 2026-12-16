import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1923_longest_common_subpath/python'))

import pytest

from Solution1923_LongestCommonSubpath_Approach1 import Solution1923_LongestCommonSubpath_Approach1


def test_example1():
    assert Solution1923_LongestCommonSubpath_Approach1().longestCommonSubpath(3, [[0], [1], [2]]) == 0
