import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3267_count_almost_equal_pairs_ii/python'))

import pytest

from Solution3267_CountAlmostEqualPairsIi_Approach2 import Solution3267_CountAlmostEqualPairsIi_Approach2


def test_example1():
    assert Solution3267_CountAlmostEqualPairsIi_Approach2().countPairs([1023, 2310, 2130, 213]) == 4


def test_example2():
    assert Solution3267_CountAlmostEqualPairsIi_Approach2().countPairs([1, 10, 100]) == 3
