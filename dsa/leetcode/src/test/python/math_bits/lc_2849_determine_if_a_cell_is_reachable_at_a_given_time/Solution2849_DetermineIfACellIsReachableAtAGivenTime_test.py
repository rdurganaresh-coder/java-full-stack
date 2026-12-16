import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2849_determine_if_a_cell_is_reachable_at_a_given_time/python'))

import pytest

from Solution2849_DetermineIfACellIsReachableAtAGivenTime import Solution2849_DetermineIfACellIsReachableAtAGivenTime


def test_example1():
    assert Solution2849_DetermineIfACellIsReachableAtAGivenTime().isReachableAtTime(2, 4, 7, 7, 6) == True


def test_example2():
    assert Solution2849_DetermineIfACellIsReachableAtAGivenTime().isReachableAtTime(3, 1, 7, 3, 3) == False
