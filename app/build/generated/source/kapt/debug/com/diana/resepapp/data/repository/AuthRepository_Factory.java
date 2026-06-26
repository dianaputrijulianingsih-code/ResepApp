package com.diana.resepapp.data.repository;

import com.diana.resepapp.data.local.UserSessionDataStore;
import com.diana.resepapp.data.local.dao.UserDao;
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
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<UserDao> userDaoProvider;

  private final Provider<UserSessionDataStore> dataStoreProvider;

  public AuthRepository_Factory(Provider<UserDao> userDaoProvider,
      Provider<UserSessionDataStore> dataStoreProvider) {
    this.userDaoProvider = userDaoProvider;
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(userDaoProvider.get(), dataStoreProvider.get());
  }

  public static AuthRepository_Factory create(Provider<UserDao> userDaoProvider,
      Provider<UserSessionDataStore> dataStoreProvider) {
    return new AuthRepository_Factory(userDaoProvider, dataStoreProvider);
  }

  public static AuthRepository newInstance(UserDao userDao, UserSessionDataStore dataStore) {
    return new AuthRepository(userDao, dataStore);
  }
}
