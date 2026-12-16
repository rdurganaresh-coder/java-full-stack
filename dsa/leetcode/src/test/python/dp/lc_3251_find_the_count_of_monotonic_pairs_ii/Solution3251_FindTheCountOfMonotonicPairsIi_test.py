import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3251_find_the_count_of_monotonic_pairs_ii/python'))

import pytest

from Solution3251_FindTheCountOfMonotonicPairsIi import Solution3251_FindTheCountOfMonotonicPairsIi


def test_example1():
    assert Solution3251_FindTheCountOfMonotonicPairsIi().countOfPairs([2, 3, 2]) == 4


def test_example2():
    assert Solution3251_FindTheCountOfMonotonicPairsIi().countOfPairs([5, 5, 5, 5]) == 126
