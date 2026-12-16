import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3386_button_with_longest_push_time/python'))

import pytest

from Solution3386_ButtonWithLongestPushTime_Approach3 import Solution3386_ButtonWithLongestPushTime_Approach3


def test_example1():
    assert Solution3386_ButtonWithLongestPushTime_Approach3().buttonWithLongestTime([[1, 2], [2, 5], [3, 9], [1, 15]]) == 1


def test_example2():
    assert Solution3386_ButtonWithLongestPushTime_Approach3().buttonWithLongestTime([[10, 5], [1, 7]]) == 10
