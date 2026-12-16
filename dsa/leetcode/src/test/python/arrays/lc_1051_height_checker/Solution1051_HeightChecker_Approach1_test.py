import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1051_height_checker/python'))

import pytest

from Solution1051_HeightChecker_Approach1 import Solution1051_HeightChecker_Approach1


def test_example1():
    assert Solution1051_HeightChecker_Approach1().heightChecker([1, 1, 4, 2, 1, 3]) == 3


def test_example2():
    assert Solution1051_HeightChecker_Approach1().heightChecker([5, 1, 2, 3, 4]) == 5


def test_example3():
    assert Solution1051_HeightChecker_Approach1().heightChecker([1, 2, 3, 4, 5]) == 0
