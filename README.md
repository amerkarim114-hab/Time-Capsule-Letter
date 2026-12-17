<!-- ak-author -->
<p align="center">
  <a href="https://eng-amer-karim.vercel.app"><img src="author.png" width="88" height="88" alt="Eng. Amer Karim"></a><br>
  <a href="https://eng-amer-karim.vercel.app"><b>Eng. Amer Karim</b> — Senior 2027 · One Day or Day One</a>
</p>

---

# Time Capsule Letter

Locks a letter with a date key and counts down to the day it can be opened.

An endless HTML5 canvas page (JavaScript): it keeps cycling through examples by itself, accepts your own input, saves it in localStorage, and pauses when the tab is hidden. `?warm=N` pre-runs N frames.

The algorithm is written once and shipped in five languages in `code/` (Python, C++, Go, Java, JavaScript). `bash code/run_all.sh` runs all five and checks that they print identical output. GitHub Actions runs the same check on every push.

## What the algorithm does
Each letter is shifted by the digits of the unlock date (YYYYMMDD) used as a repeating key. The letter only reads correctly with the right date, and the countdown uses the civil day number.

Built with JavaScript, HTML5 Canvas, Python, C++, Go, Java, GitHub Actions. Author: Amer Karim.
