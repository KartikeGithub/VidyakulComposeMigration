package com.vijayi.vidyakulxml.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vijayi.vidyakulxml.models.Users
import com.vijayi.vidyakulxml.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _usersResult = MutableLiveData<Result<List<Users>>>()
    val usersResult: LiveData<Result<List<Users>>> = _usersResult

    fun getUsers(){

        viewModelScope.launch {
            try {
                val response = userRepository.getUsers()

                _usersResult.postValue(Result.success(response))
            } catch (e: Exception){
                _usersResult.postValue(Result.failure(e))
            }
        }
    }
}