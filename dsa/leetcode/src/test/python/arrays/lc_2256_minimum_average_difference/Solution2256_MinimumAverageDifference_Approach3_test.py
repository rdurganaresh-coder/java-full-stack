import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2256_minimum_average_difference/python'))

import pytest

from Solution2256_MinimumAverageDifference_Approach3 import Solution2256_MinimumAverageDifference_Approach3


def test_example1():
    assert Solution2256_MinimumAverageDifference_Approach3().minimumAverageDifference([2, 5, 3, 9, 5, 3]) == 3


def test_example2():
    assert Solution2256_MinimumAverageDifference_Approach3().minimumAverageDifference([0]) == 0
