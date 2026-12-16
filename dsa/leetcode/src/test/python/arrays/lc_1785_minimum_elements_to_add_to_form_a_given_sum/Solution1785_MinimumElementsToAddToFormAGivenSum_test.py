import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1785_minimum_elements_to_add_to_form_a_given_sum/python'))

import pytest

from Solution1785_MinimumElementsToAddToFormAGivenSum import Solution1785_MinimumElementsToAddToFormAGivenSum


def test_example1():
    assert Solution1785_MinimumElementsToAddToFormAGivenSum().minElements([1, -1, 1], 3, -4) == 2


def test_example2():
    assert Solution1785_MinimumElementsToAddToFormAGivenSum().minElements([1, -10, 9, 1], 100, 0) == 1
