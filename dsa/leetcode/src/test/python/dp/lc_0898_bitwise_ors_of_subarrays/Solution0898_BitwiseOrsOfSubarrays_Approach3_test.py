import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0898_bitwise_ors_of_subarrays/python'))

import pytest

from Solution0898_BitwiseOrsOfSubarrays_Approach3 import Solution0898_BitwiseOrsOfSubarrays_Approach3


def test_example1():
    assert Solution0898_BitwiseOrsOfSubarrays_Approach3().subarrayBitwiseORs([0]) == 1


def test_example2():
    assert Solution0898_BitwiseOrsOfSubarrays_Approach3().subarrayBitwiseORs([1, 1, 2]) == 3


def test_example3():
    assert Solution0898_BitwiseOrsOfSubarrays_Approach3().subarrayBitwiseORs([1, 2, 4]) == 6
