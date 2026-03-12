package com.billy.test.service;

import com.billy.test.model.Item;
import com.billy.test.repository.ItemRepository;

import java.util.List;

public class ItemService {

    private final ItemRepository repository = new ItemRepository();

    public Item create(Item Item) {

        if (repository.findById(Item.getId()) != null) {
            throw new RuntimeException("Item with id " + Item.getId() + " already exists");
        }

        repository.save(Item);
        return Item;
    }

    public Item find(Long id) {

        return repository.findById(id);
    }

    public List<Item> findAll() {

        return repository.findAll();
    }

    public Item update(Long id, Item Item) {

        Item byId = repository.findById(id);
        if (byId == null) {
            new RuntimeException("no existe en BD");
        }
        repository.save(Item);
        return Item;
    }

    public void delete(Long id) {
        Item byId = repository.findById(id);
        if (byId == null) {
            new RuntimeException("no existe en BD");
        }
        repository.delete(id);
    }
}
