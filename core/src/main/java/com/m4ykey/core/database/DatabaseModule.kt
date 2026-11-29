package com.m4ykey.core.database

import androidx.room3.Room
import com.m4ykey.core.database.migration.MIGRATION_1_2
import com.m4ykey.core.database.migration.MIGRATION_2_3
import com.m4ykey.core.database.migration.MIGRATION_3_4
import com.m4ykey.core.database.migration.MIGRATION_4_5
import com.m4ykey.core.database.migration.MIGRATION_5_6
import com.m4ykey.core.database.migration.MIGRATION_6_7
import com.m4ykey.core.database.migration.MIGRATION_7_8
import com.m4ykey.core.database.migration.MIGRATION_8_9
import com.m4ykey.core.database.migration.MIGRATION_9_10
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "app_database"
        )
            .addMigrations(
                MIGRATION_1_2,
                MIGRATION_2_3,
                MIGRATION_3_4,
                MIGRATION_4_5,
                MIGRATION_5_6,
                MIGRATION_6_7,
                MIGRATION_7_8,
                MIGRATION_8_9,
                MIGRATION_9_10
            )
            .build()
    }

    single { get<AppDatabase>().albumDao() }
    single { get<AppDatabase>().lyricsDao() }
    single { get<AppDatabase>().searchDao() }
    single { get<AppDatabase>().newReleaseDao() }
    single { get<AppDatabase>().artistReleaseDao() }
    single { get<AppDatabase>().artistDao() }
}