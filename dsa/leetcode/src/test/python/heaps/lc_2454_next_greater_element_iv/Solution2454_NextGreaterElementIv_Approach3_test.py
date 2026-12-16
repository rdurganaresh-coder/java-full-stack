import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2454_next_greater_element_iv/python'))

import pytest

from Solution2454_NextGreaterElementIv_Approach3 import Solution2454_NextGreaterElementIv_Approach3


def test_example1():
    assert Solution2454_NextGreaterElementIv_Approach3().secondGreaterElement([2, 4, 0, 9, 6]) == [9, 6, 6, -1, -1]


def test_example2():
    assert Solution2454_NextGreaterElementIv_Approach3().secondGreaterElement([3, 3]) == [-1, -1]
