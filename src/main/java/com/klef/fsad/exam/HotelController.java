package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotel")
@CrossOrigin("*")
public class HotelController {

    @Autowired
    HotelService service;

    @PostMapping("/add")
    public Hotel addHotel(@RequestBody Hotel h) {
        return service.addHotel(h);
    }

    @PutMapping("/update/{id}")
    public Hotel updateHotel(@PathVariable int id, @RequestBody Hotel h) {
        return service.updateHotel(id, h);
    }
}