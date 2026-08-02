//Backend of a button for layout transition.


//xml
//<Button
    //android:id="@+id/changeLayoutButton"
    //android:layout_width="wrap_content"
    //android:layout_height="wrap_content"
    //android:text="Ir para a próxima tela" />

    //package here

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mybutton: Button = findViewById(R.id.changeLayoutButton) // Get the id here
        mybutton.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
    }
}