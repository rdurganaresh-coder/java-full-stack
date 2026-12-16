import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1534_count_good_triplets/python'))

import pytest

from Solution1534_CountGoodTriplets_Approach2 import Solution1534_CountGoodTriplets_Approach2


def test_example1():
    assert Solution1534_CountGoodTriplets_Approach2().countGoodTriplets([3, 0, 1, 1, 9, 7], 7, 2, 3) == 4


def test_example2():
    assert Solution1534_CountGoodTriplets_Approach2().countGoodTriplets([1, 1, 2, 2, 3], 0, 0, 1) == 0
