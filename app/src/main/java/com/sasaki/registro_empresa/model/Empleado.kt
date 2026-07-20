package com.sasaki.registro_empresa.model

data class Empleado(
    val id: Long,
    val nombreCompleto: String,
    val cargo: String,
    val departamento: String,
    val salario: Double,
    val fechaContratacion: String
)
