package com.girhan.posttest7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.girhan.posttest7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = intent.getSerializableExtra("book") as Book

        binding.txtDetailTitle.text = book.title
        binding.txtDetailRelease.text = book.releaseDate
        binding.txtDetailDesc.text = book.description

        Glide.with(this)
            .load(book.cover)
            .into(binding.imgDetailCover)


    }
}
