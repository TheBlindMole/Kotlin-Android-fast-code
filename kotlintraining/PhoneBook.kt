// Phone book; in alphabetical order, it has a division by letter. Each contact is sent to its respective initial and has a random background color.

//xml example
/*  
<TextView
        android:id="@+id/contactTab"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="A"
        android:textSize="14sp"
        android:textStyle="bold"
        android:textColor="@android:color/darker_gray"
        android:paddingBottom="4dp"
        android:paddingTop="4dp" />

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:gravity="center_vertical"
        android:padding="4dp">

        //background color
        <ImageView
            android:id="@+id/contactAvatar"
            android:layout_width="40dp"
            android:layout_height="40dp"
            android:layout_marginEnd="12dp" />

        //contact name
        <TextView
            android:id="@+id/contactName"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="John Doe"
            android:textSize="16sp"
            android:textColor="@android:color/black" />
*/

// random color generator

import android.graphics.drawable.GradientDrawable
import android.widget.ImageView
import kotlin.random.Random

fun getRandomColor(): Int {
    val red = Random.nextInt(100, 200)
    val green = Random.nextInt(100, 200)
    val blue = Random.nextInt(100, 200)
    return android.graphics.Color.rgb(red, green, blue)
}

fun setAvatarBackground(imageView: ImageView, initial: Char) {
    val drawable = GradientDrawable().apply {
        shape = GradientDrawable.OVAL
        setColor(getRandomColor())
    }
    imageView.background = drawable
}


//recycle views in a list adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class Contact(val name: String)

class ContactAdapter(private val contactList: List<Contact>) :
    RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {
    
        class ContactViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val contactTab: TextView = view.findViewById(R.id.contactTab)
            val contactName: TextView = view.findViewById(R.id.contactName)
            val contactAvatar: ImageView = view.findViewById(R.id.contactAvatar)
        }   

        override fun onCreateViewHolde(parent: ViewGroup, viewType: Int): ContactViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.contact_item, parent, false)
            return ContactViewHolder(view)
        }
        override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
            val contact = contactList[position]
            val currentInitial = contact.name.first().uppercaseChar()

            holder.contactName.text = contact.name

            if (position == 0 || contactList[position - 1].name.first().uppercaseChar() != currentInitial) {
                holder.contactTab.visibility = View.VISIBLE
                holder.contactTab.text = currentInitial.toString()
            }
            else{
                holder.contactTab.visibility = View.GONE
            }
            setAvatarBackground(holder.contactAvatar, currentInitial)
            } 
            override fun getItemCount(): Int = contactList.size
        }























