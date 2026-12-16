import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements/python'))

import pytest

from Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1 import Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1


def test_example1():
    assert Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1().countGoodArrays(3, 2, 1) == 4


def test_example2():
    assert Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1().countGoodArrays(4, 2, 2) == 6


def test_example3():
    assert Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1().countGoodArrays(5, 2, 0) == 2
