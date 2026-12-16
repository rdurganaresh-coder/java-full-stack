import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0539_minimum_time_difference/python'))

import pytest

from Solution0539_MinimumTimeDifference_Approach1 import Solution0539_MinimumTimeDifference_Approach1


def test_example1():
    assert Solution0539_MinimumTimeDifference_Approach1().findMinDifference(['23:59', '00:00']) == 1


def test_example2():
    assert Solution0539_MinimumTimeDifference_Approach1().findMinDifference(['00:00', '23:59', '00:00']) == 0
