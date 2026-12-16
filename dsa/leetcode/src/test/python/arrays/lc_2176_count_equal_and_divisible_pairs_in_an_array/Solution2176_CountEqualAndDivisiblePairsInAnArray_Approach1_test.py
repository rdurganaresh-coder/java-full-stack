import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2176_count_equal_and_divisible_pairs_in_an_array/python'))

import pytest

from Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1 import Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1


def test_example1():
    assert Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1().countPairs([3, 1, 2, 2, 2, 1, 3], 2) == 4


def test_example2():
    assert Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1().countPairs([1, 2, 3, 4], 1) == 0
