package com.billy.test.repository;

import com.billy.test.db.Database;
import com.billy.test.model.Item;
import org.mapdb.DB;
import org.mapdb.HTreeMap;
import org.mapdb.Serializer;

import java.util.List;
import java.util.stream.Collectors;


public class ItemRepository {

    private final HTreeMap<Long, Item> items;

    public ItemRepository() {

        DB db = Database.getDb();

        items = db.hashMap("items", Serializer.LONG, Serializer.JAVA).createOrOpen();
    }

    public Item save(Item item) {

        items.put(item.getId(), item);
        return item;
    }

    public List<Item> findAll() {
        return items.values().stream().collect(Collectors.toList());
    }

    public Item findById(Long id) {

        return items.get(id);
    }

    public void delete(Long id) {

        Item remove = items.remove(id);
        System.out.println(remove);;
    }
}