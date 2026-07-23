# IA-Bunds-8-pro-Translate-

A minimal translation utility recovered into the workspace and verified with a small test suite.

## Usage

```python
from garnet_translate import translate_text

text = "hello world"
print(translate_text(text, {"hello": "hola", "world": "mundo"}))
# hola mundo
```

## Verification

Run:

```bash
python -m pytest -q
```

