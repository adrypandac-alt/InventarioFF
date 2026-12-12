package com.example.inventarioff.BaseDatos

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Base de datos Room del inventario (versión 2: bienes, categorías y donantes).

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.inventarioff.dao.BienDao
import com.example.inventarioff.dao.CategoriaDao
import com.example.inventarioff.dao.DonanteDao
import com.example.inventarioff.entidades.BienEntity
import com.example.inventarioff.entidades.Categoria
import com.example.inventarioff.entidades.Donante
import com.example.inventarioff.poo.CATEGORIAS_BASE

// IMPORTANTE: clase principal de Room. Declara las tres tablas y entrega un DAO por cada una.
@Database(
    entities = [BienEntity::class, Categoria::class, Donante::class],
    version = 2,
    exportSchema = true,
)
abstract class InventarioDatabase : RoomDatabase() {
    abstract fun bienDao(): BienDao
    abstract fun categoriaDao(): CategoriaDao
    abstract fun donanteDao(): DonanteDao

    companion object {
        @Volatile
        private var instancia: InventarioDatabase? = null

        // IMPORTANTE: migración de la versión 1 a la 2.
        // En la versión 1 la categoría y el donante se guardaban como texto dentro de "bienes".
        // Aquí se crean las tablas nuevas, se pasan esos textos a filas y se reconstruye
        // "bienes" con sus claves foráneas, sin perder los registros que ya existían.
        val MIGRACION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `categorias` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`nombre` TEXT NOT NULL, `descripcion` TEXT)"
                )
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_categorias_nombre` ON `categorias` (`nombre`)")
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `donantes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`nombre` TEXT NOT NULL, `tipo` TEXT NOT NULL, `telefono` TEXT, `correo` TEXT)"
                )

                // Categorías de siempre y las que ya estaban escritas en los bienes.
                insertarCategoriasBase(db)
                db.execSQL(
                    "INSERT OR IGNORE INTO categorias (nombre) " +
                        "SELECT DISTINCT TRIM(categoria) FROM bienes WHERE TRIM(categoria) <> ''"
                )

                // Cada nombre de donante distinto pasa a ser un registro de la tabla donantes.
                db.execSQL(
                    "INSERT INTO donantes (nombre, tipo) " +
                        "SELECT DISTINCT TRIM(donante), 'Persona' FROM bienes WHERE TRIM(donante) <> ''"
                )
                db.execSQL(
                    "INSERT INTO donantes (nombre, tipo) SELECT 'Donante no registrado', 'Persona' " +
                        "WHERE EXISTS (SELECT 1 FROM bienes WHERE TRIM(donante) = '')"
                )

                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `bienes_nueva` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`nombre` TEXT NOT NULL, `cantidad` INTEGER NOT NULL, `estado` TEXT NOT NULL, " +
                        "`observaciones` TEXT NOT NULL, `categoriaId` INTEGER NOT NULL, `donanteId` INTEGER NOT NULL, " +
                        "FOREIGN KEY(`categoriaId`) REFERENCES `categorias`(`id`) ON UPDATE NO ACTION ON DELETE RESTRICT, " +
                        "FOREIGN KEY(`donanteId`) REFERENCES `donantes`(`id`) ON UPDATE NO ACTION ON DELETE RESTRICT)"
                )

                // Se copia cada bien buscando el id de su categoría y de su donante.
                db.execSQL(
                    "INSERT INTO bienes_nueva (id, nombre, cantidad, estado, observaciones, categoriaId, donanteId) " +
                        "SELECT b.id, b.nombre, b.cantidad, b.estado, b.observaciones, " +
                        "COALESCE((SELECT c.id FROM categorias c WHERE c.nombre = TRIM(b.categoria)), " +
                        "(SELECT id FROM categorias WHERE nombre = 'Otros')), " +
                        "COALESCE((SELECT MIN(d.id) FROM donantes d WHERE d.nombre = TRIM(b.donante)), " +
                        "(SELECT MIN(id) FROM donantes WHERE nombre = 'Donante no registrado')) " +
                        "FROM bienes b"
                )

                db.execSQL("DROP TABLE bienes")
                db.execSQL("ALTER TABLE bienes_nueva RENAME TO bienes")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_bienes_categoriaId` ON `bienes` (`categoriaId`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_bienes_donanteId` ON `bienes` (`donanteId`)")
            }
        }

        // IMPORTANTE: al instalar la app por primera vez se cargan las categorías base.
        private val alCrear = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                insertarCategoriasBase(db)
            }
        }

        private fun insertarCategoriasBase(db: SupportSQLiteDatabase) {
            CATEGORIAS_BASE.forEach { nombre ->
                db.execSQL("INSERT OR IGNORE INTO categorias (nombre) VALUES (?)", arrayOf(nombre))
            }
        }

        // IMPORTANTE: patrón Singleton. Toda la app usa la misma conexión a la base.
        fun obtener(context: Context): InventarioDatabase = instancia ?: synchronized(this) {
            instancia ?: Room.databaseBuilder(
                context.applicationContext,
                InventarioDatabase::class.java,
                "inventarioff.db",
            )
                .addMigrations(MIGRACION_1_2)
                .addCallback(alCrear)
                .build()
                .also { instancia = it }
        }
    }
}
