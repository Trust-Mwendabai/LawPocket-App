package com.lawpocket.data.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CitationDao_Impl implements CitationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Citation> __insertionAdapterOfCitation;

  private final EntityDeletionOrUpdateAdapter<Citation> __deletionAdapterOfCitation;

  private final EntityDeletionOrUpdateAdapter<Citation> __updateAdapterOfCitation;

  private final SharedSQLiteStatement __preparedStmtOfDeleteCitationsForArticle;

  public CitationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCitation = new EntityInsertionAdapter<Citation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `citations` (`id`,`articleId`,`citationStyle`,`formattedCitation`,`caseName`,`volume`,`reporter`,`page`,`court`,`year`,`url`,`createdDate`,`lastModifiedDate`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Citation entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.articleId);
        if (entity.citationStyle == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.citationStyle);
        }
        if (entity.formattedCitation == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.formattedCitation);
        }
        if (entity.caseName == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.caseName);
        }
        if (entity.volume == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.volume);
        }
        if (entity.reporter == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.reporter);
        }
        if (entity.page == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.page);
        }
        if (entity.court == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.court);
        }
        if (entity.year == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.year);
        }
        if (entity.url == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.url);
        }
        statement.bindLong(12, entity.createdDate);
        statement.bindLong(13, entity.lastModifiedDate);
      }
    };
    this.__deletionAdapterOfCitation = new EntityDeletionOrUpdateAdapter<Citation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `citations` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Citation entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfCitation = new EntityDeletionOrUpdateAdapter<Citation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `citations` SET `id` = ?,`articleId` = ?,`citationStyle` = ?,`formattedCitation` = ?,`caseName` = ?,`volume` = ?,`reporter` = ?,`page` = ?,`court` = ?,`year` = ?,`url` = ?,`createdDate` = ?,`lastModifiedDate` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Citation entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.articleId);
        if (entity.citationStyle == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.citationStyle);
        }
        if (entity.formattedCitation == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.formattedCitation);
        }
        if (entity.caseName == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.caseName);
        }
        if (entity.volume == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.volume);
        }
        if (entity.reporter == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.reporter);
        }
        if (entity.page == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.page);
        }
        if (entity.court == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.court);
        }
        if (entity.year == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.year);
        }
        if (entity.url == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.url);
        }
        statement.bindLong(12, entity.createdDate);
        statement.bindLong(13, entity.lastModifiedDate);
        statement.bindLong(14, entity.id);
      }
    };
    this.__preparedStmtOfDeleteCitationsForArticle = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM citations WHERE articleId = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final Citation citation) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfCitation.insertAndReturnId(citation);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Citation citation) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfCitation.handle(citation);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Citation citation) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfCitation.handle(citation);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteCitationsForArticle(final long articleId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteCitationsForArticle.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, articleId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteCitationsForArticle.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Citation>> getCitationsForArticle(final long articleId) {
    final String _sql = "SELECT * FROM citations WHERE articleId = ? ORDER BY createdDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, articleId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"citations"}, false, new Callable<List<Citation>>() {
      @Override
      @Nullable
      public List<Citation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfArticleId = CursorUtil.getColumnIndexOrThrow(_cursor, "articleId");
          final int _cursorIndexOfCitationStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "citationStyle");
          final int _cursorIndexOfFormattedCitation = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedCitation");
          final int _cursorIndexOfCaseName = CursorUtil.getColumnIndexOrThrow(_cursor, "caseName");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfReporter = CursorUtil.getColumnIndexOrThrow(_cursor, "reporter");
          final int _cursorIndexOfPage = CursorUtil.getColumnIndexOrThrow(_cursor, "page");
          final int _cursorIndexOfCourt = CursorUtil.getColumnIndexOrThrow(_cursor, "court");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "url");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
          final List<Citation> _result = new ArrayList<Citation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Citation _item;
            final long _tmpArticleId;
            _tmpArticleId = _cursor.getLong(_cursorIndexOfArticleId);
            final String _tmpCitationStyle;
            if (_cursor.isNull(_cursorIndexOfCitationStyle)) {
              _tmpCitationStyle = null;
            } else {
              _tmpCitationStyle = _cursor.getString(_cursorIndexOfCitationStyle);
            }
            final String _tmpFormattedCitation;
            if (_cursor.isNull(_cursorIndexOfFormattedCitation)) {
              _tmpFormattedCitation = null;
            } else {
              _tmpFormattedCitation = _cursor.getString(_cursorIndexOfFormattedCitation);
            }
            final String _tmpCaseName;
            if (_cursor.isNull(_cursorIndexOfCaseName)) {
              _tmpCaseName = null;
            } else {
              _tmpCaseName = _cursor.getString(_cursorIndexOfCaseName);
            }
            final String _tmpVolume;
            if (_cursor.isNull(_cursorIndexOfVolume)) {
              _tmpVolume = null;
            } else {
              _tmpVolume = _cursor.getString(_cursorIndexOfVolume);
            }
            final String _tmpReporter;
            if (_cursor.isNull(_cursorIndexOfReporter)) {
              _tmpReporter = null;
            } else {
              _tmpReporter = _cursor.getString(_cursorIndexOfReporter);
            }
            final String _tmpPage;
            if (_cursor.isNull(_cursorIndexOfPage)) {
              _tmpPage = null;
            } else {
              _tmpPage = _cursor.getString(_cursorIndexOfPage);
            }
            final String _tmpCourt;
            if (_cursor.isNull(_cursorIndexOfCourt)) {
              _tmpCourt = null;
            } else {
              _tmpCourt = _cursor.getString(_cursorIndexOfCourt);
            }
            final String _tmpYear;
            if (_cursor.isNull(_cursorIndexOfYear)) {
              _tmpYear = null;
            } else {
              _tmpYear = _cursor.getString(_cursorIndexOfYear);
            }
            final String _tmpUrl;
            if (_cursor.isNull(_cursorIndexOfUrl)) {
              _tmpUrl = null;
            } else {
              _tmpUrl = _cursor.getString(_cursorIndexOfUrl);
            }
            _item = new Citation(_tmpArticleId,_tmpCitationStyle,_tmpFormattedCitation,_tmpCaseName,_tmpVolume,_tmpReporter,_tmpPage,_tmpCourt,_tmpYear,_tmpUrl);
            _item.id = _cursor.getLong(_cursorIndexOfId);
            _item.createdDate = _cursor.getLong(_cursorIndexOfCreatedDate);
            _item.lastModifiedDate = _cursor.getLong(_cursorIndexOfLastModifiedDate);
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

  @Override
  public LiveData<List<Citation>> getCitationsForArticleByStyle(final long articleId,
      final String style) {
    final String _sql = "SELECT * FROM citations WHERE articleId = ? AND citationStyle = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, articleId);
    _argIndex = 2;
    if (style == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, style);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"citations"}, false, new Callable<List<Citation>>() {
      @Override
      @Nullable
      public List<Citation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfArticleId = CursorUtil.getColumnIndexOrThrow(_cursor, "articleId");
          final int _cursorIndexOfCitationStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "citationStyle");
          final int _cursorIndexOfFormattedCitation = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedCitation");
          final int _cursorIndexOfCaseName = CursorUtil.getColumnIndexOrThrow(_cursor, "caseName");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfReporter = CursorUtil.getColumnIndexOrThrow(_cursor, "reporter");
          final int _cursorIndexOfPage = CursorUtil.getColumnIndexOrThrow(_cursor, "page");
          final int _cursorIndexOfCourt = CursorUtil.getColumnIndexOrThrow(_cursor, "court");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "url");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
          final List<Citation> _result = new ArrayList<Citation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Citation _item;
            final long _tmpArticleId;
            _tmpArticleId = _cursor.getLong(_cursorIndexOfArticleId);
            final String _tmpCitationStyle;
            if (_cursor.isNull(_cursorIndexOfCitationStyle)) {
              _tmpCitationStyle = null;
            } else {
              _tmpCitationStyle = _cursor.getString(_cursorIndexOfCitationStyle);
            }
            final String _tmpFormattedCitation;
            if (_cursor.isNull(_cursorIndexOfFormattedCitation)) {
              _tmpFormattedCitation = null;
            } else {
              _tmpFormattedCitation = _cursor.getString(_cursorIndexOfFormattedCitation);
            }
            final String _tmpCaseName;
            if (_cursor.isNull(_cursorIndexOfCaseName)) {
              _tmpCaseName = null;
            } else {
              _tmpCaseName = _cursor.getString(_cursorIndexOfCaseName);
            }
            final String _tmpVolume;
            if (_cursor.isNull(_cursorIndexOfVolume)) {
              _tmpVolume = null;
            } else {
              _tmpVolume = _cursor.getString(_cursorIndexOfVolume);
            }
            final String _tmpReporter;
            if (_cursor.isNull(_cursorIndexOfReporter)) {
              _tmpReporter = null;
            } else {
              _tmpReporter = _cursor.getString(_cursorIndexOfReporter);
            }
            final String _tmpPage;
            if (_cursor.isNull(_cursorIndexOfPage)) {
              _tmpPage = null;
            } else {
              _tmpPage = _cursor.getString(_cursorIndexOfPage);
            }
            final String _tmpCourt;
            if (_cursor.isNull(_cursorIndexOfCourt)) {
              _tmpCourt = null;
            } else {
              _tmpCourt = _cursor.getString(_cursorIndexOfCourt);
            }
            final String _tmpYear;
            if (_cursor.isNull(_cursorIndexOfYear)) {
              _tmpYear = null;
            } else {
              _tmpYear = _cursor.getString(_cursorIndexOfYear);
            }
            final String _tmpUrl;
            if (_cursor.isNull(_cursorIndexOfUrl)) {
              _tmpUrl = null;
            } else {
              _tmpUrl = _cursor.getString(_cursorIndexOfUrl);
            }
            _item = new Citation(_tmpArticleId,_tmpCitationStyle,_tmpFormattedCitation,_tmpCaseName,_tmpVolume,_tmpReporter,_tmpPage,_tmpCourt,_tmpYear,_tmpUrl);
            _item.id = _cursor.getLong(_cursorIndexOfId);
            _item.createdDate = _cursor.getLong(_cursorIndexOfCreatedDate);
            _item.lastModifiedDate = _cursor.getLong(_cursorIndexOfLastModifiedDate);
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

  @Override
  public Citation getCitationById(final long citationId) {
    final String _sql = "SELECT * FROM citations WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, citationId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfArticleId = CursorUtil.getColumnIndexOrThrow(_cursor, "articleId");
      final int _cursorIndexOfCitationStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "citationStyle");
      final int _cursorIndexOfFormattedCitation = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedCitation");
      final int _cursorIndexOfCaseName = CursorUtil.getColumnIndexOrThrow(_cursor, "caseName");
      final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
      final int _cursorIndexOfReporter = CursorUtil.getColumnIndexOrThrow(_cursor, "reporter");
      final int _cursorIndexOfPage = CursorUtil.getColumnIndexOrThrow(_cursor, "page");
      final int _cursorIndexOfCourt = CursorUtil.getColumnIndexOrThrow(_cursor, "court");
      final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
      final int _cursorIndexOfUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "url");
      final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
      final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
      final Citation _result;
      if (_cursor.moveToFirst()) {
        final long _tmpArticleId;
        _tmpArticleId = _cursor.getLong(_cursorIndexOfArticleId);
        final String _tmpCitationStyle;
        if (_cursor.isNull(_cursorIndexOfCitationStyle)) {
          _tmpCitationStyle = null;
        } else {
          _tmpCitationStyle = _cursor.getString(_cursorIndexOfCitationStyle);
        }
        final String _tmpFormattedCitation;
        if (_cursor.isNull(_cursorIndexOfFormattedCitation)) {
          _tmpFormattedCitation = null;
        } else {
          _tmpFormattedCitation = _cursor.getString(_cursorIndexOfFormattedCitation);
        }
        final String _tmpCaseName;
        if (_cursor.isNull(_cursorIndexOfCaseName)) {
          _tmpCaseName = null;
        } else {
          _tmpCaseName = _cursor.getString(_cursorIndexOfCaseName);
        }
        final String _tmpVolume;
        if (_cursor.isNull(_cursorIndexOfVolume)) {
          _tmpVolume = null;
        } else {
          _tmpVolume = _cursor.getString(_cursorIndexOfVolume);
        }
        final String _tmpReporter;
        if (_cursor.isNull(_cursorIndexOfReporter)) {
          _tmpReporter = null;
        } else {
          _tmpReporter = _cursor.getString(_cursorIndexOfReporter);
        }
        final String _tmpPage;
        if (_cursor.isNull(_cursorIndexOfPage)) {
          _tmpPage = null;
        } else {
          _tmpPage = _cursor.getString(_cursorIndexOfPage);
        }
        final String _tmpCourt;
        if (_cursor.isNull(_cursorIndexOfCourt)) {
          _tmpCourt = null;
        } else {
          _tmpCourt = _cursor.getString(_cursorIndexOfCourt);
        }
        final String _tmpYear;
        if (_cursor.isNull(_cursorIndexOfYear)) {
          _tmpYear = null;
        } else {
          _tmpYear = _cursor.getString(_cursorIndexOfYear);
        }
        final String _tmpUrl;
        if (_cursor.isNull(_cursorIndexOfUrl)) {
          _tmpUrl = null;
        } else {
          _tmpUrl = _cursor.getString(_cursorIndexOfUrl);
        }
        _result = new Citation(_tmpArticleId,_tmpCitationStyle,_tmpFormattedCitation,_tmpCaseName,_tmpVolume,_tmpReporter,_tmpPage,_tmpCourt,_tmpYear,_tmpUrl);
        _result.id = _cursor.getLong(_cursorIndexOfId);
        _result.createdDate = _cursor.getLong(_cursorIndexOfCreatedDate);
        _result.lastModifiedDate = _cursor.getLong(_cursorIndexOfLastModifiedDate);
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<Integer> getCitationCountForArticle(final long articleId) {
    final String _sql = "SELECT COUNT(*) FROM citations WHERE articleId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, articleId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"citations"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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

  @Override
  public LiveData<List<Citation>> getRecentCitations(final int limit) {
    final String _sql = "SELECT * FROM citations ORDER BY createdDate DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return __db.getInvalidationTracker().createLiveData(new String[] {"citations"}, false, new Callable<List<Citation>>() {
      @Override
      @Nullable
      public List<Citation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfArticleId = CursorUtil.getColumnIndexOrThrow(_cursor, "articleId");
          final int _cursorIndexOfCitationStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "citationStyle");
          final int _cursorIndexOfFormattedCitation = CursorUtil.getColumnIndexOrThrow(_cursor, "formattedCitation");
          final int _cursorIndexOfCaseName = CursorUtil.getColumnIndexOrThrow(_cursor, "caseName");
          final int _cursorIndexOfVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "volume");
          final int _cursorIndexOfReporter = CursorUtil.getColumnIndexOrThrow(_cursor, "reporter");
          final int _cursorIndexOfPage = CursorUtil.getColumnIndexOrThrow(_cursor, "page");
          final int _cursorIndexOfCourt = CursorUtil.getColumnIndexOrThrow(_cursor, "court");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "url");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
          final List<Citation> _result = new ArrayList<Citation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Citation _item;
            final long _tmpArticleId;
            _tmpArticleId = _cursor.getLong(_cursorIndexOfArticleId);
            final String _tmpCitationStyle;
            if (_cursor.isNull(_cursorIndexOfCitationStyle)) {
              _tmpCitationStyle = null;
            } else {
              _tmpCitationStyle = _cursor.getString(_cursorIndexOfCitationStyle);
            }
            final String _tmpFormattedCitation;
            if (_cursor.isNull(_cursorIndexOfFormattedCitation)) {
              _tmpFormattedCitation = null;
            } else {
              _tmpFormattedCitation = _cursor.getString(_cursorIndexOfFormattedCitation);
            }
            final String _tmpCaseName;
            if (_cursor.isNull(_cursorIndexOfCaseName)) {
              _tmpCaseName = null;
            } else {
              _tmpCaseName = _cursor.getString(_cursorIndexOfCaseName);
            }
            final String _tmpVolume;
            if (_cursor.isNull(_cursorIndexOfVolume)) {
              _tmpVolume = null;
            } else {
              _tmpVolume = _cursor.getString(_cursorIndexOfVolume);
            }
            final String _tmpReporter;
            if (_cursor.isNull(_cursorIndexOfReporter)) {
              _tmpReporter = null;
            } else {
              _tmpReporter = _cursor.getString(_cursorIndexOfReporter);
            }
            final String _tmpPage;
            if (_cursor.isNull(_cursorIndexOfPage)) {
              _tmpPage = null;
            } else {
              _tmpPage = _cursor.getString(_cursorIndexOfPage);
            }
            final String _tmpCourt;
            if (_cursor.isNull(_cursorIndexOfCourt)) {
              _tmpCourt = null;
            } else {
              _tmpCourt = _cursor.getString(_cursorIndexOfCourt);
            }
            final String _tmpYear;
            if (_cursor.isNull(_cursorIndexOfYear)) {
              _tmpYear = null;
            } else {
              _tmpYear = _cursor.getString(_cursorIndexOfYear);
            }
            final String _tmpUrl;
            if (_cursor.isNull(_cursorIndexOfUrl)) {
              _tmpUrl = null;
            } else {
              _tmpUrl = _cursor.getString(_cursorIndexOfUrl);
            }
            _item = new Citation(_tmpArticleId,_tmpCitationStyle,_tmpFormattedCitation,_tmpCaseName,_tmpVolume,_tmpReporter,_tmpPage,_tmpCourt,_tmpYear,_tmpUrl);
            _item.id = _cursor.getLong(_cursorIndexOfId);
            _item.createdDate = _cursor.getLong(_cursorIndexOfCreatedDate);
            _item.lastModifiedDate = _cursor.getLong(_cursorIndexOfLastModifiedDate);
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
