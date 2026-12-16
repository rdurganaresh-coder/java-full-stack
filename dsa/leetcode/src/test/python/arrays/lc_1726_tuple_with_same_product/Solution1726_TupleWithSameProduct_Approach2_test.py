import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1726_tuple_with_same_product/python'))

import pytest

from Solution1726_TupleWithSameProduct_Approach2 import Solution1726_TupleWithSameProduct_Approach2


def test_example1():
    assert Solution1726_TupleWithSameProduct_Approach2().tupleSameProduct([2, 3, 4, 6]) == 8


def test_example2():
    assert Solution1726_TupleWithSameProduct_Approach2().tupleSameProduct([1, 2, 4, 5, 10]) == 16
