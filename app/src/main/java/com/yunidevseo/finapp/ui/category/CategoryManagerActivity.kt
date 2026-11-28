package com.yunidevseo.finapp.ui.category

import android.os.Bundle
import com.yunidevseo.finapp.R
import com.yunidevseo.finapp.ui.base.BaseDrawerActivity

class CategoryManagerActivity : BaseDrawerActivity(
    layoutRes = R.layout.activity_category_manager,
    titleRes = R.string.nav_categories
) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Aquí va la lógica de categoría, como cargar y gestionar los chips
    }
}
