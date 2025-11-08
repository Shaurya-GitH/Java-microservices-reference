package com.shaurya.grpcclient.controllers;

import com.shaurya.proto.HelloGrpc;
import com.shaurya.proto.HelloRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PublicController {

    HelloGrpc.HelloBlockingStub stub;

    @Autowired
    public PublicController(HelloGrpc.HelloBlockingStub stub){
        this.stub=stub;
    }

    @GetMapping("/greet/{name}")
    public ResponseEntity<String> greet(@PathVariable("name") String name){
        return ResponseEntity.ok().body(stub.sayHello(HelloRequest.newBuilder().setName(name).build()).getMessage());
    }

}

