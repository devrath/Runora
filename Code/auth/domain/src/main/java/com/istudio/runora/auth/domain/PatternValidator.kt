package com.istudio.runora.auth.domain

interface PatternValidator {
    fun matches(value: String): Boolean
}