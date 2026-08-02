// Kotlin uses a text ID to change the greeting according to the time of day.


//XML example :)
//<TextView
    //android:id="@+id/greeting"
    //android:layout_width="wrap_content"
    //android:layout_height="wrap_content"
    //android:text="Carregando saudação..."
    //android:textSize="24sp"
    //android:textStyle="bold" />

//package here "com.blindmole.app"


//all imports here
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(saveInstanceState)
        setContentView(R.layout.activity_main)

        val greetingTextView: TextView = findViewById(R.id.greeting) //id here
        val currentHour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)

        val message = when (currentHour) {
            in 5..11 -> "Good morning!"
            in 12..17 -> "Good afternoon!"
            in 18..21 -> "Good evening!"
            else -> "Good night!"
        }
        greetingTextView.text = message
    }
}