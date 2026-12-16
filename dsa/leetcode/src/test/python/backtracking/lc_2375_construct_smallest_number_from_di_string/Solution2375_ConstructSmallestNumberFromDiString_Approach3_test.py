import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2375_construct_smallest_number_from_di_string/python'))

import pytest

from Solution2375_ConstructSmallestNumberFromDiString_Approach3 import Solution2375_ConstructSmallestNumberFromDiString_Approach3


def test_example1():
    assert Solution2375_ConstructSmallestNumberFromDiString_Approach3().smallestNumber('IIIDIDDD') == '123549876'


def test_example2():
    assert Solution2375_ConstructSmallestNumberFromDiString_Approach3().smallestNumber('DDD') == '4321'
