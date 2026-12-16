import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0344_reverse_string/python'))

import pytest

from Solution0344_ReverseString_Approach1 import Solution0344_ReverseString_Approach1


def test_example1():
    assert Solution0344_ReverseString_Approach1().reverseString(['h', 'e', 'l', 'l', 'o']) == ['o', 'l', 'l', 'e', 'h']


def test_example2():
    assert Solution0344_ReverseString_Approach1().reverseString(['H', 'a', 'n', 'n', 'a', 'h']) == ['h', 'a', 'n', 'n', 'a', 'H']
