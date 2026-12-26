package com.jsp.task22.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.task22.service.Parkservice;



@RestController
@RequestMapping("/park")
public class Park_zone {

    private final Parkservice parkService;

    @Autowired
    public Park_zone(Parkservice parkService) {
        this.parkService = parkService;
    }

    @GetMapping("/parking/zones/{zoneid}")
    public ResponseEntity<Long> getpark(@PathVariable long zoneid) {
        long num = parkService.zonecapcity(zoneid);

        if (num > 0) {
            return ResponseEntity.ok(num);
        }
        return ResponseEntity.notFound().build();
    }
}
     
     //task 3
//     SELECT
//     pk.id AS zone_id,
//     pk.name,
//     COUNT(sp.id) AS available_spots,
//     DENSE_RANK() OVER (ORDER BY COUNT(sp.id) DESC) AS availability_rank
// FROM parking_zones pk
// LEFT JOIN parking_spots sp
//     ON pk.id = sp.zone_id
//    AND sp.occupied = FALSE
// GROUP BY pk.id, pk.name;
	

