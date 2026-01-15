package com.dam2.module

import kotlinx.serialization.Serializable

@Serializable
sealed class TipoMotor

@Serializable
data class Combustion(val tipoCombustible: TipoCombustible) : TipoMotor()

@Serializable
object Electrico : TipoMotor()

@Serializable
data class Hibrido(val enchufable: Boolean) : TipoMotor()

@Serializable
enum class TipoCombustible {
    DIESEL,
    GASOLINA,
    HIDROGENO,
    NITROMETANO
}

@Serializable
enum class Extra {
    ALERON,
    TECHO_SOLAR,
    ASIENTOS_CALEFACTABLES,
    EQUIPO_SONIDO,
    LLANTAS,
    APARCAMIENTO_AUTOMATICO
}

@Serializable
data class Coche(
    val id: Int = 0,
    val marca: String,
    val modelo: String,
    val cv: Int,
    val tipo: TipoMotor,
    val matricula: String,
    val numeroDePuertas: Int,
    val color: String,
    val extras: List<Extra>
)
