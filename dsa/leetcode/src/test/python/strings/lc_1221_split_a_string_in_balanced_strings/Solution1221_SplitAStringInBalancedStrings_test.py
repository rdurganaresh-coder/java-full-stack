import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1221_split_a_string_in_balanced_strings/python'))

import pytest

from Solution1221_SplitAStringInBalancedStrings import Solution1221_SplitAStringInBalancedStrings


def test_example1():
    assert Solution1221_SplitAStringInBalancedStrings().balancedStringSplit('RLRRLLRLRL') == 4


def test_example2():
    assert Solution1221_SplitAStringInBalancedStrings().balancedStringSplit('RLRRRLLRLL') == 2


def test_example3():
    assert Solution1221_SplitAStringInBalancedStrings().balancedStringSplit('LLLLRRRR') == 1
