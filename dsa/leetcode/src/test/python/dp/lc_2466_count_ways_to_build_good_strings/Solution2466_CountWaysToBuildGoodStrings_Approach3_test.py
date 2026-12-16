import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2466_count_ways_to_build_good_strings/python'))

import pytest

from Solution2466_CountWaysToBuildGoodStrings_Approach3 import Solution2466_CountWaysToBuildGoodStrings_Approach3


def test_example1():
    assert Solution2466_CountWaysToBuildGoodStrings_Approach3().countGoodStrings(3, 3, 1, 1) == 8


def test_example2():
    assert Solution2466_CountWaysToBuildGoodStrings_Approach3().countGoodStrings(2, 3, 1, 2) == 5
