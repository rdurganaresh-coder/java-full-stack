import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0556_next_greater_element_iii/python'))

import pytest

from Solution0556_NextGreaterElementIii_Approach1 import Solution0556_NextGreaterElementIii_Approach1


def test_example1():
    assert Solution0556_NextGreaterElementIii_Approach1().nextGreaterElement(12) == 21


def test_example2():
    assert Solution0556_NextGreaterElementIii_Approach1().nextGreaterElement(21) == -1
