import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3085_minimum_deletions_to_make_string_k_special/python'))

import pytest

from Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1 import Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1


def test_example1():
    assert Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1().minimumDeletions('aabcaba', 0) == 3


def test_example2():
    assert Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1().minimumDeletions('dabdcbdcdcd', 2) == 2


def test_example3():
    assert Solution3085_MinimumDeletionsToMakeStringKSpecial_Approach1().minimumDeletions('aaabaaa', 2) == 1
