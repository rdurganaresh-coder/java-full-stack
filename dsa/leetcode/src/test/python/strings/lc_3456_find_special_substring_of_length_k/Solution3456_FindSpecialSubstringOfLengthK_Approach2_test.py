import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3456_find_special_substring_of_length_k/python'))

import pytest

from Solution3456_FindSpecialSubstringOfLengthK_Approach2 import Solution3456_FindSpecialSubstringOfLengthK_Approach2


def test_example1():
    assert Solution3456_FindSpecialSubstringOfLengthK_Approach2().hasSpecialSubstring('aaabaaa', 3) == True


def test_example2():
    assert Solution3456_FindSpecialSubstringOfLengthK_Approach2().hasSpecialSubstring('abc', 2) == False
