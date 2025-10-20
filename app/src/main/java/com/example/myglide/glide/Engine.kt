//package com.example.myglide
//
//import android.graphics.Bitmap
//import android.graphics.BitmapFactory
//import okhttp3.OkHttpClient
//import okhttp3.Request
//
//
//object Engine {
//
//    private val client = OkHttpClient()
//
//    fun loadImage(url: String, reqWidth: Int, reqHeight: Int): Bitmap {
//        val bytes = downloadBytes(url)
//        return decodeBitmap(bytes, reqHeight = reqHeight, reqWidth = reqWidth)
//    }
//
//    private fun downloadBytes(url: String): ByteArray {
//        val request = Request.Builder().url(url).build()
//        return client.newCall(request).execute().use { response ->
//            require(response.isSuccessful) {
//                "Failed to download image from url"
//            }
//            response.body.bytes()
//        }
//    }
//
//    private fun decodeBitmap(bytes: ByteArray, reqHeight: Int, reqWidth: Int): Bitmap {
//        val options = BitmapFactory.Options()
//        options.inJustDecodeBounds = true
//        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
//
//        options.inSampleSize = calculateInSampleSize(options, reqHeight = reqHeight, reqWidth = reqWidth)
//        options.inJustDecodeBounds = false
//        return BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
//    }
//
//    private fun calculateInSampleSize(options: BitmapFactory.Options, reqWidth: Int, reqHeight: Int): Int {
//        // Raw height and width of image
//        val (height: Int, width: Int) = options.run { outHeight to outWidth }
//        var inSampleSize = 1
//
//        if (height > reqHeight || width > reqWidth) {
//
//            val halfHeight: Int = height / 2
//            val halfWidth: Int = width / 2
//
//            // Calculate the largest inSampleSize value that is a power of 2 and keeps both
//            // height and width larger than the requested height and width.
//            while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
//                inSampleSize *= 2
//            }
//        }
//
//        return inSampleSize
//    }
//}