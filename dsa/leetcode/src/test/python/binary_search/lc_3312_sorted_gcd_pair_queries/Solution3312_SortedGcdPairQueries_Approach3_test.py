import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3312_sorted_gcd_pair_queries/python'))

import pytest

from Solution3312_SortedGcdPairQueries_Approach3 import Solution3312_SortedGcdPairQueries_Approach3


def test_example1():
    assert Solution3312_SortedGcdPairQueries_Approach3().gcdValues([2, 3, 4], [0, 2, 2]) == [1, 2, 2]


def test_example2():
    assert Solution3312_SortedGcdPairQueries_Approach3().gcdValues([4, 4, 2, 1], [5, 3, 1, 0]) == [4, 2, 1, 1]


def test_example3():
    assert Solution3312_SortedGcdPairQueries_Approach3().gcdValues([2, 2], [0, 0]) == [2, 2]
