import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1718_construct_the_lexicographically_largest_valid_sequence/python'))

import pytest

from Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2 import Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2


def test_example1():
    assert Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2().constructDistancedSequence(3) == [3, 1, 2, 3, 2]


def test_example2():
    assert Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2().constructDistancedSequence(5) == [5, 3, 1, 4, 3, 5, 2, 4, 2]
