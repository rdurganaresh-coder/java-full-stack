import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0509_fibonacci_number/python'))

import pytest

from Solution0509_FibonacciNumber_Approach1 import Solution0509_FibonacciNumber_Approach1


def test_example1():
    assert Solution0509_FibonacciNumber_Approach1().fib(2) == 1


def test_example2():
    assert Solution0509_FibonacciNumber_Approach1().fib(3) == 2


def test_example3():
    assert Solution0509_FibonacciNumber_Approach1().fib(4) == 3
