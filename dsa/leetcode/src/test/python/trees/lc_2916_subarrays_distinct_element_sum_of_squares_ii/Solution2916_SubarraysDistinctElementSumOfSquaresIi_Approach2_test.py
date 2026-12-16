import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2916_subarrays_distinct_element_sum_of_squares_ii/python'))

import pytest

from Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2 import Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2


def test_example1():
    assert Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2().sumCounts([1, 2, 1]) == 15


def test_example2():
    assert Solution2916_SubarraysDistinctElementSumOfSquaresIi_Approach2().sumCounts([2, 2]) == 3
