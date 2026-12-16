import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1497_check_if_array_pairs_are_divisible_by_k/python'))

import pytest

from Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3 import Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3


def test_example1():
    assert Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3().canArrange([1, 2, 3, 4, 5, 10, 6, 7, 8, 9], 5) == True


def test_example2():
    assert Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3().canArrange([1, 2, 3, 4, 5, 6], 7) == True


def test_example3():
    assert Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3().canArrange([1, 2, 3, 4, 5, 6], 10) == False
