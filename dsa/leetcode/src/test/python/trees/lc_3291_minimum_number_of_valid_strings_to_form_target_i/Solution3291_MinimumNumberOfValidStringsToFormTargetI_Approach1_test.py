import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3291_minimum_number_of_valid_strings_to_form_target_i/python'))

import pytest

from Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1 import Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1


def test_example1():
    assert Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1().minValidStrings(['abc', 'aaaaa', 'bcdef'], 'aabcdabc') == 3


def test_example2():
    assert Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1().minValidStrings(['abababab', 'ab'], 'ababaababa') == 2


def test_example3():
    assert Solution3291_MinimumNumberOfValidStringsToFormTargetI_Approach1().minValidStrings(['abcdef'], 'xyz') == -1
