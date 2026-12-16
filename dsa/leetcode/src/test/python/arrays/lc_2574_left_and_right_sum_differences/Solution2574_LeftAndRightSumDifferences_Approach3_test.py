import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2574_left_and_right_sum_differences/python'))

import pytest

from Solution2574_LeftAndRightSumDifferences_Approach3 import Solution2574_LeftAndRightSumDifferences_Approach3


def test_example1():
    assert Solution2574_LeftAndRightSumDifferences_Approach3().leftRightDifference([10, 4, 8, 3]) == [15, 1, 11, 22]


def test_example2():
    assert Solution2574_LeftAndRightSumDifferences_Approach3().leftRightDifference([1]) == [0]
