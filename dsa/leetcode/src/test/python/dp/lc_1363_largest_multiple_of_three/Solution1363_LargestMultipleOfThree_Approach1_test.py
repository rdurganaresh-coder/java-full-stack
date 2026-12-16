import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1363_largest_multiple_of_three/python'))

import pytest

from Solution1363_LargestMultipleOfThree_Approach1 import Solution1363_LargestMultipleOfThree_Approach1


def test_example1():
    assert Solution1363_LargestMultipleOfThree_Approach1().largestMultipleOfThree([8, 1, 9]) == '981'


def test_example2():
    assert Solution1363_LargestMultipleOfThree_Approach1().largestMultipleOfThree([8, 6, 7, 1, 0]) == '8760'


def test_example3():
    assert Solution1363_LargestMultipleOfThree_Approach1().largestMultipleOfThree([1]) == ''
