package com.clinic.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Generic utility class for list operations.
 * Demonstrates: Generics
 * 
 * @param <T> The type of elements in the list
 */
public class ListUtils<T> {

    private List<T> items;

    public ListUtils() {
        this.items = new ArrayList<>();
    }

    public ListUtils(List<T> items) {
        this.items = new ArrayList<>(items);
    }

    /**
     * Add an item to the list
     * 
     * @param item The item to add
     */
    public void add(T item) {
        items.add(item);
    }

    /**
     * Remove an item from the list
     * 
     * @param item The item to remove
     * @return true if removed
     */
    public boolean remove(T item) {
        return items.remove(item);
    }

    /**
     * Get all items
     * 
     * @return List of all items
     */
    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    /**
     * Filter items based on a predicate
     * 
     * @param predicate The filter condition
     * @return List of filtered items
     */
    public List<T> filter(Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    /**
     * Find first item matching the predicate
     * 
     * @param predicate The search condition
     * @return Optional containing the found item or empty
     */
    public java.util.Optional<T> findFirst(Predicate<T> predicate) {
        return items.stream().filter(predicate).findFirst();
    }

    /**
     * Check if any item matches the predicate
     * 
     * @param predicate The search condition
     * @return true if any item matches
     */
    public boolean anyMatch(Predicate<T> predicate) {
        return items.stream().anyMatch(predicate);
    }

    /**
     * Get the count of items
     * 
     * @return Number of items
     */
    public int count() {
        return items.size();
    }

    /**
     * Check if list is empty
     * 
     * @return true if empty
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Clear all items
     */
    public void clear() {
        items.clear();
    }

    /**
     * Generic method to convert list from one type to another
     * 
     * @param source    Source list
     * @param converter Converter function
     * @param <R>       Target type
     * @return Converted list
     */
    public static <U, R> List<R> convert(List<U> source, java.util.function.Function<U, R> converter) {
        List<R> result = new ArrayList<>();
        for (U item : source) {
            result.add(converter.apply(item));
        }
        return result;
    }

    /**
     * Generic method to find maximum (requires Comparable)
     * 
     * @param items List of comparable items
     * @param <E>   Type that implements Comparable
     * @return Maximum item
     */
    public static <E extends Comparable<E>> E findMaximum(List<E> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        E max = items.get(0);
        for (E item : items) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
}