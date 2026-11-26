package com.morivia.tv.core.di

import com.morivia.tv.data.repository.AddonRepositoryImpl
import com.morivia.tv.data.repository.CatalogRepositoryImpl
import com.morivia.tv.data.repository.LibraryRepositoryImpl
import com.morivia.tv.data.repository.MetaRepositoryImpl
import com.morivia.tv.data.repository.StreamRepositoryImpl
import com.morivia.tv.data.repository.SubtitleRepositoryImpl
import com.morivia.tv.data.repository.SyncRepositoryImpl
import com.morivia.tv.data.repository.WatchProgressRepositoryImpl
import com.morivia.tv.domain.repository.AddonRepository
import com.morivia.tv.domain.repository.CatalogRepository
import com.morivia.tv.domain.repository.LibraryRepository
import com.morivia.tv.domain.repository.MetaRepository
import com.morivia.tv.domain.repository.StreamRepository
import com.morivia.tv.domain.repository.SubtitleRepository
import com.morivia.tv.domain.repository.SyncRepository
import com.morivia.tv.domain.repository.WatchProgressRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAddonRepository(impl: AddonRepositoryImpl): AddonRepository

    @Binds
    @Singleton
    abstract fun bindCatalogRepository(impl: CatalogRepositoryImpl): CatalogRepository

    @Binds
    @Singleton
    abstract fun bindLibraryRepository(impl: LibraryRepositoryImpl): LibraryRepository

    @Binds
    @Singleton
    abstract fun bindMetaRepository(impl: MetaRepositoryImpl): MetaRepository

    @Binds
    @Singleton
    abstract fun bindStreamRepository(impl: StreamRepositoryImpl): StreamRepository

    @Binds
    @Singleton
    abstract fun bindSubtitleRepository(impl: SubtitleRepositoryImpl): SubtitleRepository

    @Binds
    @Singleton
    abstract fun bindSyncRepository(impl: SyncRepositoryImpl): SyncRepository

    @Binds
    @Singleton
    abstract fun bindWatchProgressRepository(impl: WatchProgressRepositoryImpl): WatchProgressRepository
}
