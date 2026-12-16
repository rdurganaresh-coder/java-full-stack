import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2053_kth_distinct_string_in_an_array/python'))

import pytest

from Solution2053_KthDistinctStringInAnArray_Approach3 import Solution2053_KthDistinctStringInAnArray_Approach3


def test_example1():
    assert Solution2053_KthDistinctStringInAnArray_Approach3().kthDistinct(['d', 'b', 'c', 'b', 'c', 'a'], 2) == 'a'


def test_example2():
    assert Solution2053_KthDistinctStringInAnArray_Approach3().kthDistinct(['aaa', 'aa', 'a'], 1) == 'aaa'


def test_example3():
    assert Solution2053_KthDistinctStringInAnArray_Approach3().kthDistinct(['a', 'b', 'a'], 3) == ''
