package com.example.mviarchitecture.intent

sealed interface CounterAction {
    data object IncrementClicked: CounterAction
    data object DecrementClicked: CounterAction
}