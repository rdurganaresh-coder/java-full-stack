import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2443_sum_of_number_and_its_reverse/python'))

import pytest

from Solution2443_SumOfNumberAndItsReverse import Solution2443_SumOfNumberAndItsReverse


def test_example1():
    assert Solution2443_SumOfNumberAndItsReverse().sumOfNumberAndReverse(443) == True


def test_example2():
    assert Solution2443_SumOfNumberAndItsReverse().sumOfNumberAndReverse(63) == False


def test_example3():
    assert Solution2443_SumOfNumberAndItsReverse().sumOfNumberAndReverse(181) == True
