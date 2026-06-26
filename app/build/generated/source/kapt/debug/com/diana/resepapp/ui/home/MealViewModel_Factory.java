package com.diana.resepapp.ui.home;

import com.diana.resepapp.data.local.UserSessionDataStore;
import com.diana.resepapp.data.repository.MealRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class MealViewModel_Factory implements Factory<MealViewModel> {
  private final Provider<MealRepository> mealRepositoryProvider;

  private final Provider<UserSessionDataStore> dataStoreProvider;

  public MealViewModel_Factory(Provider<MealRepository> mealRepositoryProvider,
      Provider<UserSessionDataStore> dataStoreProvider) {
    this.mealRepositoryProvider = mealRepositoryProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public MealViewModel get() {
    return newInstance(mealRepositoryProvider.get(), dataStoreProvider.get());
  }

  public static MealViewModel_Factory create(Provider<MealRepository> mealRepositoryProvider,
      Provider<UserSessionDataStore> dataStoreProvider) {
    return new MealViewModel_Factory(mealRepositoryProvider, dataStoreProvider);
  }

  public static MealViewModel newInstance(MealRepository mealRepository,
      UserSessionDataStore dataStore) {
    return new MealViewModel(mealRepository, dataStore);
  }
}
