import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2972_count_the_number_of_incremovable_subarrays_ii/python'))

import pytest

from Solution2972_CountTheNumberOfIncremovableSubarraysIi import Solution2972_CountTheNumberOfIncremovableSubarraysIi


def test_example1():
    assert Solution2972_CountTheNumberOfIncremovableSubarraysIi().incremovableSubarrayCount([1, 2, 3, 4]) == 10


def test_example2():
    assert Solution2972_CountTheNumberOfIncremovableSubarraysIi().incremovableSubarrayCount([6, 5, 7, 8]) == 7


def test_example3():
    assert Solution2972_CountTheNumberOfIncremovableSubarraysIi().incremovableSubarrayCount([8, 7, 6, 6]) == 3
