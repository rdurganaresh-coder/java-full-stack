import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2840_check_if_strings_can_be_made_equal_with_operations_ii/python'))

import pytest

from Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2 import Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2


def test_example1():
    assert Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2().checkStrings('abcdba', 'cabdab') == True


def test_example2():
    assert Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2().checkStrings('abe', 'bea') == False
