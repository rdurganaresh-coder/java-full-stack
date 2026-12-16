import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0878_nth_magical_number/python'))

import pytest

from Solution0878_NthMagicalNumber_Approach2 import Solution0878_NthMagicalNumber_Approach2


def test_example1():
    assert Solution0878_NthMagicalNumber_Approach2().nthMagicalNumber(1, 2, 3) == 2


def test_example2():
    assert Solution0878_NthMagicalNumber_Approach2().nthMagicalNumber(4, 2, 3) == 6
