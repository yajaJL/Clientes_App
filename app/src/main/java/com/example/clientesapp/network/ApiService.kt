package com.example.clientesapp.network

import com.example.clientesapp.model.Cliente
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("clientes")
    fun getClientes(): Call<List<Cliente>>

}