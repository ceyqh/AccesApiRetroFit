package campalans.m8.retrofitjc

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface DispositiuService {

    @GET(Constants.OBJECTS_PATH)
    suspend fun getAllDispositius(): List<Dispositiu>

    @GET("${Constants.OBJECTS_PATH}/{id}")
    suspend fun getDispositiuById(@Path("id") id: Long): Dispositiu

    @POST(Constants.OBJECTS_PATH)
    suspend fun createDispositiu(@Body dispositiu: Dispositiu): Dispositiu

    @DELETE("${Constants.OBJECTS_PATH}/{id}")
    suspend fun deleteDispositiu(@Path("id") id: Long): Response<Unit>
}