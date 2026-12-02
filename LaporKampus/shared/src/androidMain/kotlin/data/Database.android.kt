package data

import android.content.Context
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb

fun createDatabase(context: Context): LaporKampusDb =
    LaporKampusDb(AndroidSqliteDriver(LaporKampusDb.Schema, context, "laporkampus.db"))
