import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0844_backspace_string_compare/python'))

import pytest

from Solution0844_BackspaceStringCompare_Approach1 import Solution0844_BackspaceStringCompare_Approach1


def test_example1():
    assert Solution0844_BackspaceStringCompare_Approach1().backspaceCompare('ab#c', 'ad#c') == True


def test_example2():
    assert Solution0844_BackspaceStringCompare_Approach1().backspaceCompare('ab##', 'c#d#') == True


def test_example3():
    assert Solution0844_BackspaceStringCompare_Approach1().backspaceCompare('a#c', 'b') == False
