import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0770_basic_calculator_iv/python'))

import pytest

from Solution0770_BasicCalculatorIv import Solution0770_BasicCalculatorIv


def test_example1():
    assert Solution0770_BasicCalculatorIv().basicCalculatorIV('e + 8 - a + 5', ['e'], [1]) == ['-1*a', '14']


def test_example2():
    assert Solution0770_BasicCalculatorIv().basicCalculatorIV('e - 8 + temperature - pressure', ['e', 'temperature'], [1, 12]) == ['-1*pressure', '5']


def test_example3():
    assert Solution0770_BasicCalculatorIv().basicCalculatorIV('(e + 8) * (e - 8)', [], []) == ['1*e*e', '-64']
