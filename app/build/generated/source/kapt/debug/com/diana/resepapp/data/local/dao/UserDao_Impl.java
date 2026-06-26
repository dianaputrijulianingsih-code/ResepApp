package com.diana.resepapp.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.diana.resepapp.data.local.entity.UserEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserEntity> __insertionAdapterOfUserEntity;

  private final EntityDeletionOrUpdateAdapter<UserEntity> __updateAdapterOfUserEntity;

  public UserDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserEntity = new EntityInsertionAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `users` (`id`,`name`,`email`,`password`,`jenisKelamin`,`nomorTelepon`,`tanggalLahir`,`bio`,`kotaAsal`,`fotoProfil`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        if (entity.getPassword() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPassword());
        }
        if (entity.getJenisKelamin() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getJenisKelamin());
        }
        if (entity.getNomorTelepon() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getNomorTelepon());
        }
        if (entity.getTanggalLahir() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getTanggalLahir());
        }
        if (entity.getBio() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBio());
        }
        if (entity.getKotaAsal() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getKotaAsal());
        }
        if (entity.getFotoProfil() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getFotoProfil());
        }
      }
    };
    this.__updateAdapterOfUserEntity = new EntityDeletionOrUpdateAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `users` SET `id` = ?,`name` = ?,`email` = ?,`password` = ?,`jenisKelamin` = ?,`nomorTelepon` = ?,`tanggalLahir` = ?,`bio` = ?,`kotaAsal` = ?,`fotoProfil` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        if (entity.getPassword() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPassword());
        }
        if (entity.getJenisKelamin() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getJenisKelamin());
        }
        if (entity.getNomorTelepon() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getNomorTelepon());
        }
        if (entity.getTanggalLahir() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getTanggalLahir());
        }
        if (entity.getBio() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBio());
        }
        if (entity.getKotaAsal() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getKotaAsal());
        }
        if (entity.getFotoProfil() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getFotoProfil());
        }
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object insertUser(final UserEntity user, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfUserEntity.insertAndReturnId(user);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateUser(final UserEntity user, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfUserEntity.handle(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object loginUser(final String email, final String password,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE email = ? AND password = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (email == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, email);
    }
    _argIndex = 2;
    if (password == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, password);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfJenisKelamin = CursorUtil.getColumnIndexOrThrow(_cursor, "jenisKelamin");
          final int _cursorIndexOfNomorTelepon = CursorUtil.getColumnIndexOrThrow(_cursor, "nomorTelepon");
          final int _cursorIndexOfTanggalLahir = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggalLahir");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final int _cursorIndexOfKotaAsal = CursorUtil.getColumnIndexOrThrow(_cursor, "kotaAsal");
          final int _cursorIndexOfFotoProfil = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoProfil");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            final String _tmpJenisKelamin;
            if (_cursor.isNull(_cursorIndexOfJenisKelamin)) {
              _tmpJenisKelamin = null;
            } else {
              _tmpJenisKelamin = _cursor.getString(_cursorIndexOfJenisKelamin);
            }
            final String _tmpNomorTelepon;
            if (_cursor.isNull(_cursorIndexOfNomorTelepon)) {
              _tmpNomorTelepon = null;
            } else {
              _tmpNomorTelepon = _cursor.getString(_cursorIndexOfNomorTelepon);
            }
            final String _tmpTanggalLahir;
            if (_cursor.isNull(_cursorIndexOfTanggalLahir)) {
              _tmpTanggalLahir = null;
            } else {
              _tmpTanggalLahir = _cursor.getString(_cursorIndexOfTanggalLahir);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            final String _tmpKotaAsal;
            if (_cursor.isNull(_cursorIndexOfKotaAsal)) {
              _tmpKotaAsal = null;
            } else {
              _tmpKotaAsal = _cursor.getString(_cursorIndexOfKotaAsal);
            }
            final String _tmpFotoProfil;
            if (_cursor.isNull(_cursorIndexOfFotoProfil)) {
              _tmpFotoProfil = null;
            } else {
              _tmpFotoProfil = _cursor.getString(_cursorIndexOfFotoProfil);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPassword,_tmpJenisKelamin,_tmpNomorTelepon,_tmpTanggalLahir,_tmpBio,_tmpKotaAsal,_tmpFotoProfil);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getUserByEmail(final String email,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE email = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (email == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, email);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfJenisKelamin = CursorUtil.getColumnIndexOrThrow(_cursor, "jenisKelamin");
          final int _cursorIndexOfNomorTelepon = CursorUtil.getColumnIndexOrThrow(_cursor, "nomorTelepon");
          final int _cursorIndexOfTanggalLahir = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggalLahir");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final int _cursorIndexOfKotaAsal = CursorUtil.getColumnIndexOrThrow(_cursor, "kotaAsal");
          final int _cursorIndexOfFotoProfil = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoProfil");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            final String _tmpJenisKelamin;
            if (_cursor.isNull(_cursorIndexOfJenisKelamin)) {
              _tmpJenisKelamin = null;
            } else {
              _tmpJenisKelamin = _cursor.getString(_cursorIndexOfJenisKelamin);
            }
            final String _tmpNomorTelepon;
            if (_cursor.isNull(_cursorIndexOfNomorTelepon)) {
              _tmpNomorTelepon = null;
            } else {
              _tmpNomorTelepon = _cursor.getString(_cursorIndexOfNomorTelepon);
            }
            final String _tmpTanggalLahir;
            if (_cursor.isNull(_cursorIndexOfTanggalLahir)) {
              _tmpTanggalLahir = null;
            } else {
              _tmpTanggalLahir = _cursor.getString(_cursorIndexOfTanggalLahir);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            final String _tmpKotaAsal;
            if (_cursor.isNull(_cursorIndexOfKotaAsal)) {
              _tmpKotaAsal = null;
            } else {
              _tmpKotaAsal = _cursor.getString(_cursorIndexOfKotaAsal);
            }
            final String _tmpFotoProfil;
            if (_cursor.isNull(_cursorIndexOfFotoProfil)) {
              _tmpFotoProfil = null;
            } else {
              _tmpFotoProfil = _cursor.getString(_cursorIndexOfFotoProfil);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPassword,_tmpJenisKelamin,_tmpNomorTelepon,_tmpTanggalLahir,_tmpBio,_tmpKotaAsal,_tmpFotoProfil);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getUserById(final int userId, final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfJenisKelamin = CursorUtil.getColumnIndexOrThrow(_cursor, "jenisKelamin");
          final int _cursorIndexOfNomorTelepon = CursorUtil.getColumnIndexOrThrow(_cursor, "nomorTelepon");
          final int _cursorIndexOfTanggalLahir = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggalLahir");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final int _cursorIndexOfKotaAsal = CursorUtil.getColumnIndexOrThrow(_cursor, "kotaAsal");
          final int _cursorIndexOfFotoProfil = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoProfil");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            final String _tmpJenisKelamin;
            if (_cursor.isNull(_cursorIndexOfJenisKelamin)) {
              _tmpJenisKelamin = null;
            } else {
              _tmpJenisKelamin = _cursor.getString(_cursorIndexOfJenisKelamin);
            }
            final String _tmpNomorTelepon;
            if (_cursor.isNull(_cursorIndexOfNomorTelepon)) {
              _tmpNomorTelepon = null;
            } else {
              _tmpNomorTelepon = _cursor.getString(_cursorIndexOfNomorTelepon);
            }
            final String _tmpTanggalLahir;
            if (_cursor.isNull(_cursorIndexOfTanggalLahir)) {
              _tmpTanggalLahir = null;
            } else {
              _tmpTanggalLahir = _cursor.getString(_cursorIndexOfTanggalLahir);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            final String _tmpKotaAsal;
            if (_cursor.isNull(_cursorIndexOfKotaAsal)) {
              _tmpKotaAsal = null;
            } else {
              _tmpKotaAsal = _cursor.getString(_cursorIndexOfKotaAsal);
            }
            final String _tmpFotoProfil;
            if (_cursor.isNull(_cursorIndexOfFotoProfil)) {
              _tmpFotoProfil = null;
            } else {
              _tmpFotoProfil = _cursor.getString(_cursorIndexOfFotoProfil);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPassword,_tmpJenisKelamin,_tmpNomorTelepon,_tmpTanggalLahir,_tmpBio,_tmpKotaAsal,_tmpFotoProfil);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserEntity> observeUserById(final int userId) {
    final String _sql = "SELECT * FROM users WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfJenisKelamin = CursorUtil.getColumnIndexOrThrow(_cursor, "jenisKelamin");
          final int _cursorIndexOfNomorTelepon = CursorUtil.getColumnIndexOrThrow(_cursor, "nomorTelepon");
          final int _cursorIndexOfTanggalLahir = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggalLahir");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final int _cursorIndexOfKotaAsal = CursorUtil.getColumnIndexOrThrow(_cursor, "kotaAsal");
          final int _cursorIndexOfFotoProfil = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoProfil");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPassword;
            if (_cursor.isNull(_cursorIndexOfPassword)) {
              _tmpPassword = null;
            } else {
              _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            }
            final String _tmpJenisKelamin;
            if (_cursor.isNull(_cursorIndexOfJenisKelamin)) {
              _tmpJenisKelamin = null;
            } else {
              _tmpJenisKelamin = _cursor.getString(_cursorIndexOfJenisKelamin);
            }
            final String _tmpNomorTelepon;
            if (_cursor.isNull(_cursorIndexOfNomorTelepon)) {
              _tmpNomorTelepon = null;
            } else {
              _tmpNomorTelepon = _cursor.getString(_cursorIndexOfNomorTelepon);
            }
            final String _tmpTanggalLahir;
            if (_cursor.isNull(_cursorIndexOfTanggalLahir)) {
              _tmpTanggalLahir = null;
            } else {
              _tmpTanggalLahir = _cursor.getString(_cursorIndexOfTanggalLahir);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            final String _tmpKotaAsal;
            if (_cursor.isNull(_cursorIndexOfKotaAsal)) {
              _tmpKotaAsal = null;
            } else {
              _tmpKotaAsal = _cursor.getString(_cursorIndexOfKotaAsal);
            }
            final String _tmpFotoProfil;
            if (_cursor.isNull(_cursorIndexOfFotoProfil)) {
              _tmpFotoProfil = null;
            } else {
              _tmpFotoProfil = _cursor.getString(_cursorIndexOfFotoProfil);
            }
            _result = new UserEntity(_tmpId,_tmpName,_tmpEmail,_tmpPassword,_tmpJenisKelamin,_tmpNomorTelepon,_tmpTanggalLahir,_tmpBio,_tmpKotaAsal,_tmpFotoProfil);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
