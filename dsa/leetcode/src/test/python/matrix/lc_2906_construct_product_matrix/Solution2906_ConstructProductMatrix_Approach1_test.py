import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2906_construct_product_matrix/python'))

import pytest

from Solution2906_ConstructProductMatrix_Approach1 import Solution2906_ConstructProductMatrix_Approach1


def test_example1():
    assert Solution2906_ConstructProductMatrix_Approach1().constructProductMatrix([[1, 2], [3, 4]]) == [[24, 12], [8, 6]]


def test_example2():
    assert Solution2906_ConstructProductMatrix_Approach1().constructProductMatrix([[12345], [2], [1]]) == [[2], [0], [0]]
