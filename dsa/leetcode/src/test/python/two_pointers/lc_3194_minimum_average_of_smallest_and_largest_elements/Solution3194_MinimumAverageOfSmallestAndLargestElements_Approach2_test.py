import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3194_minimum_average_of_smallest_and_largest_elements/python'))

import pytest

from Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2 import Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2


def test_example1():
    assert Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2().minimumAverage([7, 8, 3, 4, 15, 13, 4, 1]) == pytest.approx(5.5, abs=1e-5)


def test_example2():
    assert Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2().minimumAverage([1, 9, 8, 3, 10, 5]) == pytest.approx(5.5, abs=1e-5)


def test_example3():
    assert Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2().minimumAverage([1, 2, 3, 7, 8, 9]) == pytest.approx(5.0, abs=1e-5)
