package com.shaurya.grpcclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.GrpcChannelFactory;
import com.shaurya.proto.HelloGrpc;

@SpringBootApplication
public class GrpcClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(GrpcClientApplication.class, args);
    }

    @Bean
    HelloGrpc.HelloBlockingStub getStub(GrpcChannelFactory f){
        return HelloGrpc.newBlockingStub(f.createChannel("local"));
    }

}
