//package com.example.myglide.glide
//
//import androidx.lifecycle.DefaultLifecycleObserver
//import androidx.lifecycle.LifecycleOwner
//import com.example.myglide.Engine
//import com.example.myglide.LoggingImageView
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.Job
//import kotlinx.coroutines.SupervisorJob
//import kotlinx.coroutines.launch
//import kotlinx.coroutines.withContext
//import java.util.concurrent.ConcurrentHashMap
//
//
//class RequestManager(private val lifecycleOwner: LifecycleOwner) : DefaultLifecycleObserver {
//
//    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
//
//    private val activeJobs = ConcurrentHashMap<LoggingImageView, Job>()
//
//
//    fun load(url: String): RequestBuilder {
//        return RequestBuilder(this, url)
//    }
//
//
//    fun executeRequest(url: String, imageView: LoggingImageView, reqWidth: Int, reqHeight: Int) {
//        activeJobs[imageView]?.cancel()
//        activeJobs[imageView] = scope.launch {
//            val bitmap = Engine.loadImage(url, reqWidth, reqHeight)
//            withContext(Dispatchers.Main) {
//                imageView.setImageBitmap(bitmap)
//            }
//        }
//    }
//}