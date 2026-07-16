package com.example.shopowner.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopowner.entity.Shopowner;
import com.example.shopowner.service.ShopownerService;

import jakarta.validation.Valid;

/**
 * REST Controller exposing CRUD APIs for Shopowner.
 * Base path: /shopowner
 *
 * CORS is enabled for http://localhost:3000 so a frontend app
 * (e.g. React) running on that origin can call these APIs directly.
 */
@RestController
@RequestMapping("/shopowner")
@CrossOrigin(origins = "http://localhost:3000")
public class ShopownerController {

    @Autowired
    private ShopownerService shopownerService;

    /**
     * POST /shopowner/add
     * Creates a new shop owner.
     */
    @PostMapping("/add")
    public ResponseEntity<Shopowner> addShopowner(@Valid @RequestBody Shopowner shopowner) {
        Shopowner saved = shopownerService.addShopowner(shopowner);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    /**
     * GET /shopowner/all
     * Returns the list of all shop owners.
     */
    @GetMapping("/all")
    public ResponseEntity<List<Shopowner>> getAllShopowners() {
        List<Shopowner> list = shopownerService.getAllShopowners();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    /**
     * GET /shopowner/{id}
     * Returns a single shop owner by id.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getShopownerById(@PathVariable("id") long id) {
        try {
            Shopowner shopowner = shopownerService.getShopownerById(id);
            return new ResponseEntity<>(shopowner, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * PUT /shopowner/update
     * Updates an existing shop owner. The request body must include the id.
     */
    @PutMapping("/update")
    public ResponseEntity<?> updateShopowner(@Valid @RequestBody Shopowner shopowner) {
        try {
            Shopowner updated = shopownerService.updateShopowner(shopowner);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * DELETE /shopowner/delete/{id}
     * Deletes a shop owner by id.
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteShopowner(@PathVariable("id") long id) {
        try {
            shopownerService.deleteShopowner(id);
            return new ResponseEntity<>("Shopowner deleted successfully with id: " + id, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
