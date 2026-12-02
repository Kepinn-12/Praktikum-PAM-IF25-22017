package data

import app.cash.sqldelight.driver.native.NativeSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb

fun createDatabase(): LaporKampusDb =
    LaporKampusDb(NativeSqliteDriver(LaporKampusDb.Schema, "laporkampus.db"))
