import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0719_find_k_th_smallest_pair_distance/python'))

import pytest

from Solution0719_FindKThSmallestPairDistance_Approach3 import Solution0719_FindKThSmallestPairDistance_Approach3


def test_example1():
    assert Solution0719_FindKThSmallestPairDistance_Approach3().smallestDistancePair([1, 3, 1], 1) == 0


def test_example2():
    assert Solution0719_FindKThSmallestPairDistance_Approach3().smallestDistancePair([1, 1, 1], 2) == 0


def test_example3():
    assert Solution0719_FindKThSmallestPairDistance_Approach3().smallestDistancePair([1, 6, 1], 3) == 5
