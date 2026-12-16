import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2772_apply_operations_to_make_all_array_elements_equal_to_zero/python'))

import pytest

from Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero import Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero


def test_example1():
    assert Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero().checkArray([2, 2, 3, 1, 1, 0], 3) == True


def test_example2():
    assert Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero().checkArray([1, 3, 1, 1], 2) == False
