package campalans.m8.retrofitjc

import com.google.gson.annotations.SerializedName

data class Dispositiu(
    val id: Long? = null,

    @SerializedName("nom")
    val name: String,

    val idCategoria: Int,

    val categoria: String? = null,

    @SerializedName("estat")
    val estat: String
)