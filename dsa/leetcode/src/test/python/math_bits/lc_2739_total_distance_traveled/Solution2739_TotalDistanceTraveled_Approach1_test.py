import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2739_total_distance_traveled/python'))

import pytest

from Solution2739_TotalDistanceTraveled_Approach1 import Solution2739_TotalDistanceTraveled_Approach1


def test_example1():
    assert Solution2739_TotalDistanceTraveled_Approach1().distanceTraveled(5, 10) == 60


def test_example2():
    assert Solution2739_TotalDistanceTraveled_Approach1().distanceTraveled(1, 2) == 10
