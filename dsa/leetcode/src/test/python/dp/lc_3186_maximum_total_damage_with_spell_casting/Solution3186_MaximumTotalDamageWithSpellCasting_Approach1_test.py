import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3186_maximum_total_damage_with_spell_casting/python'))

import pytest

from Solution3186_MaximumTotalDamageWithSpellCasting_Approach1 import Solution3186_MaximumTotalDamageWithSpellCasting_Approach1


def test_example1():
    assert Solution3186_MaximumTotalDamageWithSpellCasting_Approach1().maximumTotalDamage([1, 1, 3, 4]) == 6


def test_example2():
    assert Solution3186_MaximumTotalDamageWithSpellCasting_Approach1().maximumTotalDamage([7, 1, 6, 6]) == 13
