import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0041_first_missing_positive/python'))

import pytest

from Solution0041_FirstMissingPositive_Approach1 import Solution0041_FirstMissingPositive_Approach1


def test_example1():
    assert Solution0041_FirstMissingPositive_Approach1().firstMissingPositive([1, 2, 0]) == 3


def test_example2():
    assert Solution0041_FirstMissingPositive_Approach1().firstMissingPositive([3, 4, -1, 1]) == 2


def test_example3():
    assert Solution0041_FirstMissingPositive_Approach1().firstMissingPositive([7, 8, 9, 11, 12]) == 1
