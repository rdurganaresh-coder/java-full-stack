import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1854_maximum_population_year/python'))

import pytest

from Solution1854_MaximumPopulationYear_Approach2 import Solution1854_MaximumPopulationYear_Approach2


def test_example1():
    assert Solution1854_MaximumPopulationYear_Approach2().maximumPopulation([[1993, 1999], [2000, 2010]]) == 1993


def test_example2():
    assert Solution1854_MaximumPopulationYear_Approach2().maximumPopulation([[1950, 1961], [1960, 1971], [1970, 1981]]) == 1960
