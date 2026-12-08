package io.shipink;

import java.util.List;

/** One page of a list. */
public final class Page<T> {
    private final List<T> items;
    private final Integer total;
    private final int page;
    private final int limit;

    Page(List<T> items, Integer total, int page, int limit) {
        this.items = items;
        this.total = total;
        this.page = page;
        this.limit = limit;
    }

    public List<T> getItems() {
        return items;
    }

    /** Items across all pages; null when the API does not report it. */
    public Integer getTotal() {
        return total;
    }

    public int getPage() {
        return page;
    }

    public int getLimit() {
        return limit;
    }

    /** Whether another page follows. */
    public boolean hasMore() {
        if (items.isEmpty()) {
            return false;
        }
        return total != null ? (long) page * limit < total : items.size() >= limit;
    }
}
