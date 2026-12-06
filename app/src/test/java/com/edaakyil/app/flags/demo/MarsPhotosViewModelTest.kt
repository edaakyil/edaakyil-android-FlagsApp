package com.edaakyil.app.flags.demo

import com.edaakyil.app.flags.demo.fake.FakeDataSource
import com.edaakyil.app.flags.demo.fake.FakeNetworkMarsPhotosRepository
import com.edaakyil.app.flags.rules.TestDispatcherRule
import com.edaakyil.app.flags.ui.demo.DemoUiState
import com.edaakyil.app.flags.ui.demo.DemoViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class MarsPhotosViewModelTest {
    @get:Rule
    val testDispatcher = TestDispatcherRule()

    @Test
    fun marsViewModel_getMarsPhotos_verifyMarsUiStateSuccess() = runTest {
        val repository = FakeNetworkMarsPhotosRepository()
        val marsViewModel = DemoViewModel(marsPhotosRepository = repository)

        val expected = DemoUiState.Success(photos = FakeDataSource.photosList.toString())
        val actual = marsViewModel.demoUiState

        assertEquals(expected, actual)
    }
}