import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3301_maximize_the_total_height_of_unique_towers/python'))

import pytest

from Solution3301_MaximizeTheTotalHeightOfUniqueTowers import Solution3301_MaximizeTheTotalHeightOfUniqueTowers


def test_example1():
    assert Solution3301_MaximizeTheTotalHeightOfUniqueTowers().maximumTotalSum([2, 3, 4, 3]) == 10


def test_example2():
    assert Solution3301_MaximizeTheTotalHeightOfUniqueTowers().maximumTotalSum([15, 10]) == 25


def test_example3():
    assert Solution3301_MaximizeTheTotalHeightOfUniqueTowers().maximumTotalSum([2, 2, 1]) == -1
