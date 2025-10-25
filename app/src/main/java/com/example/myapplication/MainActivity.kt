package com.example.myapplication

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var currentImage=0
    var places=arrayOf("India gate","Redfort")
    lateinit var image: ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        val next=findViewById<ImageButton>(R.id.btnnext)
        val prev=findViewById<ImageButton>(R.id.btnprev)
        val placename=findViewById<TextView>(R.id.tvname)
        next.setOnClickListener {
//            i want to get the next image'
            var idcurrimage="pic$currentImage"
//            i have to get the inger adress associated with each view
            var idcurrentres=this.resources.getIdentifier(idcurrimage,"id",packageName)
            image=findViewById(idcurrentres)
            image.alpha=0f

            currentImage=(2+currentImage+1)%2
            var idImagetoshowstring="pic$currentImage"
            var idshowres=this.resources.getIdentifier(idImagetoshowstring,"id",packageName)
            image=findViewById(idshowres)
            image.alpha=1f
            placename.text=places[currentImage]


        }
        prev.setOnClickListener {
//            i want to see the previous images
            var idcurrimage="pic$currentImage"
//            i have to get the inger adress associated with each view
            var idcurrentres=this.resources.getIdentifier(idcurrimage,"id",packageName)
            image=findViewById(idcurrentres)
            image.alpha=0f
            currentImage=(2+currentImage-1)%2
//            if(currentImage<0) currentImage=0;

            var idImagetoshowstring="pic$currentImage"
            var idshowres=this.resources.getIdentifier(idImagetoshowstring,"id",packageName)
            image=findViewById(idshowres)
            image.alpha=1f
            placename.text=places[currentImage]

        }

    }
}