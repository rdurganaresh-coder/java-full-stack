import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0503_next_greater_element_ii/python'))

import pytest

from Solution0503_NextGreaterElementIi_Approach1 import Solution0503_NextGreaterElementIi_Approach1


def test_example1():
    assert Solution0503_NextGreaterElementIi_Approach1().nextGreaterElements([1, 2, 1]) == [2, -1, 2]


def test_example2():
    assert Solution0503_NextGreaterElementIi_Approach1().nextGreaterElements([1, 2, 3, 4, 3]) == [2, 3, 4, -1, 4]
