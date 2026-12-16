import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0412_fizz_buzz/python'))

import pytest

from Solution0412_FizzBuzz_Approach2 import Solution0412_FizzBuzz_Approach2


def test_example1():
    assert Solution0412_FizzBuzz_Approach2().fizzBuzz(3) == ['1', '2', 'Fizz']


def test_example2():
    assert Solution0412_FizzBuzz_Approach2().fizzBuzz(5) == ['1', '2', 'Fizz', '4', 'Buzz']


def test_example3():
    assert Solution0412_FizzBuzz_Approach2().fizzBuzz(15) == ['1', '2', 'Fizz', '4', 'Buzz', 'Fizz', '7', '8', 'Fizz', 'Buzz', '11', 'Fizz', '13', '14', 'FizzBuzz']
