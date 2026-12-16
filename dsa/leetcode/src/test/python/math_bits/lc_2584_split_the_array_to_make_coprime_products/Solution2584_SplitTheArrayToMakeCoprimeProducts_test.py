import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2584_split_the_array_to_make_coprime_products/python'))

import pytest

from Solution2584_SplitTheArrayToMakeCoprimeProducts import Solution2584_SplitTheArrayToMakeCoprimeProducts


def test_example1():
    assert Solution2584_SplitTheArrayToMakeCoprimeProducts().findValidSplit([4, 7, 8, 15, 3, 5]) == 2


def test_example2():
    assert Solution2584_SplitTheArrayToMakeCoprimeProducts().findValidSplit([4, 7, 15, 8, 3, 5]) == -1
