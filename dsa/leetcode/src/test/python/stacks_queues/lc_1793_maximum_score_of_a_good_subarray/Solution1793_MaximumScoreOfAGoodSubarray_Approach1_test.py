import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1793_maximum_score_of_a_good_subarray/python'))

import pytest

from Solution1793_MaximumScoreOfAGoodSubarray_Approach1 import Solution1793_MaximumScoreOfAGoodSubarray_Approach1


def test_example1():
    assert Solution1793_MaximumScoreOfAGoodSubarray_Approach1().maximumScore([1, 4, 3, 7, 4, 5], 3) == 15


def test_example2():
    assert Solution1793_MaximumScoreOfAGoodSubarray_Approach1().maximumScore([5, 5, 4, 5, 4, 1, 1, 1], 0) == 20
