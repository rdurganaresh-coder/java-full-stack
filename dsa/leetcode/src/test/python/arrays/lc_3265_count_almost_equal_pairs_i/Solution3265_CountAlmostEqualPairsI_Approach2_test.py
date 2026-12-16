import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3265_count_almost_equal_pairs_i/python'))

import pytest

from Solution3265_CountAlmostEqualPairsI_Approach2 import Solution3265_CountAlmostEqualPairsI_Approach2


def test_example1():
    assert Solution3265_CountAlmostEqualPairsI_Approach2().countPairs([3, 12, 30, 17, 21]) == 2


def test_example2():
    assert Solution3265_CountAlmostEqualPairsI_Approach2().countPairs([1, 1, 1, 1, 1]) == 10


def test_example3():
    assert Solution3265_CountAlmostEqualPairsI_Approach2().countPairs([123, 231]) == 0
