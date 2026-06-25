package com.sidia.tracker.di

import android.content.Context
import androidx.room.Room
import com.google.android.gms.location.LocationServices
import com.sidia.tracker.core.database.AppDatabase
import com.sidia.tracker.core.location.AndroidLocationClient
import com.sidia.tracker.core.location.LocationConfig
import com.sidia.tracker.core.location.LocationFilter
import com.sidia.tracker.core.network.ApiClient
import com.sidia.tracker.core.network.interceptors.AuthInterceptor
import com.sidia.tracker.core.network.interceptors.HttpLoggingInterceptorFactory
import com.sidia.tracker.core.security.SecureStorage
import com.sidia.tracker.core.security.TokenManager
import com.sidia.tracker.core.utils.Constants
import com.sidia.tracker.feature.auth.data.AuthApi
import com.sidia.tracker.feature.auth.data.AuthRepositoryImpl
import com.sidia.tracker.feature.auth.domain.LoginUseCase
import com.sidia.tracker.feature.location.data.LocationApi
import com.sidia.tracker.feature.location.data.LocationRepositoryImpl
import com.sidia.tracker.feature.location.domain.GetLocationStreamUseCase
import com.sidia.tracker.feature.location.domain.SendLocationUseCase
import com.sidia.tracker.feature.users.data.UsersApi
import com.sidia.tracker.feature.users.data.UsersRepositoryImpl
import com.sidia.tracker.feature.users.domain.GetUsersUseCase

class AppModule(context: Context) {
    private val secureStorage = SecureStorage(context)
    private val tokenManager = TokenManager(secureStorage)

    private val retrofit = ApiClient.create(
        baseUrl = Constants.API_BASE_URL,
        interceptors = listOf(
            AuthInterceptor(tokenManager),
            HttpLoggingInterceptorFactory.create()
        )
    )

    private val database = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "sidia-tracker.db"
    ).build()

    private val locationClient = AndroidLocationClient(
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context),
        config = LocationConfig(),
        filter = LocationFilter()
    )

    private val authRepository = AuthRepositoryImpl(
        api = retrofit.create(AuthApi::class.java),
        tokenManager = tokenManager
    )

    private val locationRepository = LocationRepositoryImpl(
        api = retrofit.create(LocationApi::class.java),
        locationDao = database.locationDao()
    )

    private val usersRepository = UsersRepositoryImpl(
        api = retrofit.create(UsersApi::class.java)
    )

    val loginUseCase = LoginUseCase(authRepository)
    val getLocationStreamUseCase = GetLocationStreamUseCase(locationClient)
    val sendLocationUseCase = SendLocationUseCase(locationRepository)
    val getUsersUseCase = GetUsersUseCase(usersRepository)
}
