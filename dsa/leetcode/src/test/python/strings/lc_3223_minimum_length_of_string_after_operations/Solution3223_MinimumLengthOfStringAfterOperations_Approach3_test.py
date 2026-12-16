import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3223_minimum_length_of_string_after_operations/python'))

import pytest

from Solution3223_MinimumLengthOfStringAfterOperations_Approach3 import Solution3223_MinimumLengthOfStringAfterOperations_Approach3


def test_example1():
    assert Solution3223_MinimumLengthOfStringAfterOperations_Approach3().minimumLength('abaacbcbb') == 5


def test_example2():
    assert Solution3223_MinimumLengthOfStringAfterOperations_Approach3().minimumLength('aa') == 2
