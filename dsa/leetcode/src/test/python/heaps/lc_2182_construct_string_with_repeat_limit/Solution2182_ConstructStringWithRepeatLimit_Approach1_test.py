import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2182_construct_string_with_repeat_limit/python'))

import pytest

from Solution2182_ConstructStringWithRepeatLimit_Approach1 import Solution2182_ConstructStringWithRepeatLimit_Approach1


def test_example1():
    assert Solution2182_ConstructStringWithRepeatLimit_Approach1().repeatLimitedString('cczazcc', 3) == 'zzcccac'


def test_example2():
    assert Solution2182_ConstructStringWithRepeatLimit_Approach1().repeatLimitedString('aababab', 2) == 'bbabaa'
