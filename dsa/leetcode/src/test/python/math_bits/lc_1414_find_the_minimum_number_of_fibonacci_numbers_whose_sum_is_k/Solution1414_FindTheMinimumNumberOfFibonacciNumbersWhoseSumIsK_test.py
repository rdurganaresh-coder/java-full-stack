import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1414_find_the_minimum_number_of_fibonacci_numbers_whose_sum_is_k/python'))

import pytest

from Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK import Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK


def test_example1():
    assert Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK().findMinFibonacciNumbers(7) == 2


def test_example2():
    assert Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK().findMinFibonacciNumbers(10) == 2


def test_example3():
    assert Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK().findMinFibonacciNumbers(19) == 3
