import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0984_string_without_aaa_or_bbb/python'))

import pytest

from Solution0984_StringWithoutAaaOrBbb_Approach2 import Solution0984_StringWithoutAaaOrBbb_Approach2


def test_example1():
    assert Solution0984_StringWithoutAaaOrBbb_Approach2().strWithout3a3b(1, 2) == 'abb'


def test_example2():
    assert Solution0984_StringWithoutAaaOrBbb_Approach2().strWithout3a3b(4, 1) == 'aabaa'
