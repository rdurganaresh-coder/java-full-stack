import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2811_check_if_it_is_possible_to_split_array/python'))

import pytest

from Solution2811_CheckIfItIsPossibleToSplitArray_Approach1 import Solution2811_CheckIfItIsPossibleToSplitArray_Approach1


def test_example1():
    assert Solution2811_CheckIfItIsPossibleToSplitArray_Approach1().canSplitArray([2, 2, 1], 4) == True


def test_example2():
    assert Solution2811_CheckIfItIsPossibleToSplitArray_Approach1().canSplitArray([2, 1, 3], 5) == False


def test_example3():
    assert Solution2811_CheckIfItIsPossibleToSplitArray_Approach1().canSplitArray([2, 3, 3, 2, 3], 6) == True
