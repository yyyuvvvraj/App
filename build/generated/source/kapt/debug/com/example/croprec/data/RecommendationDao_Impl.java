package com.example.croprec.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class RecommendationDao_Impl implements RecommendationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<RecommendationEntity> __insertionAdapterOfRecommendationEntity;

  public RecommendationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRecommendationEntity = new EntityInsertionAdapter<RecommendationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `recommendations` (`id`,`crop`,`profit`) VALUES (nullif(?, 0),?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RecommendationEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCrop() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getCrop());
        }
        statement.bindLong(3, entity.getProfit());
      }
    };
  }

  @Override
  public Object insert(final RecommendationEntity rec,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfRecommendationEntity.insert(rec);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object all(final Continuation<? super List<RecommendationEntity>> $completion) {
    final String _sql = "SELECT * FROM recommendations";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<RecommendationEntity>>() {
      @Override
      @NonNull
      public List<RecommendationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCrop = CursorUtil.getColumnIndexOrThrow(_cursor, "crop");
          final int _cursorIndexOfProfit = CursorUtil.getColumnIndexOrThrow(_cursor, "profit");
          final List<RecommendationEntity> _result = new ArrayList<RecommendationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RecommendationEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpCrop;
            if (_cursor.isNull(_cursorIndexOfCrop)) {
              _tmpCrop = null;
            } else {
              _tmpCrop = _cursor.getString(_cursorIndexOfCrop);
            }
            final int _tmpProfit;
            _tmpProfit = _cursor.getInt(_cursorIndexOfProfit);
            _item = new RecommendationEntity(_tmpId,_tmpCrop,_tmpProfit);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
