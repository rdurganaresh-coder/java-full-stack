import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2163_minimum_difference_in_sums_after_removal_of_elements/python'))

import pytest

from Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2 import Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2


def test_example1():
    assert Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2().minimumDifference([3, 1, 2]) == -1


def test_example2():
    assert Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2().minimumDifference([7, 9, 5, 8, 1, 3]) == 1
