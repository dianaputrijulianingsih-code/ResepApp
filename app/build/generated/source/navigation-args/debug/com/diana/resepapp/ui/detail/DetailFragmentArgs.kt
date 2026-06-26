package com.diana.resepapp.ui.detail

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class DetailFragmentArgs(
  public val mealId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("mealId", this.mealId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("mealId", this.mealId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): DetailFragmentArgs {
      bundle.setClassLoader(DetailFragmentArgs::class.java.classLoader)
      val __mealId : String?
      if (bundle.containsKey("mealId")) {
        __mealId = bundle.getString("mealId")
        if (__mealId == null) {
          throw IllegalArgumentException("Argument \"mealId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"mealId\" is missing and does not have an android:defaultValue")
      }
      return DetailFragmentArgs(__mealId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): DetailFragmentArgs {
      val __mealId : String?
      if (savedStateHandle.contains("mealId")) {
        __mealId = savedStateHandle["mealId"]
        if (__mealId == null) {
          throw IllegalArgumentException("Argument \"mealId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"mealId\" is missing and does not have an android:defaultValue")
      }
      return DetailFragmentArgs(__mealId)
    }
  }
}
