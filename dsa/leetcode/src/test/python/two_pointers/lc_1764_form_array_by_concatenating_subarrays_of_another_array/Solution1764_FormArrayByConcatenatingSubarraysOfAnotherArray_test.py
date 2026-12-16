import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1764_form_array_by_concatenating_subarrays_of_another_array/python'))

import pytest

from Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray import Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray


def test_example1():
    assert Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray().canChoose([[1, -1, -1], [3, -2, 0]], [1, -1, 0, 1, -1, -1, 3, -2, 0]) == True


def test_example2():
    assert Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray().canChoose([[10, -2], [1, 2, 3, 4]], [1, 2, 3, 4, 10, -2]) == False


def test_example3():
    assert Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray().canChoose([[1, 2, 3], [3, 4]], [7, 7, 1, 2, 3, 4, 7, 7]) == False
