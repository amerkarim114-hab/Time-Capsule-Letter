// Time Capsule Letter. Author: Amer Karim
function dfc(y, m, d) {
  if ((m <= 2)) {
    y = (y - 1);
  }
  let era = Math.floor(y/400);
  let yoe = (y - (era * 400));
  let mp = 9;
  if ((m > 2)) {
    mp = (m - 3);
  } else {
    mp = (m + 9);
  }
  let doy = ((Math.floor(((153 * mp) + 2)/5) + d) - 1);
  let doe = ((((yoe * 365) + Math.floor(yoe/4)) - Math.floor(yoe/100)) + doy);
  return (((era * 146097) + doe) - 719468);
}
function digit(ymd, i) {
  let d = ymd;
  for (let k = 0; k < (7 - i); k++) {
    d = Math.floor(d/10);
  }
  return (d%10);
}
function lock(t, ymd, sign) {
  let o = "";
  let j = 0;
  for (let i = 0; i < t.length; i++) {
    let c = t.charCodeAt(i);
    if (((c >= 65) && (c <= 90))) {
      let s = (digit(ymd, (j%8)) * sign);
      o = (o + String.fromCharCode((((((c - 65) + s) + (26 * 10))%26) + 65)));
      j = (j + 1);
    } else {
      o = (o + String.fromCharCode(c));
    }
  }
  return o;
}
function main() {
  let m = "I HOPE WE STILL LAUGH AT THE SAME JOKES";
  let e = lock(m, 20300214, 1);
  console.log(e);
  console.log(lock(e, 20300214, (0 - 1)));
  console.log((String((dfc(2030, 2, 14) - dfc(2026, 12, 1))) + " days to wait"));
}
main();
