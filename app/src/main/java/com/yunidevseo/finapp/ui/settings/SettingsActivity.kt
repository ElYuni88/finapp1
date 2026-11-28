package com.yunidevseo.finapp.ui.settings

import android.os.Bundle
import com.yunidevseo.finapp.R
import com.yunidevseo.finapp.ui.base.BaseDrawerActivity

class SettingsActivity : BaseDrawerActivity(
    layoutRes = R.layout.activity_settings,
    titleRes = R.string.nav_settings
) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Aquí puedes cargar preferencias, temas, idioma, etc.
    }
}
