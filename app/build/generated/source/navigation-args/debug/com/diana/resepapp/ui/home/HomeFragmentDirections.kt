package com.diana.resepapp.ui.home

import android.os.Bundle
import androidx.navigation.NavDirections
import com.diana.resepapp.R
import kotlin.Int
import kotlin.String

public class HomeFragmentDirections private constructor() {
  private data class ActionHomeFragmentToDetailFragment(
    public val mealId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_homeFragment_to_detailFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("mealId", this.mealId)
        return result
      }
  }

  public companion object {
    public fun actionHomeFragmentToDetailFragment(mealId: String): NavDirections =
        ActionHomeFragmentToDetailFragment(mealId)
  }
}
