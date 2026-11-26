package com.morivia.tv.core.di

import com.morivia.tv.data.simkl.AndroidSimklAuthStorage
import com.morivia.tv.data.simkl.AndroidSimklSyncStorage
import com.morivia.tv.data.simkl.SimklAuthStorage
import com.morivia.tv.data.simkl.SimklApiSyncRemote
import com.morivia.tv.data.simkl.SimklSyncRemote
import com.morivia.tv.data.simkl.SimklSyncStorage
import com.morivia.tv.core.tracking.TrackingLibraryProvider
import com.morivia.tv.core.tracking.TrackingProvider
import com.morivia.tv.data.repository.TraktTrackingLibraryProvider
import com.morivia.tv.data.repository.TraktTrackingProvider
import com.morivia.tv.data.simkl.SimklLibraryService
import com.morivia.tv.core.tracking.TrackingHistoryWriter
import com.morivia.tv.core.tracking.TrackingProgressProvider
import com.morivia.tv.core.tracking.TrackingRatingProvider
import com.morivia.tv.data.repository.TraktTrackingHistoryWriter
import com.morivia.tv.data.repository.TraktTrackingProgressProvider
import com.morivia.tv.data.simkl.SimklTrackingHistoryWriter
import com.morivia.tv.data.simkl.SimklTrackingProgressProvider
import com.morivia.tv.data.simkl.SimklTrackingProvider
import com.morivia.tv.core.profile.ProfileScopedCredentialStore
import com.morivia.tv.data.mdblist.MdbListTrackingHistoryWriter
import com.morivia.tv.data.mdblist.MdbListTrackingProgressProvider
import com.morivia.tv.data.mdblist.MdbListTrackingProvider
import com.morivia.tv.data.mdblist.MdbListUserRatings
import com.morivia.tv.data.simkl.SimklRatings
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TrackingModule {
    @Binds
    @IntoSet
    abstract fun bindMdbListLibrary(provider: com.morivia.tv.data.mdblist.MdbListTrackingLibraryProvider): TrackingLibraryProvider

    @Binds
    @IntoSet
    abstract fun bindMdbListProvider(provider: MdbListTrackingProvider): TrackingProvider

    @Binds
    @IntoSet
    abstract fun bindMdbListProgress(provider: MdbListTrackingProgressProvider): TrackingProgressProvider

    @Binds
    @IntoSet
    abstract fun bindMdbListHistory(writer: MdbListTrackingHistoryWriter): TrackingHistoryWriter

    @Binds
    @IntoSet
    abstract fun bindMdbListRatings(provider: MdbListUserRatings): TrackingRatingProvider

    @Binds
    @IntoSet
    abstract fun bindSimklRatings(provider: SimklRatings): TrackingRatingProvider

    @Binds
    @Singleton
    abstract fun bindSimklAuthStorage(storage: AndroidSimklAuthStorage): SimklAuthStorage

    @Binds
    @IntoSet
    abstract fun bindSimklProfileScopedCredentialStore(
        storage: AndroidSimklAuthStorage
    ): ProfileScopedCredentialStore

    @Binds
    @Singleton
    abstract fun bindSimklSyncStorage(storage: AndroidSimklSyncStorage): SimklSyncStorage

    @Binds
    @Singleton
    abstract fun bindSimklSyncRemote(remote: SimklApiSyncRemote): SimklSyncRemote

    @Binds
    @IntoSet
    abstract fun bindTraktTrackingLibraryProvider(
        provider: TraktTrackingLibraryProvider
    ): TrackingLibraryProvider

    @Binds
    @IntoSet
    abstract fun bindSimklTrackingLibraryProvider(
        provider: SimklLibraryService
    ): TrackingLibraryProvider

    @Binds
    @IntoSet
    abstract fun bindTraktTrackingProgressProvider(
        provider: TraktTrackingProgressProvider
    ): TrackingProgressProvider

    @Binds
    @IntoSet
    abstract fun bindSimklTrackingProgressProvider(
        provider: SimklTrackingProgressProvider
    ): TrackingProgressProvider

    @Binds
    @IntoSet
    abstract fun bindTraktTrackingHistoryWriter(
        writer: TraktTrackingHistoryWriter
    ): TrackingHistoryWriter

    @Binds
    @IntoSet
    abstract fun bindSimklTrackingHistoryWriter(
        writer: SimklTrackingHistoryWriter
    ): TrackingHistoryWriter

    @Binds
    @IntoSet
    abstract fun bindTraktTrackingProvider(
        provider: TraktTrackingProvider
    ): TrackingProvider

    @Binds
    @IntoSet
    abstract fun bindSimklTrackingProvider(
        provider: SimklTrackingProvider
    ): TrackingProvider
}
