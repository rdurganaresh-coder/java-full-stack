import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1995_count_special_quadruplets/python'))

import pytest

from Solution1995_CountSpecialQuadruplets import Solution1995_CountSpecialQuadruplets


def test_example1():
    assert Solution1995_CountSpecialQuadruplets().countQuadruplets([1, 2, 3, 6]) == 1


def test_example2():
    assert Solution1995_CountSpecialQuadruplets().countQuadruplets([3, 3, 6, 4, 5]) == 0


def test_example3():
    assert Solution1995_CountSpecialQuadruplets().countQuadruplets([1, 1, 1, 3, 5]) == 4
