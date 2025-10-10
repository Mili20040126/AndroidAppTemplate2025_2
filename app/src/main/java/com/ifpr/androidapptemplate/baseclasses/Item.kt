package com.ifpr.androidapptemplate.baseclasses

data class Item(
    var titulo: String? = null,
    val autor: String? = null,
    val anoPublicacao: String? = null,
    val edicao: String? = null,
    val numeroDePaginas: String? = null,
    val descricao: String? = null,
    val base64Image: String? = null,
    val imageUrl: String? = null
)
