import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0541_reverse_string_ii/python'))

import pytest

from Solution0541_ReverseStringIi_Approach3 import Solution0541_ReverseStringIi_Approach3


def test_example1():
    assert Solution0541_ReverseStringIi_Approach3().reverseStr('abcdefg', 2) == 'bacdfeg'


def test_example2():
    assert Solution0541_ReverseStringIi_Approach3().reverseStr('abcd', 2) == 'bacd'
