import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1537_get_the_maximum_score/python'))

import pytest

from Solution1537_GetTheMaximumScore_Approach1 import Solution1537_GetTheMaximumScore_Approach1


def test_example1():
    assert Solution1537_GetTheMaximumScore_Approach1().maxSum([2, 4, 5, 8, 10], [4, 6, 8, 9]) == 30


def test_example2():
    assert Solution1537_GetTheMaximumScore_Approach1().maxSum([1, 3, 5, 7, 9], [3, 5, 100]) == 109


def test_example3():
    assert Solution1537_GetTheMaximumScore_Approach1().maxSum([1, 2, 3, 4, 5], [6, 7, 8, 9, 10]) == 40
