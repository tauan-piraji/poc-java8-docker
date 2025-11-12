package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "ExemploFeign", url = "${ExemploFeign.url}")
public interface ExemploFeign {


}
