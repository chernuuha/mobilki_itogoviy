package com.example.projectkostin.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.projectkostin.model.Product;
import com.example.projectkostin.model.CartItem;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "luxe_store.db";
    private static final int DATABASE_VERSION = 3;

    // Таблица товаров
    private static final String TABLE_PRODUCTS = "products";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_BRAND = "brand";
    private static final String COL_PRICE = "price";
    private static final String COL_DESCRIPTION = "description";
    private static final String COL_CATEGORY = "category";
    private static final String COL_IMAGE_RES = "image_res_name";

    // Таблица корзины
    private static final String TABLE_CART = "cart";
    private static final String COL_PRODUCT_ID = "product_id";
    private static final String COL_QUANTITY = "quantity";

    // Таблица пользователей
    private static final String TABLE_USERS = "users";
    private static final String COL_USER_ID = "user_id";
    private static final String COL_EMAIL = "email";
    private static final String COL_PHONE = "phone";
    private static final String COL_PASSWORD = "password";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Таблица товаров
        String CREATE_PRODUCTS_TABLE = "CREATE TABLE " + TABLE_PRODUCTS + "("
                + COL_ID + " INTEGER PRIMARY KEY,"
                + COL_NAME + " TEXT,"
                + COL_BRAND + " TEXT,"
                + COL_PRICE + " REAL,"
                + COL_DESCRIPTION + " TEXT,"
                + COL_CATEGORY + " TEXT,"
                + COL_IMAGE_RES + " TEXT" + ")";
        db.execSQL(CREATE_PRODUCTS_TABLE);

        // Таблица корзины
        String CREATE_CART_TABLE = "CREATE TABLE " + TABLE_CART + "("
                + COL_PRODUCT_ID + " INTEGER PRIMARY KEY,"
                + COL_QUANTITY + " INTEGER NOT NULL" + ")";
        db.execSQL(CREATE_CART_TABLE);

        // Таблица пользователей
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_EMAIL + " TEXT UNIQUE,"
                + COL_PHONE + " TEXT UNIQUE,"
                + COL_PASSWORD + " TEXT NOT NULL" + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Заполняем тестовыми данными
        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Удаляем ВСЕ таблицы при обновлении
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CART);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        onCreate(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        // Footwear
        insertProduct(db, 1, "Geobasket Sneakers", "Rick Owens", 1299.0,
                "Культовые высокие кроссовки с геометрической подошвой и премиальной кожей.", "Footwear", "ic_rick_owens_1");
        insertProduct(db, 2, "Drkshdw Boots", "Rick Owens", 1599.0,
                "Кожаные ботинки с преувеличенным силуэтом и массивной подошвой.", "Footwear", "ic_rick_owens_2");
        insertProduct(db, 3, "Tabi Split-Toe Sneakers", "Maison Margiela", 890.0,
                "Фирменный дизайн с раздвоенным носком, минималистичный верх и резиновая подошва.", "Footwear", "ic_margiela_1");
        insertProduct(db, 4, "Triple S Sneakers", "Balenciaga", 1150.0,
                "Объёмная подошва, многослойная конструкция и винтажная цветовая гамма.", "Footwear", "ic_balenciaga_1");
        insertProduct(db, 5, "Y-3 Qasa High", "Y-3 (Yohji Yamamoto)", 650.0,
                "Футуристические высокие кроссовки с неопреновым верхом и амортизацией BOOST™.", "Footwear", "ic_y3_1");
        insertProduct(db, 6, "Leather Chelsea Boots", "Acne Studios", 720.0,
                "Элегантные чёрные ботинки из кожи с эластичными вставками и язычком.", "Footwear", "ic_acne_1");

        // Apparel
        insertProduct(db, 7, "Drkshdw Overshirt", "Rick Owens", 1100.0,
                "Асимметричный крой, опущенные плечи и необработанный низ из чёрного хлопка.", "Apparel", "ic_rick_owens_apparel_1");
        insertProduct(db, 8, "Deconstructed Blazer", "Maison Margiela", 2200.0,
                "Авангардный пиджак с открытыми швами и oversized-посадкой.", "Apparel", "ic_margiela_apparel_1");
        insertProduct(db, 9, "Logo Hoodie", "Balenciaga", 850.0,
                "Свободный крой, футер хлопок и крупный логотип на груди.", "Apparel", "ic_balenciaga_apparel_1");
        insertProduct(db, 10, "Drop Shoulder Sweater", "Acne Studios", 490.0,
                "Минималистичный шерстяной свитер со свободным кроем и резинками на манжетах.", "Apparel", "ic_acne_apparel_1");

        // Accessories
        insertProduct(db, 11, "Leather Crossbody Bag", "Rick Owens", 950.0,
                "Структурированная кожаная сумка с регулируемым ремнём и серебряной фурнитурой.", "Accessories", "ic_rick_owens_bag");
        insertProduct(db, 12, "Glove Scarf", "Maison Margiela", 420.0,
                "Культовый шарф с пришитыми перчатками, смесь шерсти и кашемира.", "Accessories", "ic_margiela_scarf");
        insertProduct(db, 13, "Logo Cap", "Balenciaga", 350.0,
                "Классическая кепка из шести панелей с вышитым логотипом и изогнутым козырьком.", "Accessories", "ic_balenciaga_cap");
    }

    private void insertProduct(SQLiteDatabase db, int id, String name, String brand, double price,
                               String description, String category, String imageResName) {
        ContentValues values = new ContentValues();
        values.put(COL_ID, id);
        values.put(COL_NAME, name);
        values.put(COL_BRAND, brand);
        values.put(COL_PRICE, price);
        values.put(COL_DESCRIPTION, description);
        values.put(COL_CATEGORY, category);
        values.put(COL_IMAGE_RES, imageResName);
        db.insert(TABLE_PRODUCTS, null, values);
    }

    // ====== МЕТОДЫ ДЛЯ ЧТЕНИЯ ТОВАРОВ ======
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PRODUCTS, null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                Product product = new Product(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_BRAND)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE_RES))
                );
                products.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return products;
    }

    public Product getProductById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PRODUCTS, null, COL_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        Product product = null;
        if (cursor.moveToFirst()) {
            product = new Product(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_BRAND)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE_RES))
            );
        }
        cursor.close();
        db.close();
        return product;
    }

    // ===== МЕТОДЫ ДЛЯ КОРЗИНЫ =====

    public void addToCart(int productId, int quantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PRODUCT_ID, productId);
        values.put(COL_QUANTITY, quantity);
        db.insertWithOnConflict(TABLE_CART, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    public void removeFromCart(int productId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CART, COL_PRODUCT_ID + " = ?", new String[]{String.valueOf(productId)});
        db.close();
    }

    public void clearCart() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CART, null, null);
        db.close();
    }

    public List<CartItem> getCartItems() {
        List<CartItem> cartItems = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT c." + COL_PRODUCT_ID + ", c." + COL_QUANTITY + ", " +
                "p." + COL_NAME + ", p." + COL_BRAND + ", p." + COL_PRICE + ", p." + COL_IMAGE_RES +
                " FROM " + TABLE_CART + " c" +
                " JOIN " + TABLE_PRODUCTS + " p ON c." + COL_PRODUCT_ID + " = p." + COL_ID;

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                int productId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PRODUCT_ID));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUANTITY));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME));
                String brand = cursor.getString(cursor.getColumnIndexOrThrow(COL_BRAND));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE));
                String imageResName = cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE_RES));

                Product product = new Product(productId, name, brand, price, "", "Footwear", imageResName);
                cartItems.add(new CartItem(product, quantity));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return cartItems;
    }

    public double getTotalPrice() {
        double total = 0;
        List<CartItem> items = getCartItems();
        for (CartItem item : items) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }
        return total;
    }

    // ===== МЕТОДЫ АВТОРИЗАЦИИ =====

    public boolean registerUser(String email, String phone, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_EMAIL, email);
        values.put(COL_PHONE, phone);
        values.put(COL_PASSWORD, password);

        try {
            db.insertOrThrow(TABLE_USERS, null, values);
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            db.close();
        }
    }

    public boolean loginUser(String login, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_USERS +
                " WHERE (" + COL_EMAIL + " = ? OR " + COL_PHONE + " = ?) AND " + COL_PASSWORD + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{login, login, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public String[] getUserInfo(String login) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COL_EMAIL + ", " + COL_PHONE +
                " FROM " + TABLE_USERS +
                " WHERE " + COL_EMAIL + " = ? OR " + COL_PHONE + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{login, login});
        String[] userInfo = null;
        if (cursor.moveToFirst()) {
            String email = cursor.getString(0);
            String phone = cursor.getString(1);
            userInfo = new String[]{email, phone};
        }
        cursor.close();
        db.close();
        return userInfo;
    }
}