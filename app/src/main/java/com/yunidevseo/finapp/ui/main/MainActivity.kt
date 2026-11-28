package com.yunidevseo.finapp.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import android.view.MenuItem
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView
import com.yunidevseo.finapp.R
import com.yunidevseo.finapp.ui.category.CategoryManagerActivity
import com.yunidevseo.finapp.ui.report.ReportsActivity
import com.yunidevseo.finapp.ui.settings.SettingsActivity
import com.yunidevseo.finapp.ui.transaction.TransactionManagerActivity

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var toolbar: MaterialToolbar
    private lateinit var navView: NavigationView
    private lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Edge-to-edge
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val sys = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(sys.left, sys.top, sys.right, sys.bottom)
            insets
        }

        // Referencia vistas
        drawerLayout = findViewById(R.id.drawer_layout)
        toolbar      = findViewById(R.id.toolbar)
        navView      = findViewById(R.id.nav_view)

        // Usa el toolbar como ActionBar
        setSupportActionBar(toolbar)

        // Crea el toggle (hamburguesa) y sincronízalo
            toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.drawer_open,   // ← más claro y correcto
            R.string.drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Listener de items del NavigationView
        navView.setNavigationItemSelectedListener(this)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        // Cierra el drawer
        drawerLayout.closeDrawers()

        when (item.itemId) {
            R.id.nav_transactions -> {
                // Muestra un mensaje y abre la actividad correspondiente
                Toast.makeText(this, "Movimientos seleccionados", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, TransactionManagerActivity::class.java))
            }
            R.id.nav_categories -> {
                // Muestra un mensaje y abre la actividad correspondiente
                Toast.makeText(this, "Categorías seleccionadas", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, CategoryManagerActivity::class.java))
            }
            R.id.nav_reports -> {
                // Muestra un mensaje y abre la actividad correspondiente
                Toast.makeText(this, "Reportes seleccionados", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, ReportsActivity::class.java))
            }
            R.id.nav_settings -> {
                // Muestra un mensaje y abre la actividad correspondiente
                Toast.makeText(this, "Ajustes seleccionados", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, SettingsActivity::class.java))
            }
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Permite al toggle manejar el clic en el ícono
        if (toggle.onOptionsItemSelected(item)) {
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
