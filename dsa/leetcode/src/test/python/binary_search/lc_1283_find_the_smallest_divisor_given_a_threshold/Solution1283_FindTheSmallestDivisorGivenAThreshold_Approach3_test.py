import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1283_find_the_smallest_divisor_given_a_threshold/python'))

import pytest

from Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3 import Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3


def test_example1():
    assert Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3().smallestDivisor([1, 2, 5, 9], 6) == 5


def test_example2():
    assert Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3().smallestDivisor([44, 22, 33, 11, 1], 5) == 44
