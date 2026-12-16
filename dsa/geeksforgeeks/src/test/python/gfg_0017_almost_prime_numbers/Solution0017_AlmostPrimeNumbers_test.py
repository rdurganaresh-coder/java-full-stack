import sys
from pathlib import Path

import pytest

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../main/java/gfg/gfg_0017_almost_prime_numbers/python'))

import Solution0017_AlmostPrimeNumbers


@pytest.mark.skip(reason="Write this case by hand: no runnable example could be generated")
def test_add_cases():
    pass
