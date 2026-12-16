import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3335_total_characters_in_string_after_transformations_i/python'))

import pytest

from Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1 import Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1


def test_example1():
    assert Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1().lengthAfterTransformations('abcyy', 2) == 7


def test_example2():
    assert Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1().lengthAfterTransformations('azbk', 1) == 5
