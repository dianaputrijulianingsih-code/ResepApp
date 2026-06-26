package com.diana.resepapp.ui.favorite

import android.os.Bundle
import androidx.navigation.NavDirections
import com.diana.resepapp.R
import kotlin.Int
import kotlin.String

public class FavoriteFragmentDirections private constructor() {
  private data class ActionFavoriteFragmentToDetailFragment(
    public val mealId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_favoriteFragment_to_detailFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("mealId", this.mealId)
        return result
      }
  }

  public companion object {
    public fun actionFavoriteFragmentToDetailFragment(mealId: String): NavDirections =
        ActionFavoriteFragmentToDetailFragment(mealId)
  }
}
