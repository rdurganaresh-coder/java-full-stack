import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0402_remove_k_digits/python'))

import pytest

from Solution0402_RemoveKDigits import Solution0402_RemoveKDigits


def test_example1():
    assert Solution0402_RemoveKDigits().removeKdigits('1432219', 3) == '1219'


def test_example2():
    assert Solution0402_RemoveKDigits().removeKdigits('10200', 1) == '200'


def test_example3():
    assert Solution0402_RemoveKDigits().removeKdigits('10', 2) == '0'
