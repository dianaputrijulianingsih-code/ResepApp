package com.diana.resepapp.data.repository;

import com.diana.resepapp.data.local.dao.BookmarkDao;
import com.diana.resepapp.data.remote.api.MealDbApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class MealRepository_Factory implements Factory<MealRepository> {
  private final Provider<MealDbApi> apiProvider;

  private final Provider<BookmarkDao> bookmarkDaoProvider;

  public MealRepository_Factory(Provider<MealDbApi> apiProvider,
      Provider<BookmarkDao> bookmarkDaoProvider) {
    this.apiProvider = apiProvider;
    this.bookmarkDaoProvider = bookmarkDaoProvider;
  }

  @Override
  public MealRepository get() {
    return newInstance(apiProvider.get(), bookmarkDaoProvider.get());
  }

  public static MealRepository_Factory create(Provider<MealDbApi> apiProvider,
      Provider<BookmarkDao> bookmarkDaoProvider) {
    return new MealRepository_Factory(apiProvider, bookmarkDaoProvider);
  }

  public static MealRepository newInstance(MealDbApi api, BookmarkDao bookmarkDao) {
    return new MealRepository(api, bookmarkDao);
  }
}
