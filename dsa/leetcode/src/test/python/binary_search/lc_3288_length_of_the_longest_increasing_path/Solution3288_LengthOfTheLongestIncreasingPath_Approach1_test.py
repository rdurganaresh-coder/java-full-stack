import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3288_length_of_the_longest_increasing_path/python'))

import pytest

from Solution3288_LengthOfTheLongestIncreasingPath_Approach1 import Solution3288_LengthOfTheLongestIncreasingPath_Approach1


def test_example1():
    assert Solution3288_LengthOfTheLongestIncreasingPath_Approach1().maxPathLength([[3, 1], [2, 2], [4, 1], [0, 0], [5, 3]], 1) == 3


def test_example2():
    assert Solution3288_LengthOfTheLongestIncreasingPath_Approach1().maxPathLength([[2, 1], [7, 0], [5, 6]], 2) == 2
