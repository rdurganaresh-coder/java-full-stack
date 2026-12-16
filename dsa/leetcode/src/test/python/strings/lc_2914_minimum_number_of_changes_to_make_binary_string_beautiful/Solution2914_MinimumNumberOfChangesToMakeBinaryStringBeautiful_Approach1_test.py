import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2914_minimum_number_of_changes_to_make_binary_string_beautiful/python'))

import pytest

from Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1 import Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1


def test_example1():
    assert Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1().minChanges('1001') == 2


def test_example2():
    assert Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1().minChanges('10') == 1


def test_example3():
    assert Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1().minChanges('0000') == 0
