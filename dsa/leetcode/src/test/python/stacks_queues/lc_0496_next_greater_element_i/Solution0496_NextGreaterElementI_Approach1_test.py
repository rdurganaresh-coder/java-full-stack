import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0496_next_greater_element_i/python'))

import pytest

from Solution0496_NextGreaterElementI_Approach1 import Solution0496_NextGreaterElementI_Approach1


def test_example1():
    assert Solution0496_NextGreaterElementI_Approach1().nextGreaterElement([4, 1, 2], [1, 3, 4, 2]) == [-1, 3, -1]


def test_example2():
    assert Solution0496_NextGreaterElementI_Approach1().nextGreaterElement([2, 4], [1, 2, 3, 4]) == [3, -1]
