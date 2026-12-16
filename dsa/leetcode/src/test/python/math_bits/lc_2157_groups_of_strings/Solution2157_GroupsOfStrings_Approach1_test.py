import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2157_groups_of_strings/python'))

import pytest

from Solution2157_GroupsOfStrings_Approach1 import Solution2157_GroupsOfStrings_Approach1


def test_example1():
    assert Solution2157_GroupsOfStrings_Approach1().groupStrings(['a', 'b', 'ab', 'cde']) == [2, 3]


def test_example2():
    assert Solution2157_GroupsOfStrings_Approach1().groupStrings(['a', 'ab', 'abc']) == [1, 3]
