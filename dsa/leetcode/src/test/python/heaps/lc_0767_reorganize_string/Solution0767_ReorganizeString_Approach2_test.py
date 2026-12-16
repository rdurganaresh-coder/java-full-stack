import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0767_reorganize_string/python'))

import pytest

from Solution0767_ReorganizeString_Approach2 import Solution0767_ReorganizeString_Approach2


def test_example1():
    assert Solution0767_ReorganizeString_Approach2().reorganizeString('aab') == 'aba'


def test_example2():
    assert Solution0767_ReorganizeString_Approach2().reorganizeString('aaab') == ''
