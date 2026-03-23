package teja.example.mod3casestudy2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val item = intent.getParcelableExtra<Item>("item")

        findViewById<TextView>(R.id.nameDetail).text = item?.name
        findViewById<TextView>(R.id.phoneDetail).text = item?.phone
        findViewById<TextView>(R.id.emailDetail).text = item?.email
    }
}