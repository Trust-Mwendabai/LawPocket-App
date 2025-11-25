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
public final class AnnotationDao_Impl implements AnnotationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Annotation> __insertionAdapterOfAnnotation;

  private final EntityDeletionOrUpdateAdapter<Annotation> __deletionAdapterOfAnnotation;

  private final EntityDeletionOrUpdateAdapter<Annotation> __updateAdapterOfAnnotation;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAnnotationsForArticle;

  public AnnotationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAnnotation = new EntityInsertionAdapter<Annotation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `annotations` (`id`,`articleId`,`type`,`content`,`startIndex`,`endIndex`,`color`,`noteText`,`createdDate`,`lastModifiedDate`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final Annotation entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.articleId);
        if (entity.type == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.type);
        }
        if (entity.content == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.content);
        }
        statement.bindLong(5, entity.startIndex);
        statement.bindLong(6, entity.endIndex);
        if (entity.color == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.color);
        }
        if (entity.noteText == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.noteText);
        }
        statement.bindLong(9, entity.createdDate);
        statement.bindLong(10, entity.lastModifiedDate);
      }
    };
    this.__deletionAdapterOfAnnotation = new EntityDeletionOrUpdateAdapter<Annotation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `annotations` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final Annotation entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfAnnotation = new EntityDeletionOrUpdateAdapter<Annotation>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `annotations` SET `id` = ?,`articleId` = ?,`type` = ?,`content` = ?,`startIndex` = ?,`endIndex` = ?,`color` = ?,`noteText` = ?,`createdDate` = ?,`lastModifiedDate` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final Annotation entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.articleId);
        if (entity.type == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.type);
        }
        if (entity.content == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.content);
        }
        statement.bindLong(5, entity.startIndex);
        statement.bindLong(6, entity.endIndex);
        if (entity.color == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.color);
        }
        if (entity.noteText == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.noteText);
        }
        statement.bindLong(9, entity.createdDate);
        statement.bindLong(10, entity.lastModifiedDate);
        statement.bindLong(11, entity.id);
      }
    };
    this.__preparedStmtOfDeleteAnnotationsForArticle = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM annotations WHERE articleId = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final Annotation annotation) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfAnnotation.insertAndReturnId(annotation);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Annotation annotation) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfAnnotation.handle(annotation);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Annotation annotation) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfAnnotation.handle(annotation);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteAnnotationsForArticle(final long articleId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAnnotationsForArticle.acquire();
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
      __preparedStmtOfDeleteAnnotationsForArticle.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Annotation>> getAnnotationsForArticle(final long articleId) {
    final String _sql = "SELECT * FROM annotations WHERE articleId = ? ORDER BY startIndex";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, articleId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"annotations"}, false, new Callable<List<Annotation>>() {
      @Override
      @Nullable
      public List<Annotation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfArticleId = CursorUtil.getColumnIndexOrThrow(_cursor, "articleId");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfContent = CursorUtil.getColumnIndexOrThrow(_cursor, "content");
          final int _cursorIndexOfStartIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "startIndex");
          final int _cursorIndexOfEndIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "endIndex");
          final int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
          final int _cursorIndexOfNoteText = CursorUtil.getColumnIndexOrThrow(_cursor, "noteText");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
          final List<Annotation> _result = new ArrayList<Annotation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Annotation _item;
            final long _tmpArticleId;
            _tmpArticleId = _cursor.getLong(_cursorIndexOfArticleId);
            final String _tmpType;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmpType = null;
            } else {
              _tmpType = _cursor.getString(_cursorIndexOfType);
            }
            final String _tmpContent;
            if (_cursor.isNull(_cursorIndexOfContent)) {
              _tmpContent = null;
            } else {
              _tmpContent = _cursor.getString(_cursorIndexOfContent);
            }
            final int _tmpStartIndex;
            _tmpStartIndex = _cursor.getInt(_cursorIndexOfStartIndex);
            final int _tmpEndIndex;
            _tmpEndIndex = _cursor.getInt(_cursorIndexOfEndIndex);
            final String _tmpColor;
            if (_cursor.isNull(_cursorIndexOfColor)) {
              _tmpColor = null;
            } else {
              _tmpColor = _cursor.getString(_cursorIndexOfColor);
            }
            final String _tmpNoteText;
            if (_cursor.isNull(_cursorIndexOfNoteText)) {
              _tmpNoteText = null;
            } else {
              _tmpNoteText = _cursor.getString(_cursorIndexOfNoteText);
            }
            _item = new Annotation(_tmpArticleId,_tmpType,_tmpContent,_tmpStartIndex,_tmpEndIndex,_tmpColor,_tmpNoteText);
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
  public LiveData<List<Annotation>> getAnnotationsForArticleByType(final long articleId,
      final String type) {
    final String _sql = "SELECT * FROM annotations WHERE articleId = ? AND type = ? ORDER BY startIndex";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, articleId);
    _argIndex = 2;
    if (type == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, type);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"annotations"}, false, new Callable<List<Annotation>>() {
      @Override
      @Nullable
      public List<Annotation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfArticleId = CursorUtil.getColumnIndexOrThrow(_cursor, "articleId");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfContent = CursorUtil.getColumnIndexOrThrow(_cursor, "content");
          final int _cursorIndexOfStartIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "startIndex");
          final int _cursorIndexOfEndIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "endIndex");
          final int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
          final int _cursorIndexOfNoteText = CursorUtil.getColumnIndexOrThrow(_cursor, "noteText");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
          final List<Annotation> _result = new ArrayList<Annotation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Annotation _item;
            final long _tmpArticleId;
            _tmpArticleId = _cursor.getLong(_cursorIndexOfArticleId);
            final String _tmpType;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmpType = null;
            } else {
              _tmpType = _cursor.getString(_cursorIndexOfType);
            }
            final String _tmpContent;
            if (_cursor.isNull(_cursorIndexOfContent)) {
              _tmpContent = null;
            } else {
              _tmpContent = _cursor.getString(_cursorIndexOfContent);
            }
            final int _tmpStartIndex;
            _tmpStartIndex = _cursor.getInt(_cursorIndexOfStartIndex);
            final int _tmpEndIndex;
            _tmpEndIndex = _cursor.getInt(_cursorIndexOfEndIndex);
            final String _tmpColor;
            if (_cursor.isNull(_cursorIndexOfColor)) {
              _tmpColor = null;
            } else {
              _tmpColor = _cursor.getString(_cursorIndexOfColor);
            }
            final String _tmpNoteText;
            if (_cursor.isNull(_cursorIndexOfNoteText)) {
              _tmpNoteText = null;
            } else {
              _tmpNoteText = _cursor.getString(_cursorIndexOfNoteText);
            }
            _item = new Annotation(_tmpArticleId,_tmpType,_tmpContent,_tmpStartIndex,_tmpEndIndex,_tmpColor,_tmpNoteText);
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
  public Annotation getAnnotationById(final long annotationId) {
    final String _sql = "SELECT * FROM annotations WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, annotationId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfArticleId = CursorUtil.getColumnIndexOrThrow(_cursor, "articleId");
      final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
      final int _cursorIndexOfContent = CursorUtil.getColumnIndexOrThrow(_cursor, "content");
      final int _cursorIndexOfStartIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "startIndex");
      final int _cursorIndexOfEndIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "endIndex");
      final int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
      final int _cursorIndexOfNoteText = CursorUtil.getColumnIndexOrThrow(_cursor, "noteText");
      final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
      final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
      final Annotation _result;
      if (_cursor.moveToFirst()) {
        final long _tmpArticleId;
        _tmpArticleId = _cursor.getLong(_cursorIndexOfArticleId);
        final String _tmpType;
        if (_cursor.isNull(_cursorIndexOfType)) {
          _tmpType = null;
        } else {
          _tmpType = _cursor.getString(_cursorIndexOfType);
        }
        final String _tmpContent;
        if (_cursor.isNull(_cursorIndexOfContent)) {
          _tmpContent = null;
        } else {
          _tmpContent = _cursor.getString(_cursorIndexOfContent);
        }
        final int _tmpStartIndex;
        _tmpStartIndex = _cursor.getInt(_cursorIndexOfStartIndex);
        final int _tmpEndIndex;
        _tmpEndIndex = _cursor.getInt(_cursorIndexOfEndIndex);
        final String _tmpColor;
        if (_cursor.isNull(_cursorIndexOfColor)) {
          _tmpColor = null;
        } else {
          _tmpColor = _cursor.getString(_cursorIndexOfColor);
        }
        final String _tmpNoteText;
        if (_cursor.isNull(_cursorIndexOfNoteText)) {
          _tmpNoteText = null;
        } else {
          _tmpNoteText = _cursor.getString(_cursorIndexOfNoteText);
        }
        _result = new Annotation(_tmpArticleId,_tmpType,_tmpContent,_tmpStartIndex,_tmpEndIndex,_tmpColor,_tmpNoteText);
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
  public LiveData<Integer> getAnnotationCountForArticle(final long articleId) {
    final String _sql = "SELECT COUNT(*) FROM annotations WHERE articleId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, articleId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"annotations"}, false, new Callable<Integer>() {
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
  public LiveData<List<Annotation>> getAllNotes() {
    final String _sql = "SELECT * FROM annotations WHERE noteText IS NOT NULL AND noteText != '' ORDER BY createdDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"annotations"}, false, new Callable<List<Annotation>>() {
      @Override
      @Nullable
      public List<Annotation> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfArticleId = CursorUtil.getColumnIndexOrThrow(_cursor, "articleId");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfContent = CursorUtil.getColumnIndexOrThrow(_cursor, "content");
          final int _cursorIndexOfStartIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "startIndex");
          final int _cursorIndexOfEndIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "endIndex");
          final int _cursorIndexOfColor = CursorUtil.getColumnIndexOrThrow(_cursor, "color");
          final int _cursorIndexOfNoteText = CursorUtil.getColumnIndexOrThrow(_cursor, "noteText");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
          final List<Annotation> _result = new ArrayList<Annotation>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Annotation _item;
            final long _tmpArticleId;
            _tmpArticleId = _cursor.getLong(_cursorIndexOfArticleId);
            final String _tmpType;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmpType = null;
            } else {
              _tmpType = _cursor.getString(_cursorIndexOfType);
            }
            final String _tmpContent;
            if (_cursor.isNull(_cursorIndexOfContent)) {
              _tmpContent = null;
            } else {
              _tmpContent = _cursor.getString(_cursorIndexOfContent);
            }
            final int _tmpStartIndex;
            _tmpStartIndex = _cursor.getInt(_cursorIndexOfStartIndex);
            final int _tmpEndIndex;
            _tmpEndIndex = _cursor.getInt(_cursorIndexOfEndIndex);
            final String _tmpColor;
            if (_cursor.isNull(_cursorIndexOfColor)) {
              _tmpColor = null;
            } else {
              _tmpColor = _cursor.getString(_cursorIndexOfColor);
            }
            final String _tmpNoteText;
            if (_cursor.isNull(_cursorIndexOfNoteText)) {
              _tmpNoteText = null;
            } else {
              _tmpNoteText = _cursor.getString(_cursorIndexOfNoteText);
            }
            _item = new Annotation(_tmpArticleId,_tmpType,_tmpContent,_tmpStartIndex,_tmpEndIndex,_tmpColor,_tmpNoteText);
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
