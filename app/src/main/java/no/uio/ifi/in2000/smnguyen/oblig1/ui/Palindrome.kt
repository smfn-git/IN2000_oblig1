package no.uio.ifi.in2000.smnguyen.oblig1.ui

fun isPalindrome (word: String): Boolean{
    val start: Int = 0
    val slutt: Int = word.length - 1
    val ord = word.lowercase()
    if (start >= slutt) return true
    if (ord[start] != ord[slutt]) return false

    return isPalindrome(ord.substring(start + 1, slutt))
}
