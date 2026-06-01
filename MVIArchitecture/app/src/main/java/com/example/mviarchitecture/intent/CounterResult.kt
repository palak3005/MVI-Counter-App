package com.example.mviarchitecture.intent

interface CounterResult {
    data class UpdatedCounter(val counter:Int): CounterResult
}