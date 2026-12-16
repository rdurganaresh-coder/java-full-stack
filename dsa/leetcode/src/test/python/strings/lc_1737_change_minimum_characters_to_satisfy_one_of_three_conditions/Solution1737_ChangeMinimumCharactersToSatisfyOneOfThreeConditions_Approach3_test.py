import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions/python'))

import pytest

from Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3 import Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3


def test_example1():
    assert Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3().minCharacters('aba', 'caa') == 2


def test_example2():
    assert Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3().minCharacters('dabadd', 'cda') == 3
