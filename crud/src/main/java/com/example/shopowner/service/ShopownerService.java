package com.example.shopowner.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.shopowner.entity.Shopowner;
import com.example.shopowner.repository.ShopownerRepository;

/**
 * Service layer for Shopowner.
 * Contains the business logic and acts as a bridge between the
 * Controller layer and the Repository (database) layer.
 */
@Service
public class ShopownerService {

    @Autowired
    private ShopownerRepository shopownerRepository;

    /**
     * Adds (creates) a new shop owner record in the database.
     *
     * @param shopowner the shop owner details to save
     * @return the saved shop owner (with generated id)
     */
    public Shopowner addShopowner(Shopowner shopowner) {
        return shopownerRepository.save(shopowner);
    }

    /**
     * Retrieves the list of all shop owners.
     *
     * @return list of all shop owners
     */
    public List<Shopowner> getAllShopowners() {
        return shopownerRepository.findAll();
    }

    /**
     * Retrieves a single shop owner by its id.
     *
     * @param id the id of the shop owner
     * @return the matching shop owner
     * @throws NoSuchElementException if no shop owner is found with the given id
     */
    public Shopowner getShopownerById(long id) {
        return shopownerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Shopowner not found with id: " + id));
    }

    /**
     * Updates an existing shop owner. The incoming object must contain
     * a valid id along with the updated name/address values.
     *
     * @param shopowner the shop owner details to update
     * @return the updated shop owner
     * @throws NoSuchElementException if no shop owner is found with the given id
     */
    public Shopowner updateShopowner(Shopowner shopowner) {
        Shopowner existing = shopownerRepository.findById(shopowner.getId())
                .orElseThrow(() -> new NoSuchElementException("Shopowner not found with id: " + shopowner.getId()));

        existing.setOwnerName(shopowner.getOwnerName());
        existing.setAddress(shopowner.getAddress());

        return shopownerRepository.save(existing);
    }

    /**
     * Deletes a shop owner by its id.
     *
     * @param id the id of the shop owner to delete
     * @throws NoSuchElementException if no shop owner is found with the given id
     */
    public void deleteShopowner(long id) {
        if (!shopownerRepository.existsById(id)) {
            throw new NoSuchElementException("Shopowner not found with id: " + id);
        }
        shopownerRepository.deleteById(id);
    }

}
