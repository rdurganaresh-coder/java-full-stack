import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0476_number_complement/python'))

import pytest

from Solution0476_NumberComplement import Solution0476_NumberComplement


def test_example1():
    assert Solution0476_NumberComplement().findComplement(5) == 2


def test_example2():
    assert Solution0476_NumberComplement().findComplement(1) == 0
