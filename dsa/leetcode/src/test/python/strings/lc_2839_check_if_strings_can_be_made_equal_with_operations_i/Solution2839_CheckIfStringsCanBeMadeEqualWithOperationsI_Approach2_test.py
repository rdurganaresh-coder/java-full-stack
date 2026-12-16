import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2839_check_if_strings_can_be_made_equal_with_operations_i/python'))

import pytest

from Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2 import Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2


def test_example1():
    assert Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2().canBeEqual('abcd', 'cdab') == True


def test_example2():
    assert Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2().canBeEqual('abcd', 'dacb') == False
