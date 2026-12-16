import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3337_total_characters_in_string_after_transformations_ii/python'))

import pytest

from Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2 import Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2


def test_example1():
    assert Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2().lengthAfterTransformations('abcyy', 2, [1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2]) == 7


def test_example2():
    assert Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2().lengthAfterTransformations('azbk', 1, [2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2]) == 8
