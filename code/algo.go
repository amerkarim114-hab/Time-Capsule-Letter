// Time Capsule Letter. Author: Amer Karim
package main

import (
	"fmt"
	"strconv"
)

func fill(a []int, v int) []int {
	for i := range a {
		a[i] = v
	}
	return a
}

func dfc(y int, m int, d int) int {
  if (m <= 2) {
    y = (y - 1)
  }
  era := (y/400)
  yoe := (y - (era * 400))
  mp := 9
  if (m > 2) {
    mp = (m - 3)
  } else {
    mp = (m + 9)
  }
  doy := (((((153 * mp) + 2)/5) + d) - 1)
  doe := ((((yoe * 365) + (yoe/4)) - (yoe/100)) + doy)
  return (((era * 146097) + doe) - 719468)
}
func digit(ymd int, i int) int {
  d := ymd
  for k := 0; k < (7 - i); k++ {
    d = (d/10)
  }
  return (d%10)
}
func lock(t string, ymd int, sign int) string {
  o := ""
  j := 0
  for i := 0; i < len(t); i++ {
    c := int(t[i])
    if ((c >= 65) && (c <= 90)) {
      s := (digit(ymd, (j%8)) * sign)
      o = (o + string(rune((((((c - 65) + s) + (26 * 10))%26) + 65))))
      j = (j + 1)
    } else {
      o = (o + string(rune(c)))
    }
  }
  return o
}
func main() {
  m := "I HOPE WE STILL LAUGH AT THE SAME JOKES"
  e := lock(m, 20300214, 1)
  fmt.Println(e)
  fmt.Println(lock(e, 20300214, (0 - 1)))
  fmt.Println((strconv.Itoa((dfc(2030, 2, 14) - dfc(2026, 12, 1))) + " days to wait"))
}

var _ = strconv.Itoa
