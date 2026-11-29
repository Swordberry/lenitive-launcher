package com.local.homelauncher;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;

/**
 * Minimal no-data provider shim. Amazon TV Settings registers observers on
 * these authorities at startup. When the original provider is systemlessly
 * hidden, Settings crashes with SecurityException. This shim only satisfies
 * the provider lookup; it provides no Alexa/Vizzini functionality or models.
 */
public class SettingsCompatProvider extends ContentProvider {
    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        String[] columns = projection != null && projection.length > 0 ? projection : new String[]{"_id"};
        return new MatrixCursor(columns);
    }

    @Override
    public String getType(Uri uri) {
        return "vnd.android.cursor.dir/vnd.com.local.settingscompat";
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public Bundle call(String method, String arg, Bundle extras) {
        return new Bundle();
    }
}
