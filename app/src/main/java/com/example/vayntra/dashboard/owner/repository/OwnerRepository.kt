package com.example.vayntra.dashboard.owner.repository

import android.content.Context
import androidx.lifecycle.LiveData
import com.example.vayntra.dashboard.owner.db.OwnerDatabase
import com.example.vayntra.dashboard.owner.db.OwnerEntity

class OwnerRepository(context: Context) {

    private val dao = OwnerDatabase.get(context).ownerDao()

    fun observeOwner(): LiveData<OwnerEntity?> = dao.observeOwner()

    suspend fun save(owner: OwnerEntity) {
        dao.insertOwner(owner)
    }
}
