package com.yunidevseo.finapp.ui.report

import android.os.Bundle
import com.yunidevseo.finapp.R
import com.yunidevseo.finapp.ui.base.BaseDrawerActivity

class ReportsActivity : BaseDrawerActivity(
    layoutRes = R.layout.activity_reports,
    titleRes = R.string.nav_reports
) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Aquí irán tus reportes, estadísticas, gráficos, etc.
    }
}
