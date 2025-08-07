package com.crudoperation.rest_demo.controller;

import com.crudoperation.rest_demo.model.CloudVendor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cloudvendor")

public class CloudVendorAPIService {
    @GetMapping("/{vendorId}")
    public CloudVendor getCloudVendorDetails(String vendorId){
        return new CloudVendor("V1", "vendor 1"
                , "address 1", "12345");
    }
}
