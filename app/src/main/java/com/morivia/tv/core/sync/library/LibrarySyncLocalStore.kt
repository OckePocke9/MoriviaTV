package com.morivia.tv.core.sync.library

import com.morivia.tv.domain.model.LibraryDeltaApplyResult
import com.morivia.tv.domain.model.LibraryDeltaEvent
import com.morivia.tv.domain.model.LibrarySnapshotApplyResult
import com.morivia.tv.domain.model.LibrarySyncState
import com.morivia.tv.domain.model.SavedLibraryItem

interface LibrarySyncLocalStore {
    suspend fun getSyncState(profileId: Int): LibrarySyncState

    suspend fun applyRemoteSnapshot(
        profileId: Int,
        remoteItems: Collection<SavedLibraryItem>,
        cursorEventId: Long
    ): LibrarySnapshotApplyResult

    suspend fun applyRemoteDelta(
        profileId: Int,
        events: Collection<LibraryDeltaEvent>
    ): LibraryDeltaApplyResult

    suspend fun queueAllItemsForPush(profileId: Int): LibrarySyncState

    suspend fun acknowledgePush(
        profileId: Int,
        expectedMutationRevision: Long
    ): Boolean
}
