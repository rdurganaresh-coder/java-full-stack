import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0224_basic_calculator/python'))

import pytest

from Solution0224_BasicCalculator import Solution0224_BasicCalculator


def test_example1():
    assert Solution0224_BasicCalculator().calculate('1 + 1') == 2


def test_example2():
    assert Solution0224_BasicCalculator().calculate(' 2-1 + 2 ') == 3


def test_example3():
    assert Solution0224_BasicCalculator().calculate('(1+(4+5+2)-3)+(6+8)') == 23
