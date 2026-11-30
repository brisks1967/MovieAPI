package com.practicum.movieapi.data

import com.practicum.movieapi.data.dto.Response

interface NetworkClient {
    fun doRequest(request: Any): Response

}