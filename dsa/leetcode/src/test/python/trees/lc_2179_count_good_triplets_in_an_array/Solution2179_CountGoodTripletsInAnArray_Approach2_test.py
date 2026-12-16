import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2179_count_good_triplets_in_an_array/python'))

import pytest

from Solution2179_CountGoodTripletsInAnArray_Approach2 import Solution2179_CountGoodTripletsInAnArray_Approach2


def test_example1():
    assert Solution2179_CountGoodTripletsInAnArray_Approach2().goodTriplets([2, 0, 1, 3], [0, 1, 2, 3]) == 1


def test_example2():
    assert Solution2179_CountGoodTripletsInAnArray_Approach2().goodTriplets([4, 0, 1, 3, 2], [4, 1, 0, 2, 3]) == 4
