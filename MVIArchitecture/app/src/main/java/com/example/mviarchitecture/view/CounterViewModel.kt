package com.example.mviarchitecture.view

import androidx.lifecycle.ViewModel
import com.example.mviarchitecture.intent.CounterAction
import com.example.mviarchitecture.intent.CounterIntent
import com.example.mviarchitecture.intent.CounterResult
import com.example.mviarchitecture.model.CounterModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel: ViewModel() {
    private val counterModel = CounterModel()
    private val _uiState = MutableStateFlow<CounterUiState>(CounterUiState())
    val uiState= _uiState.asStateFlow()

//intent -> action
    fun onIntent(intent: CounterIntent){
        when(intent){
            is CounterIntent.CounterIncrement ->handleAction(CounterAction.IncrementClicked)
            is CounterIntent.CounterDecrement -> handleAction(CounterAction.DecrementClicked)
        }
    }
    //action ->Result

    fun handleAction(action: CounterAction) {
        when (action) {
            is CounterAction.IncrementClicked -> {
                counterModel.increment()
               result(CounterResult.UpdatedCounter(counterModel.getCounter()))

            }
            is CounterAction.DecrementClicked -> {
               counterModel.decrement()
                result(CounterResult.UpdatedCounter(counterModel.getCounter()))
            }
        }
    }

    //result->update ui state
    fun result(result: CounterResult){
        when(result) {
           is CounterResult.UpdatedCounter-> {
                _uiState.update { it.copy(counter = result.counter) }
            }
        }
    }


}