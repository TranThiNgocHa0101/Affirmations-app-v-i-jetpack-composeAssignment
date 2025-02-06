package com.example.affirmationsapp.model


import android.content.res.Resources
import android.provider.MediaStore.Images
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Affirmation(@StringRes val stringResourceId: Int , @DrawableRes val imageResourceId:Int)
