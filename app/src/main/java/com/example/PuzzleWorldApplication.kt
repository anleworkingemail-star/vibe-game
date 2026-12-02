package com.example

import android.app.Application
import com.example.data.local.PuzzleWorldDatabase
import com.example.data.preferences.SettingsDataStore
import com.example.data.repository.PuzzleWorldRepository

class AppContainer(application: Application) {
  val database: PuzzleWorldDatabase by lazy { PuzzleWorldDatabase.getInstance(application) }

  val settingsDataStore: SettingsDataStore by lazy { SettingsDataStore(application) }

  val repository: PuzzleWorldRepository by lazy {
    PuzzleWorldRepository(database = database, settingsDataStore = settingsDataStore)
  }
}

class PuzzleWorldApplication : Application() {
  lateinit var container: AppContainer
    private set

  override fun onCreate() {
    super.onCreate()
    container = AppContainer(this)
  }
}
