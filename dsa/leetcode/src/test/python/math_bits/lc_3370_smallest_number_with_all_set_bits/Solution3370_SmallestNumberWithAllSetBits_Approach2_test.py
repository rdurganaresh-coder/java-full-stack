import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3370_smallest_number_with_all_set_bits/python'))

import pytest

from Solution3370_SmallestNumberWithAllSetBits_Approach2 import Solution3370_SmallestNumberWithAllSetBits_Approach2


def test_example1():
    assert Solution3370_SmallestNumberWithAllSetBits_Approach2().smallestNumber(5) == 7


def test_example2():
    assert Solution3370_SmallestNumberWithAllSetBits_Approach2().smallestNumber(10) == 15


def test_example3():
    assert Solution3370_SmallestNumberWithAllSetBits_Approach2().smallestNumber(3) == 3
