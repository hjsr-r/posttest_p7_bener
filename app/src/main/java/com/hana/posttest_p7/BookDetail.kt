package com.hana.posttest_p7

import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.hana.posttest_p7.databinding.BookDetailBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

class BookDetail : AppCompatActivity() {

    private lateinit var binding: BookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = BookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = intent.getSerializableExtra("EXTRA_BOOK") as? Book

        if (book != null) {
            binding.txtDetailTitle.text = book.title
            binding.txtDetailOriginalTitle.text = book.originalTitle
            binding.txtDetailRelease.text = book.releaseDate
            binding.txtDetailDesc.text = book.description
            binding.txtDetailPages.text = "Pages: ${book.pages}"

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val url = URL(book.cover)
                    val bitmap = BitmapFactory.decodeStream(url.openStream())
                    withContext(Dispatchers.Main) {
                        binding.imgDetailCover.setImageBitmap(bitmap)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
}