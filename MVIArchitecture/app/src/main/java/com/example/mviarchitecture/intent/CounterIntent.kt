package com.example.mviarchitecture.intent

sealed interface CounterIntent{
    data object CounterIncrement: CounterIntent
    data object CounterDecrement: CounterIntent
}