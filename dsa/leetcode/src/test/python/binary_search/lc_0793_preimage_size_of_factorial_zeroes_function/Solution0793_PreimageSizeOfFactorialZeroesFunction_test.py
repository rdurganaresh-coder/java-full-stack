import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0793_preimage_size_of_factorial_zeroes_function/python'))

import pytest

from Solution0793_PreimageSizeOfFactorialZeroesFunction import Solution0793_PreimageSizeOfFactorialZeroesFunction


def test_example1():
    assert Solution0793_PreimageSizeOfFactorialZeroesFunction().preimageSizeFZF(0) == 5


def test_example2():
    assert Solution0793_PreimageSizeOfFactorialZeroesFunction().preimageSizeFZF(5) == 0


def test_example3():
    assert Solution0793_PreimageSizeOfFactorialZeroesFunction().preimageSizeFZF(3) == 5
