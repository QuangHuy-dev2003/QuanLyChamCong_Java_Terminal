package utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Danh muc chuc vu co dinh trong he thong (co ID de chon tu CLI)
 */
public class Positions {

    // ID -> Ten chuc vu (co dinh)
    private static final LinkedHashMap<Integer, String> ID_TO_NAME = new LinkedHashMap<>();

    static {
        // Sap xep theo cap bac thong dung
        ID_TO_NAME.put(1, "Nhan vien");
        ID_TO_NAME.put(2, "To truong");
        ID_TO_NAME.put(3, "Pho phong");
        ID_TO_NAME.put(4, "Truong phong");
        ID_TO_NAME.put(5, "Giam sat");
        ID_TO_NAME.put(6, "Quan ly");
        ID_TO_NAME.put(7, "Giam doc");
    }

    /**
     * Lay ten chuc vu theo ID
     */
    public static String getNameById(Integer id) {
        if (id == null)
            return null;
        return ID_TO_NAME.get(id);
    }

    /**
     * Lay tat ca chuc vu dang bang (headers, rows) de in bang bang ConsoleUI
     */
    public static String[][] getRows() {
        List<String[]> rows = new ArrayList<>();
        for (Map.Entry<Integer, String> e : ID_TO_NAME.entrySet()) {
            rows.add(new String[] { String.valueOf(e.getKey()), e.getValue() });
        }
        return rows.toArray(new String[0][]);
    }

    public static String[] getHeaders() {
        return new String[] { "ID", "Chuc vu" };
    }
}
