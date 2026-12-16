import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0397_integer_replacement/python'))

import pytest

from Solution0397_IntegerReplacement_Approach1 import Solution0397_IntegerReplacement_Approach1


def test_example1():
    assert Solution0397_IntegerReplacement_Approach1().integerReplacement(8) == 3


def test_example2():
    assert Solution0397_IntegerReplacement_Approach1().integerReplacement(7) == 4


def test_example3():
    assert Solution0397_IntegerReplacement_Approach1().integerReplacement(4) == 2
