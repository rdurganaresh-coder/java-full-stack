import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0553_optimal_division/python'))

import pytest

from Solution0553_OptimalDivision import Solution0553_OptimalDivision


def test_example1():
    assert Solution0553_OptimalDivision().optimalDivision([1000, 100, 10, 2]) == '1000/(100/10/2)'


def test_example2():
    assert Solution0553_OptimalDivision().optimalDivision([2, 3, 4]) == '2/(3/4)'
