//package com.example.myglide.glide
//
//import android.content.Context
//import android.content.ContextWrapper
//import androidx.lifecycle.LifecycleOwner
//import java.util.concurrent.ConcurrentHashMap
//
//
//object MyGlide {
//    private val lifecycleOwnerToRequestManager = ConcurrentHashMap<LifecycleOwner, RequestManager>()
//
//    fun with(context: Context): RequestManager {
//        val lifecycleOwner = context.findLifecycleOwner()
//
//        if (lifecycleOwner != null) {
//            return lifecycleOwnerToRequestManager
//                .getOrPut(lifecycleOwner) { RequestManager(lifecycleOwner) }
//        } else {
//            throw IllegalArgumentException(
//                "MyGlide.with() must be called with a context that is a LifecycleOwner"
//            )
//        }
//    }
//}
//
//
//fun Context.findLifecycleOwner(): LifecycleOwner? = when (this) {
//    is LifecycleOwner -> this
//    is ContextWrapper -> baseContext.findLifecycleOwner()
//    else -> null
//}
