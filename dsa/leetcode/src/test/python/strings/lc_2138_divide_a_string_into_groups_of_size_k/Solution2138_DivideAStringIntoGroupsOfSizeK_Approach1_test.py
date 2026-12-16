import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2138_divide_a_string_into_groups_of_size_k/python'))

import pytest

from Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1 import Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1


def test_example1():
    assert Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1().divideString('abcdefghi', 3, 'x') == ['abc', 'def', 'ghi']


def test_example2():
    assert Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1().divideString('abcdefghij', 3, 'x') == ['abc', 'def', 'ghi', 'jxx']
