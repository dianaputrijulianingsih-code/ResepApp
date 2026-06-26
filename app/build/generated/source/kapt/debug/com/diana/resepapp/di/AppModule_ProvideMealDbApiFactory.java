package com.diana.resepapp.di;

import com.diana.resepapp.data.remote.api.MealDbApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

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
public final class AppModule_ProvideMealDbApiFactory implements Factory<MealDbApi> {
  private final Provider<OkHttpClient> clientProvider;

  public AppModule_ProvideMealDbApiFactory(Provider<OkHttpClient> clientProvider) {
    this.clientProvider = clientProvider;
  }

  @Override
  public MealDbApi get() {
    return provideMealDbApi(clientProvider.get());
  }

  public static AppModule_ProvideMealDbApiFactory create(Provider<OkHttpClient> clientProvider) {
    return new AppModule_ProvideMealDbApiFactory(clientProvider);
  }

  public static MealDbApi provideMealDbApi(OkHttpClient client) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMealDbApi(client));
  }
}
