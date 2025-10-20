//package com.example.myglide.glide
//
//import android.util.Log
//import com.example.myglide.LoggingImageView
//import com.example.myglide.size.ViewSizeResolver
//
//class RequestBuilder(
//    private val requestManager: RequestManager,
//    private val url: String
//) {
//    fun into(imageView: LoggingImageView) {
//        ViewSizeResolver.getSize(imageView) { width, height ->
//            requestManager.executeRequest(url, imageView, reqWidth = width, reqHeight = height)
//        }
//    }
//}