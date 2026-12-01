// Time Capsule Letter. Author: Amer Karim
public class Main {
static long[] fillj(long[] a, long v) { java.util.Arrays.fill(a, v); return a; }
static long dfc(long y, long m, long d) {
  if ((m <= 2L)) {
    y = (y - 1L);
  }
  long era = (y/400L);
  long yoe = (y - (era * 400L));
  long mp = 9L;
  if ((m > 2L)) {
    mp = (m - 3L);
  } else {
    mp = (m + 9L);
  }
  long doy = (((((153L * mp) + 2L)/5L) + d) - 1L);
  long doe = ((((yoe * 365L) + (yoe/4L)) - (yoe/100L)) + doy);
  return (((era * 146097L) + doe) - 719468L);
}
static long digit(long ymd, long i) {
  long d = ymd;
  for (long k = 0; k < (7L - i); k++) {
    d = (d/10L);
  }
  return (d%10L);
}
static String lock(String t, long ymd, long sign) {
  String o = "";
  long j = 0L;
  for (long i = 0; i < t.length(); i++) {
    long c = (long)t.charAt((int)(i));
    if (((c >= 65L) && (c <= 90L))) {
      long s = (digit(ymd, (j%8L)) * sign);
      o = (o + String.valueOf((char)((((((c - 65L) + s) + (26L * 10L))%26L) + 65L))));
      j = (j + 1L);
    } else {
      o = (o + String.valueOf((char)(c)));
    }
  }
  return o;
}
public static void main(String[] args) {
  String m = "I HOPE WE STILL LAUGH AT THE SAME JOKES";
  String e = lock(m, 20300214L, 1L);
  System.out.println(e);
  System.out.println(lock(e, 20300214L, (0L - 1L)));
  System.out.println((String.valueOf((dfc(2030L, 2L, 14L) - dfc(2026L, 12L, 1L))) + " days to wait"));
}
}
