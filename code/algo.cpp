// Time Capsule Letter. Author: Amer Karim
#include <iostream>
#include <string>
#include <vector>

long long dfc(long long y, long long m, long long d) {
  if ((m <= 2)) {
    y = (y - 1);
  }
  long long era = (y/400);
  long long yoe = (y - (era * 400));
  long long mp = 9;
  if ((m > 2)) {
    mp = (m - 3);
  } else {
    mp = (m + 9);
  }
  long long doy = (((((153 * mp) + 2)/5) + d) - 1);
  long long doe = ((((yoe * 365) + (yoe/4)) - (yoe/100)) + doy);
  return (((era * 146097) + doe) - 719468);
}
long long digit(long long ymd, long long i) {
  long long d = ymd;
  for (long long k = 0; k < (7 - i); k++) {
    d = (d/10);
  }
  return (d%10);
}
std::string lock(std::string t, long long ymd, long long sign) {
  std::string o = "";
  long long j = 0;
  for (long long i = 0; i < (long long)t.size(); i++) {
    long long c = (long long)(unsigned char)t[i];
    if (((c >= 65) && (c <= 90))) {
      long long s = (digit(ymd, (j%8)) * sign);
      o = (o + std::string(1,(char)((((((c - 65) + s) + (26 * 10))%26) + 65))));
      j = (j + 1);
    } else {
      o = (o + std::string(1,(char)(c)));
    }
  }
  return o;
}
int main() {
  std::string m = "I HOPE WE STILL LAUGH AT THE SAME JOKES";
  std::string e = lock(m, 20300214, 1);
  std::cout << e << "\n";
  std::cout << lock(e, 20300214, (0 - 1)) << "\n";
  std::cout << (std::to_string((dfc(2030, 2, 14) - dfc(2026, 12, 1))) + " days to wait") << "\n";
  return 0;
}
