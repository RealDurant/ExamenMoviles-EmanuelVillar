package com.example.examenretrofit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.examenretrofit.data.model.CharacterDto
import com.example.examenretrofit.data.remote.ProductosNetwork
import com.example.examenretrofit.data.repository.PostRepository
import kotlinx.coroutines.launch
class PostViewModel : ViewModel() {

    private val repository = PostRepository(ProductosNetwork.api)

    var state by mutableStateOf<UiState<List<CharacterDto>>>(UiState.Loading)
        private set

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            state = UiState.Loading
            state = try {
                UiState.Success(repository.getProducts())
            } catch (e: Exception) {
                UiState.Error(e.message ?: "Error cargando productos")
            }
        }
    }
}
