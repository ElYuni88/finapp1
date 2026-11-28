package com.yunidevseo.finapp.ui.base

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.navigation.NavigationView
import com.yunidevseo.finapp.R
import com.yunidevseo.finapp.databinding.ActivityBaseDrawerBinding
import com.yunidevseo.finapp.ui.category.CategoryManagerActivity
import com.yunidevseo.finapp.ui.main.MainActivity
import com.yunidevseo.finapp.ui.report.ReportsActivity
import com.yunidevseo.finapp.ui.settings.SettingsActivity
import com.yunidevseo.finapp.ui.transaction.TransactionManagerActivity

open class BaseDrawerActivity(
    private val layoutRes: Int,
    private val titleRes: Int
) : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityBaseDrawerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inflar layout base con ViewBinding
        binding = ActivityBaseDrawerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Inflar layout específico dentro del content_frame
        layoutInflater.inflate(layoutRes, binding.contentFrame, true)

        // 3. Configurar Toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(titleRes)

        // 4. Drawer toggle
        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.nav_open,
            R.string.nav_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // 5. Listener del menú
        binding.navView.setNavigationItemSelectedListener(this)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        binding.drawerLayout.closeDrawers()
        when (item.itemId) {
            R.id.nav_home         -> startActivity(Intent(this, MainActivity::class.java))
            R.id.nav_transactions -> startActivity(Intent(this, TransactionManagerActivity::class.java))
            R.id.nav_categories   -> startActivity(Intent(this, CategoryManagerActivity::class.java))
            R.id.nav_reports      -> startActivity(Intent(this, ReportsActivity::class.java))
            R.id.nav_settings     -> startActivity(Intent(this, SettingsActivity::class.java))
        }
        return true
    }
}
