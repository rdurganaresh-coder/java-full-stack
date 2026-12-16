import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1201_ugly_number_iii/python'))

import pytest

from Solution1201_UglyNumberIii_Approach1 import Solution1201_UglyNumberIii_Approach1


def test_example1():
    assert Solution1201_UglyNumberIii_Approach1().nthUglyNumber(3, 2, 3, 5) == 4


def test_example2():
    assert Solution1201_UglyNumberIii_Approach1().nthUglyNumber(4, 2, 3, 4) == 6


def test_example3():
    assert Solution1201_UglyNumberIii_Approach1().nthUglyNumber(5, 2, 11, 13) == 10
