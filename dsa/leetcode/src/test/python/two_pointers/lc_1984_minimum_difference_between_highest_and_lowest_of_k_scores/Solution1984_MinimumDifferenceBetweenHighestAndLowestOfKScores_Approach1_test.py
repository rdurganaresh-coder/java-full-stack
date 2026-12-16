import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores/python'))

import pytest

from Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1 import Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1


def test_example1():
    assert Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1().minimumDifference([90], 1) == 0


def test_example2():
    assert Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1().minimumDifference([9, 4, 1, 7], 2) == 2
