package com.edaakyil.app.flags.ui.demo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.edaakyil.app.flags.FlagsApplication
import com.edaakyil.app.flags.data.IMarsPhotosRepository
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

/**
 * UI state for the Home screen
 */
sealed interface DemoUiState {
    data class Success(val photos: String) : DemoUiState
    object Error : DemoUiState
    object Loading : DemoUiState
}

class DemoViewModel(
    // the ViewModel can call the repository object to retrieve Mars data
    private val marsPhotosRepository: IMarsPhotosRepository  // Add repository to ViewModel
) : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var demoUiState: DemoUiState by mutableStateOf(DemoUiState.Loading)
        private set

    /**
     * Call getMarsPhotos() on init so we can display status immediately.
     */
    init {
        getMarsPhotos()
    }

    /**
     * Gets Mars photos information from the Mars API Retrofit service and updates the
     * [MarsPhoto] [List] [MutableList].
     */
    private fun getMarsPhotos() {
        // launch the coroutine using viewModelScope.launch
        viewModelScope.launch {
            // The demoUiState is a mutable state object that represents the status of the most recent web request.
            demoUiState = DemoUiState.Loading
            demoUiState = try {
                val listResult = marsPhotosRepository.getMarsPhotos()

                DemoUiState.Success(
                    //photos = "Success: ${listResult.size} Mars photos retrieved"
                    photos = listResult.toString()
                )
            } catch (e: IOException) {
                DemoUiState.Error
            } catch (e: HttpException) {
                DemoUiState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as FlagsApplication)
                val marsPhotosRepository = application.container.marsPhotosRepository
                DemoViewModel(marsPhotosRepository = marsPhotosRepository)
            }
        }
    }
}
