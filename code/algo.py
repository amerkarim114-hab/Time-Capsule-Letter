# Time Capsule Letter. Author: Amer Karim
def dfc(y: int, m: int, d: int) -> int:
    if m <= 2:
        y = y - 1
    era = y // 400
    yoe = y - era * 400
    mp = 9
    if m > 2:
        mp = m - 3
    else:
        mp = m + 9
    doy = (153 * mp + 2) // 5 + d - 1
    doe = yoe * 365 + yoe // 4 - yoe // 100 + doy
    return era * 146097 + doe - 719468

def digit(ymd: int, i: int) -> int:
    d = ymd
    for k in range(7 - i):
        d = d // 10
    return d % 10

def lock(t: str, ymd: int, sign: int) -> str:
    o = ""
    j = 0
    for i in range(len(t)):
        c = ord(t[i])
        if c >= 65 and c <= 90:
            s = digit(ymd, j % 8) * sign
            o = o + chr((c - 65 + s + 26 * 10) % 26 + 65)
            j = j + 1
        else:
            o = o + chr(c)
    return o

def main():
    m = "I HOPE WE STILL LAUGH AT THE SAME JOKES"
    e = lock(m, 20300214, 1)
    print(e)
    print(lock(e, 20300214, 0 - 1))
    print(str(dfc(2030, 2, 14) - dfc(2026, 12, 1)) + " days to wait")

main()
