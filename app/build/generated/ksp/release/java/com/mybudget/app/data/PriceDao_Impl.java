package com.mybudget.app.data;

import android.database.Cursor;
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
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PriceDao_Impl implements PriceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PriceRecordEntity> __insertionAdapterOfPriceRecordEntity;

  public PriceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPriceRecordEntity = new EntityInsertionAdapter<PriceRecordEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `price_records` (`id`,`productName`,`shopName`,`unit`,`packageSize`,`priceLaari`,`timestamp`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PriceRecordEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getProductName());
        statement.bindString(3, entity.getShopName());
        statement.bindString(4, entity.getUnit());
        if (entity.getPackageSize() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getPackageSize());
        }
        statement.bindLong(6, entity.getPriceLaari());
        statement.bindLong(7, entity.getTimestamp());
      }
    };
  }

  @Override
  public Object insert(final PriceRecordEntity record,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPriceRecordEntity.insert(record);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PriceRecordEntity>> observe() {
    final String _sql = "SELECT * FROM price_records ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"price_records"}, new Callable<List<PriceRecordEntity>>() {
      @Override
      @NonNull
      public List<PriceRecordEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfShopName = CursorUtil.getColumnIndexOrThrow(_cursor, "shopName");
          final int _cursorIndexOfUnit = CursorUtil.getColumnIndexOrThrow(_cursor, "unit");
          final int _cursorIndexOfPackageSize = CursorUtil.getColumnIndexOrThrow(_cursor, "packageSize");
          final int _cursorIndexOfPriceLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "priceLaari");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<PriceRecordEntity> _result = new ArrayList<PriceRecordEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PriceRecordEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final String _tmpShopName;
            _tmpShopName = _cursor.getString(_cursorIndexOfShopName);
            final String _tmpUnit;
            _tmpUnit = _cursor.getString(_cursorIndexOfUnit);
            final String _tmpPackageSize;
            if (_cursor.isNull(_cursorIndexOfPackageSize)) {
              _tmpPackageSize = null;
            } else {
              _tmpPackageSize = _cursor.getString(_cursorIndexOfPackageSize);
            }
            final long _tmpPriceLaari;
            _tmpPriceLaari = _cursor.getLong(_cursorIndexOfPriceLaari);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new PriceRecordEntity(_tmpId,_tmpProductName,_tmpShopName,_tmpUnit,_tmpPackageSize,_tmpPriceLaari,_tmpTimestamp);
            _result.add(_item);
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
