import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1585_check_if_string_is_transformable_with_substring_sort_operation/python'))

import pytest

from Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2 import Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2


def test_example1():
    assert Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2().isTransformable('84532', '34852') == True


def test_example2():
    assert Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2().isTransformable('34521', '23415') == True


def test_example3():
    assert Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2().isTransformable('12345', '12435') == False
