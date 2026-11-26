package com.morivia.tv.di

import com.morivia.tv.core.auth.AuthManager
import com.morivia.tv.core.plugin.PluginManager
import com.morivia.tv.core.plugin.PluginRuntime
import com.morivia.tv.core.plugin.cloudstream.ExternalExtensionLoader
import com.morivia.tv.core.plugin.cloudstream.ExternalExtensionRunner
import com.morivia.tv.core.plugin.cloudstream.ExternalRepoParser
import com.morivia.tv.core.sync.PluginSyncService
import com.morivia.tv.data.local.PluginDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PluginModule {

    @Provides
    @Singleton
    fun providePluginRuntime(): PluginRuntime {
        return PluginRuntime()
    }

    @Provides
    @Singleton
    fun providePluginManager(
        dataStore: PluginDataStore,
        runtime: PluginRuntime,
        pluginSyncService: PluginSyncService,
        authManager: AuthManager,
        externalRepoParser: ExternalRepoParser,
        externalExtensionLoader: ExternalExtensionLoader,
        externalExtensionRunner: ExternalExtensionRunner
    ): PluginManager {
        return PluginManager(
            dataStore, runtime, pluginSyncService, authManager,
            externalRepoParser, externalExtensionLoader, externalExtensionRunner
        )
    }
}
