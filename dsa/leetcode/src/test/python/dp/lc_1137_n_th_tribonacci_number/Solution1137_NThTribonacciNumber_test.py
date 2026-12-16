import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1137_n_th_tribonacci_number/python'))

import pytest

from Solution1137_NThTribonacciNumber import Solution1137_NThTribonacciNumber


def test_example1():
    assert Solution1137_NThTribonacciNumber().tribonacci(4) == 4


def test_example2():
    assert Solution1137_NThTribonacciNumber().tribonacci(25) == 1389537
