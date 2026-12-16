import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0389_find_the_difference/python'))

import pytest

from Solution0389_FindTheDifference import Solution0389_FindTheDifference


def test_example1():
    assert Solution0389_FindTheDifference().findTheDifference('abcd', 'abcde') == 'e'


def test_example2():
    assert Solution0389_FindTheDifference().findTheDifference('', 'y') == 'y'
