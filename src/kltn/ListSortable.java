package kltn;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Cung cấp các phương thức thêm, sắp xếp và in danh sách.
 *
 * @param <E> kiểu dữ liệu có thể sắp xếp (phải implements Comparable)
 */
public class ListSortable<E extends Comparable<E>> {
    private List<E> list;

    /** Khởi tạo danh sách rỗng. */
    public ListSortable() {
        this.list = new ArrayList<>();
    }

    /**
     * Thêm phần tử vào danh sách.
     *
     * @param item phần tử cần thêm
     */
    public void add(E item) {
        list.add(item);
    }

    public void sort() {
        Collections.sort(list);
    }

    public void print() {
        sort();
        for (E item : list) {
            System.out.println(item);
        }
    }
}
