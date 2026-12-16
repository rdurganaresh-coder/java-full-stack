import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3557_find_maximum_number_of_non_intersecting_substrings/python'))

import pytest

from Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2 import Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2


def test_example1():
    assert Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2().maxSubstrings('abcdeafdef') == 2


def test_example2():
    assert Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach2().maxSubstrings('bcdaaaab') == 1
