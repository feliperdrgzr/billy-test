package com.billy.test.db;

import org.mapdb.DB;
import org.mapdb.DBMaker;

public final class Database {

    private static volatile DB db;

    private Database() {}

    public static DB getDb() {
        if (db == null) {
            synchronized (Database.class) {
                if (db == null) {
                    db = DBMaker
                            .fileDB("database.prueba.db")
                            .fileMmapEnableIfSupported()
                            .closeOnJvmShutdown()   // ✅ cierra al terminar
                            .make();
                }
            }
        }
        return db;
    }

    public static void close() {
        if (db != null && !db.isClosed()) {
            db.close();
        }
    }
}
