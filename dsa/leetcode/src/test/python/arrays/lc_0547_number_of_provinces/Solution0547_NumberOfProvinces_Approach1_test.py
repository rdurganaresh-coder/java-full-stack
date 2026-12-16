import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0547_number_of_provinces/python'))

import pytest

from Solution0547_NumberOfProvinces_Approach1 import Solution0547_NumberOfProvinces_Approach1


def test_example1():
    assert Solution0547_NumberOfProvinces_Approach1().findCircleNum([[1, 1, 0], [1, 1, 0], [0, 0, 1]]) == 2


def test_example2():
    assert Solution0547_NumberOfProvinces_Approach1().findCircleNum([[1, 0, 0], [0, 1, 0], [0, 0, 1]]) == 3
