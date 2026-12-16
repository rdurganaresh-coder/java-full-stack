import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1419_minimum_number_of_frogs_croaking/python'))

import pytest

from Solution1419_MinimumNumberOfFrogsCroaking import Solution1419_MinimumNumberOfFrogsCroaking


def test_example1():
    assert Solution1419_MinimumNumberOfFrogsCroaking().minNumberOfFrogs('croakcroak') == 1


def test_example2():
    assert Solution1419_MinimumNumberOfFrogsCroaking().minNumberOfFrogs('crcoakroak') == 2


def test_example3():
    assert Solution1419_MinimumNumberOfFrogsCroaking().minNumberOfFrogs('croakcrook') == -1
