import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1288_remove_covered_intervals/python'))

import pytest

from Solution1288_RemoveCoveredIntervals_Approach3 import Solution1288_RemoveCoveredIntervals_Approach3


def test_example1():
    assert Solution1288_RemoveCoveredIntervals_Approach3().removeCoveredIntervals([[1, 4], [3, 6], [2, 8]]) == 2


def test_example2():
    assert Solution1288_RemoveCoveredIntervals_Approach3().removeCoveredIntervals([[1, 4], [2, 3]]) == 1
