import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1338_reduce_array_size_to_the_half/python'))

import pytest

from Solution1338_ReduceArraySizeToTheHalf import Solution1338_ReduceArraySizeToTheHalf


def test_example1():
    assert Solution1338_ReduceArraySizeToTheHalf().minSetSize([3, 3, 3, 3, 5, 5, 5, 2, 2, 7]) == 2


def test_example2():
    assert Solution1338_ReduceArraySizeToTheHalf().minSetSize([7, 7, 7, 7, 7, 7]) == 1
