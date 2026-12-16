import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0791_custom_sort_string/python'))

import pytest

from Solution0791_CustomSortString_Approach3 import Solution0791_CustomSortString_Approach3


def test_example1():
    assert Solution0791_CustomSortString_Approach3().customSortString('cba', 'abcd') == 'cbad'


def test_example2():
    assert Solution0791_CustomSortString_Approach3().customSortString('bcafg', 'abcd') == 'bcad'
