import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3292_minimum_number_of_valid_strings_to_form_target_ii/python'))

import pytest

from Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2 import Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2


def test_example1():
    assert Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2().minValidStrings(['abc', 'aaaaa', 'bcdef'], 'aabcdabc') == 3


def test_example2():
    assert Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2().minValidStrings(['abababab', 'ab'], 'ababaababa') == 2


def test_example3():
    assert Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2().minValidStrings(['abcdef'], 'xyz') == -1
