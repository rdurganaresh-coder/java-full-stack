import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1004_max_consecutive_ones_iii/python'))

import pytest

from Solution1004_MaxConsecutiveOnesIii_Approach2 import Solution1004_MaxConsecutiveOnesIii_Approach2


def test_example1():
    assert Solution1004_MaxConsecutiveOnesIii_Approach2().longestOnes([1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], 2) == 6


def test_example2():
    assert Solution1004_MaxConsecutiveOnesIii_Approach2().longestOnes([0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1], 3) == 10
