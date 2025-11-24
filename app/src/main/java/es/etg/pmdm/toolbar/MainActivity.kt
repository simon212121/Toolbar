package es.etg.pmdm.toolbar

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.setTitle(R.string.app_name)

        setSupportActionBar(toolbar)

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        super.onCreateOptionsMenu(menu)
        if(menu!=null) {

            for ((index, valor) in MenuToolbar.MENUS.withIndex()) {
                menu.add(Menu.NONE, index , Menu.NONE, valor)
            }
        }
        return true;
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        Toast.makeText(this, item.title.toString(), Toast.LENGTH_SHORT).show()

        if(item.toString() == getString(R.string.MENU_OPC_CERRAR)){
            navegar();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private fun navegar() {}

    object MenuToolbar {
        val MENUS =arrayOf (R.string.MENU_OPC_ABRIR, R.string.MENU_OPC_CERRAR, R.string.MENU_OPC_3, R.string.MENU_OPC_4 )

    }
}