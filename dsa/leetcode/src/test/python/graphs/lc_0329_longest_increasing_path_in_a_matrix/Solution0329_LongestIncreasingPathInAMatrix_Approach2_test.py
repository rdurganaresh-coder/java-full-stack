import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0329_longest_increasing_path_in_a_matrix/python'))

import pytest

from Solution0329_LongestIncreasingPathInAMatrix_Approach2 import Solution0329_LongestIncreasingPathInAMatrix_Approach2


def test_example1():
    assert Solution0329_LongestIncreasingPathInAMatrix_Approach2().longestIncreasingPath([[9, 9, 4], [6, 6, 8], [2, 1, 1]]) == 4


def test_example2():
    assert Solution0329_LongestIncreasingPathInAMatrix_Approach2().longestIncreasingPath([[3, 4, 5], [3, 2, 6], [2, 2, 1]]) == 4


def test_example3():
    assert Solution0329_LongestIncreasingPathInAMatrix_Approach2().longestIncreasingPath([[1]]) == 1
