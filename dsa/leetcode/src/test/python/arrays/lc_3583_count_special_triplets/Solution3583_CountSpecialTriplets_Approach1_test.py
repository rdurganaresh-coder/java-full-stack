import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3583_count_special_triplets/python'))

import pytest

from Solution3583_CountSpecialTriplets_Approach1 import Solution3583_CountSpecialTriplets_Approach1


def test_example1():
    assert Solution3583_CountSpecialTriplets_Approach1().specialTriplets([6, 3, 6]) == 1


def test_example2():
    assert Solution3583_CountSpecialTriplets_Approach1().specialTriplets([0, 1, 0, 0]) == 1


def test_example3():
    assert Solution3583_CountSpecialTriplets_Approach1().specialTriplets([8, 4, 2, 8, 4]) == 2
