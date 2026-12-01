package de.breisa.aoc2026.days

fun getResourceText(fileName: String): String =
    object {}.javaClass.getResource(fileName)?.readText() ?: error("failed to load contents of '$fileName'")