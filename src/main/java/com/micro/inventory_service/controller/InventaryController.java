package com.micro.inventory_service.controller;

import com.micro.inventory_service.model.Inventary;
import com.micro.inventory_service.service.InventaryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventary")
public class InventaryController {

    private final InventaryService inventaryService;

    public InventaryController(InventaryService inventaryService) {
        this.inventaryService = inventaryService;
    }

    @GetMapping("/{productid}")
    public Inventary checkInventary(@PathVariable Long  productid)
    {
        return inventaryService.checkStock(productid);
    }


    @PostMapping
    public String addProduct(@RequestBody Inventary inventary)
    {
        return inventaryService.addProduct(inventary);
    }

    @PutMapping
    public String updateProduct(@RequestBody Inventary inventary)
    {
        return inventaryService.updateProduct(inventary);
    }


}
