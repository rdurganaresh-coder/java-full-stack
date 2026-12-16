import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2546_apply_bitwise_operations_to_make_strings_equal/python'))

import pytest

from Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1 import Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1


def test_example1():
    assert Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1().makeStringsEqual('1010', '0110') == True


def test_example2():
    assert Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1().makeStringsEqual('11', '00') == False
