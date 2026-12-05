package com.micro.inventory_service.service;

import com.micro.inventory_service.model.Inventary;
import com.micro.inventory_service.repository.InventaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class InventaryService {

    @Autowired
    private InventaryRepository inventaryRepository;

    public Inventary checkStock(Long id)
    {
      //  Optional<Inventary> inv=inventaryRepository.findById(id);

        return inventaryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found with id: " + id)
                );
//        if(inv!=null && inv.get().getQuantity()>0)
//        {
//        return "IN STOCK";
//        }
//        return "OUT OF STOCK";
    }

    public String addProduct(@RequestBody Inventary inventary)
    {
        inventaryRepository.save(inventary);
      return "Procuct Added";
    }

    public String updateProduct(Inventary inventary) {
        inventaryRepository.save(inventary);
        return "update";
    }
}
